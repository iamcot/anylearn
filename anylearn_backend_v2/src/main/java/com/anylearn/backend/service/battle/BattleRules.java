package com.anylearn.backend.service.battle;

import java.util.List;
import java.util.Random;

/**
 * Pure rules of Võ đài Leo (plan 23): time per question, damage, combo moves, boss skills, the end of a match, stage stars
 * and the stars a ranked match moves on the Leo rank ladder. Every number comes in through {@link Params}, so the back office
 * can tune them (see {@link BattleSettings}).
 */
public final class BattleRules {

    private BattleRules() {}

    public static final String MODE_STAGE = "stage";
    public static final String MODE_GHOST = "ghost";
    public static final String MODE_BOT = "bot";
    public static final String MODE_LIVE = "live";
    public static final String MODE_FRIEND = "friend";
    public static final List<String> RANKED = List.of(MODE_GHOST, MODE_BOT, MODE_LIVE);

    public static final String MOVE_NORMAL = "thuong";
    public static final String MOVE_DOUBLE = "kep";
    public static final String MOVE_PALM = "chuong";
    public static final String MOVE_STARS = "bao_sao";
    public static final String MOVE_ULTIMATE = "tuyet_ky";

    public static final String SKILL_FOG = "fog";
    public static final String SKILL_WIND = "wind";
    public static final String SKILL_STONE = "stone";
    public static final String SKILL_HEAL = "heal";
    public static final List<String> SKILLS = List.of(SKILL_FOG, SKILL_WIND, SKILL_STONE, SKILL_HEAL);

    /** Fighters are looks only (same numbers for all); each opens at a best rank reached in Leo rank. */
    public record Fighter(String key, String name, int unlockRank, String color) {}

    public static final List<Fighter> FIGHTERS = List.of(
            new Fighter("leo", "Leo Lá", 0, "#00b85a"),
            new Fighter("leo_lua", "Leo Lửa", 1, "#ff8a3d"),
            new Fighter("leo_bang", "Leo Băng", 2, "#3da5ff"),
            new Fighter("leo_hoa", "Leo Hoa", 3, "#ff7eb6"),
            new Fighter("leo_sam", "Leo Sấm", 4, "#ffc23d"),
            new Fighter("leo_dem", "Leo Sao Đêm", 5, "#8b6cff"),
            new Fighter("leo_cau_vong", "Leo Cầu Vồng", 7, "#25c9c0"));

    public record Emote(String key, String text) {}

    public static final List<Emote> EMOTES = List.of(
            new Emote("hay_qua", "Hay quá!"), new Emote("oi", "Ối!"), new Emote("co_len", "Cố lên!"),
            new Emote("choi_lai", "Chơi lại nhé"), new Emote("cam_on", "Cảm ơn"));

    public static Fighter fighter(String key) {
        for (Fighter f : FIGHTERS) if (f.key().equals(key)) return f;
        return FIGHTERS.get(0);
    }

    public static boolean fighterOpen(String key, int bestRank) {
        for (Fighter f : FIGHTERS) if (f.key().equals(key)) return bestRank >= f.unlockRank();
        return false;
    }

    public static Emote emote(String key) {
        for (Emote e : EMOTES) if (e.key().equals(key)) return e;
        return null;
    }

    /**
     * The tunable numbers. Arrays are indexed by difficulty 1..5 (index 0 unused). Percentages are whole numbers.
     */
    public record Params(int[] seconds, int[] base, int fastPercent, int midPercent, int[] comboPercent, int palmBonus, int starsBonus,
                         int ultimateBonus, int stunMs, int windMs, int stonePercent, int healHp, int readChars, int readMaxSeconds) {

        /** Combo percent for a streak: 1-2, 3-4, 5-6, 7-9, 10+. */
        public int comboFor(int combo) {
            if (combo >= 10) return comboPercent[4];
            if (combo >= 7) return comboPercent[3];
            if (combo >= 5) return comboPercent[2];
            if (combo >= 3) return comboPercent[1];
            return comboPercent[0];
        }
    }

    public static Params defaults() {
        return new Params(new int[]{0, 8, 10, 13, 16, 20}, new int[]{0, 8, 9, 10, 12, 14}, 115, 105,
                new int[]{100, 120, 150, 180, 220}, 15, 15, 30, 2000, 3000, 30, 20, 40, 5);
    }

    private static int level(int difficulty) {
        return Math.min(Math.max(difficulty, 1), 5);
    }

    /** Seconds for a question: by difficulty, plus one second for every `readChars` characters past 120 (at most `readMaxSeconds`). */
    public static int seconds(Params p, int difficulty, int bodyLength) {
        int extra = 0;
        if (bodyLength > 120 && p.readChars() > 0) extra = Math.min(p.readMaxSeconds(), (bodyLength - 120 + p.readChars() - 1) / p.readChars());
        return p.seconds()[level(difficulty)] + extra;
    }

    /** The move a streak makes: 3-4 double hit, 5 palm, 7 star storm, every 10th the ultimate. */
    public static String moveFor(int combo) {
        if (combo > 0 && combo % 10 == 0) return MOVE_ULTIMATE;
        if (combo == 7) return MOVE_STARS;
        if (combo == 5) return MOVE_PALM;
        if (combo >= 3 && combo <= 4) return MOVE_DOUBLE;
        return MOVE_NORMAL;
    }

    public static boolean special(String move) {
        return MOVE_PALM.equals(move) || MOVE_STARS.equals(move) || MOVE_ULTIMATE.equals(move);
    }

    /** Speed percent: right in the first third of the time, the middle third, or the last third. */
    public static int speedPercent(Params p, long elapsedMs, long totalMs) {
        if (totalMs <= 0) return 100;
        if (elapsedMs * 3 <= totalMs) return p.fastPercent();
        if (elapsedMs * 3 <= totalMs * 2) return p.midPercent();
        return 100;
    }

    public record Hit(int damage, String move, int speedPercent, int comboPercent, int bonus) {}

    /**
     * The hit of a right answer. `combo` is the streak including this answer; `stone` = the boss's stone armour (only a
     * streak of 3 or more hits in full, below that a share of `stonePercent`).
     */
    public static Hit hit(Params p, int difficulty, long elapsedMs, long totalMs, int combo, boolean stone) {
        int speed = speedPercent(p, elapsedMs, totalMs);
        int comboPct = p.comboFor(combo);
        String move = moveFor(combo);
        int bonus = switch (move) {
            case MOVE_PALM -> p.palmBonus();
            case MOVE_STARS -> p.starsBonus();
            case MOVE_ULTIMATE -> p.ultimateBonus();
            default -> 0;
        };
        int damage = (int) Math.round(p.base()[level(difficulty)] * speed / 100.0 * comboPct / 100.0) + bonus;
        if (stone && combo < 3) damage = (int) Math.round(damage * p.stonePercent() / 100.0);
        return new Hit(Math.max(damage, 0), move, speed, comboPct, bonus);
    }

    /** Who hits first when both are right: the faster one; a tie goes to side 1. */
    public static int firstHitter(Integer ms1, Integer ms2) {
        if (ms1 == null) return 2;
        if (ms2 == null) return 1;
        return ms2 < ms1 ? 2 : 1;
    }

    /** A right answer under `fastMs` milliseconds, or leaving the page, is flagged (it moves no stars and makes no ghost). */
    public static boolean flagged(boolean correct, long ms, int fastMs, boolean away) {
        return away || (correct && fastMs > 0 && ms < fastMs);
    }

    /**
     * The winner of a finished match: 1, 2 or 0 (draw). A knock-out wins; out of questions the larger share of health wins,
     * then the smaller total time of right answers. In a stage only a knock-out of the monster (side 2) wins.
     */
    public static int winner(boolean stage, int hp1, int max1, int hp2, int max2, long rightMs1, long rightMs2) {
        if (hp1 <= 0 && hp2 <= 0) return 0;
        if (hp2 <= 0) return 1;
        if (hp1 <= 0) return 2;
        if (stage) return 2;
        long a = (long) hp1 * max2;
        long b = (long) hp2 * max1;
        if (a != b) return a > b ? 1 : 2;
        if (rightMs1 != rightMs2) return rightMs1 < rightMs2 ? 1 : 2;
        return 0;
    }

    /** Stage stars: at least 70% health left = 3, at least 40% = 2, else 1 (0 for a loss). */
    public static int stageStars(boolean won, int hp, int max) {
        if (!won || max <= 0) return 0;
        int pct = hp * 100 / max;
        return pct >= 70 ? 3 : pct >= 40 ? 2 : 1;
    }

    /** Stars a ranked win is worth before the lucky star item: 2 for a flawless win or a finish by the ultimate, else 1. */
    public static int winStars(int hp, int max, String lastMove) {
        return hp >= max || MOVE_ULTIMATE.equals(lastMove) ? 2 : 1;
    }

    /** True when a bot or a ghost past its recording answers right. */
    public static boolean simulatedRight(int ratePercent, Random random) {
        return random.nextInt(100) < Math.min(Math.max(ratePercent, 0), 100);
    }

    /** "Leo máy" gets more right at higher ranks: 55% at Đồng, +5% a rank, at most 88%. */
    public static int botRate(int rank) {
        return Math.min(55 + 5 * Math.max(rank, 0), 88);
    }

    /** Milliseconds a bot or ghost takes: between 30% and 85% of the time. */
    public static int simulatedMs(int seconds, Random random) {
        int total = seconds * 1000;
        return (int) (total * (0.30 + random.nextDouble() * 0.55));
    }

    /** A 4 digit room code (no leading zero). */
    public static String roomCode(Random random) {
        return String.valueOf(1000 + random.nextInt(9000));
    }

    /** True for a room size the friend room allows. */
    public static boolean friendOptionsOk(int questions, int level, int hp) {
        return (questions == 5 || questions == 10 || questions == 15) && level >= 0 && level <= 5 && (hp == 100 || hp == 150 || hp == 200);
    }

    /** May a waiting player be matched with another one `rankGap` ranks away after waiting `waitedMs`? Same rank first, ±1 after 4 s, ±2 after 8 s. */
    public static boolean rankGapOk(int rankGap, long waitedMs) {
        int gap = Math.abs(rankGap);
        if (gap == 0) return true;
        if (gap == 1) return waitedMs >= 4000;
        return gap == 2 && waitedMs >= 8000;
    }
}
