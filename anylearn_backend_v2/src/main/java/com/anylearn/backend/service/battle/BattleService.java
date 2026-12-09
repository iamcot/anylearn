package com.anylearn.backend.service.battle;

import com.anylearn.backend.service.achievement.AchievementService;
import com.anylearn.backend.service.fun.CoinService;
import com.anylearn.backend.service.fun.FunSettings;
import com.anylearn.backend.service.fun.GameEventService;
import com.anylearn.backend.service.quiz.QuizBoardRules;
import com.anylearn.backend.service.quiz.QuizGameService;
import com.anylearn.backend.service.quiz.QuizItems;
import com.anylearn.backend.service.quiz.QuizRules;
import com.anylearn.backend.service.quiz.QuizSettings;
import com.anylearn.backend.service.sticker.StickerService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Võ đài Leo (plan 23). Every match, whatever its mode, runs on the same engine: one row per question in `battle_turns`,
 * worked forward lazily whenever a player reads the state or answers ({@link #advance}), under a lock on the match row.
 * There is no websocket and no timer: the phone polls, the server clock decides. The right answer, and the answer of a
 * ghost, a bot or a monster, never leave the server before the turn is resolved.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class BattleService {

    public static final String STATUS_WAITING = "waiting";
    public static final String STATUS_LIVE = "live";
    public static final String STATUS_ENDED = "ended";
    public static final String STATUS_ABORTED = "aborted";
    public static final String ACHIEVEMENT_TYPE = "battle";
    public static final Map<String, String> SKILL_TEXT = Map.of(
            BattleRules.SKILL_FOG, "Mây mù: một đáp án bị che vài giây đầu. Đúng liền 3 câu để xua mây.",
            BattleRules.SKILL_WIND, "Gió lốc: trả lời sai thì câu sau bị bớt thời gian.",
            BattleRules.SKILL_STONE, "Giáp đá: chỉ đòn từ combo 3 trở lên mới đánh đủ sức.",
            BattleRules.SKILL_HEAL, "Hồi sức: sai 2 câu liền thì trùm hồi máu.");
    public static final List<String> REGION_NAMES = List.of("Đồi Cỏ Non", "Rừng Lá Thì Thầm", "Thung Lũng Mây", "Biển Gương",
            "Hang Pha Lê", "Thư Viện Bay", "Núi Lửa Đố Vui", "Lâu Đài Sao");

    private final JdbcTemplate jdbc;
    private final Clock clock;
    private final BattleSettings settings;
    private final QuizGameService quiz;
    private final QuizSettings quizSettings;
    private final CoinService coins;
    private final FunSettings funSettings;
    private final GameEventService events;
    private final AchievementService achievements;
    private final StickerService stickers;
    private final ObjectMapper mapper;

    private final Random random = new Random();

    // ---------------------------------------------------------------- rows

    record Match(long id, String mode, String status, int rank, long p1, Long p2, String f1, String f2, String p2Name,
                 int hp1, int hp2, int max1, int max2, int combo1, int combo2, int best1, int best2, int wrongRun1,
                 boolean ready1, boolean ready2, Long stageId, Long ghostMatchId, Long ghostUserId, Integer ghostRate,
                 int qCount, Integer levelFixed, String items1, String items2, String lifelines1, String roomCode,
                 Integer winner, boolean ko, boolean flagged1, boolean flagged2, String result1, String result2,
                 LocalDateTime startsAt, LocalDateTime endedAt, LocalDateTime createdAt) {
        boolean stage() { return BattleRules.MODE_STAGE.equals(mode); }
        boolean ranked() { return BattleRules.RANKED.contains(mode); }
        /** Side 2 is a person who answers (live, friend). */
        boolean twoHumans() { return BattleRules.MODE_LIVE.equals(mode) || BattleRules.MODE_FRIEND.equals(mode); }
        int sideOf(long userId) { return p1 == userId ? 1 : (p2 != null && p2 == userId ? 2 : 0); }
    }

    record Turn(long id, long matchId, int qNo, long questionId, int difficulty, int[] order, int seconds, LocalDateTime opensAt,
                LocalDateTime expiresAt, int cut1, int cut2, int extra1, String hidden1, Integer fog, Integer a1, Integer ms1,
                Integer c1, Integer a2, Integer ms2, Integer c2, int d1, int d2, String move1, String move2, Integer firstHit,
                int heal2, String note, boolean flag1, boolean flag2, LocalDateTime resolvedAt) {
        boolean resolved() { return resolvedAt != null; }
        LocalDateTime deadline(int side) {
            return side == 1 ? expiresAt.minusNanos(cut1 * 1_000_000L).plusNanos(extra1 * 1_000_000L) : expiresAt.minusNanos(cut2 * 1_000_000L);
        }
    }

    record Question(long id, String topic, int difficulty, String body, String[] options, int correct, String explanation) {}

    record Stage(long id, int region, int stageNo, String kind, String monsterKey, String monsterName, String skill, int hp,
                 int questions, int damage, int energy, boolean active) {}

    private LocalDateTime now() { return LocalDateTime.now(clock); }

    private LocalDate today() { return LocalDate.now(clock); }

    private long epoch(LocalDateTime t) { return t == null ? 0 : t.atZone(clock.getZone()).toInstant().toEpochMilli(); }

    private static LocalDateTime time(ResultSet rs, String col) throws SQLException {
        Timestamp t = rs.getTimestamp(col);
        return t == null ? null : t.toLocalDateTime();
    }

    private static Integer intOrNull(ResultSet rs, String col) throws SQLException {
        Object v = rs.getObject(col);
        return v == null ? null : ((Number) v).intValue();
    }

    private static Long longOrNull(ResultSet rs, String col) throws SQLException {
        Object v = rs.getObject(col);
        return v == null ? null : ((Number) v).longValue();
    }

    private static Match toMatch(ResultSet rs) throws SQLException {
        return new Match(rs.getLong("id"), rs.getString("mode"), rs.getString("status"), rs.getInt("rank_idx"), rs.getLong("p1_id"),
                longOrNull(rs, "p2_id"), rs.getString("p1_fighter"), rs.getString("p2_fighter"), rs.getString("p2_name"),
                rs.getInt("hp1"), rs.getInt("hp2"), rs.getInt("hp_max1"), rs.getInt("hp_max2"), rs.getInt("combo1"), rs.getInt("combo2"),
                rs.getInt("best_combo1"), rs.getInt("best_combo2"), rs.getInt("wrong_run1"), rs.getInt("ready1") == 1, rs.getInt("ready2") == 1,
                longOrNull(rs, "stage_id"), longOrNull(rs, "ghost_match_id"), longOrNull(rs, "ghost_user_id"), intOrNull(rs, "ghost_rate"),
                rs.getInt("q_count"), intOrNull(rs, "level_fixed"), rs.getString("items1"), rs.getString("items2"), rs.getString("lifelines1"),
                rs.getString("room_code"), intOrNull(rs, "winner"), rs.getInt("ko") == 1, rs.getInt("flagged1") == 1, rs.getInt("flagged2") == 1,
                rs.getString("result1"), rs.getString("result2"), time(rs, "starts_at"), time(rs, "ended_at"), time(rs, "created_at"));
    }

    private static Turn toTurn(ResultSet rs) throws SQLException {
        return new Turn(rs.getLong("id"), rs.getLong("match_id"), rs.getInt("q_no"), rs.getLong("question_id"), rs.getInt("difficulty"),
                parseInts(rs.getString("option_order")), rs.getInt("seconds"), time(rs, "opens_at"), time(rs, "expires_at"),
                rs.getInt("cut1"), rs.getInt("cut2"), rs.getInt("extra1"), rs.getString("hidden1"), intOrNull(rs, "fog"),
                intOrNull(rs, "a1"), intOrNull(rs, "ms1"), intOrNull(rs, "c1"), intOrNull(rs, "a2"), intOrNull(rs, "ms2"), intOrNull(rs, "c2"),
                rs.getInt("d1"), rs.getInt("d2"), rs.getString("move1"), rs.getString("move2"), intOrNull(rs, "first_hit"),
                rs.getInt("heal2"), rs.getString("note"), rs.getInt("flag1") == 1, rs.getInt("flag2") == 1, time(rs, "resolved_at"));
    }

    private static Stage toStage(ResultSet rs) throws SQLException {
        return new Stage(rs.getLong("id"), rs.getInt("region"), rs.getInt("stage_no"), rs.getString("kind"), rs.getString("monster_key"),
                rs.getString("monster_name"), rs.getString("skill"), rs.getInt("hp"), rs.getInt("questions"), rs.getInt("damage"),
                rs.getInt("energy"), rs.getInt("active") == 1);
    }

    private static Question toQuestion(ResultSet rs) throws SQLException {
        return new Question(rs.getLong("id"), rs.getString("topic"), rs.getInt("difficulty"), rs.getString("body"),
                new String[]{rs.getString("opt_a"), rs.getString("opt_b"), rs.getString("opt_c"), rs.getString("opt_d")},
                rs.getInt("correct"), rs.getString("explanation"));
    }

    private static int[] parseInts(String text) {
        if (text == null || text.isBlank()) return new int[0];
        String[] parts = text.split(",");
        int[] out = new int[parts.length];
        for (int i = 0; i < parts.length; i++) out[i] = Integer.parseInt(parts[i].trim());
        return out;
    }

    private static String join(int[] values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) sb.append(i == 0 ? "" : ",").append(values[i]);
        return sb.toString();
    }

    private static int indexOf(int[] order, int original) {
        for (int i = 0; i < order.length; i++) if (order[i] == original) return i;
        return -1;
    }

    private static List<String> csv(String text) {
        if (text == null || text.isBlank()) return new ArrayList<>();
        return new ArrayList<>(Arrays.asList(text.split(",")));
    }

    private static final String MATCH_COLS = "SELECT * FROM battle_matches WHERE id = ?";

    private Match match(long id) {
        List<Match> rows = jdbc.query(MATCH_COLS, (rs, i) -> toMatch(rs), id);
        if (rows.isEmpty()) throw new IllegalStateException("Không tìm thấy trận đấu");
        return rows.get(0);
    }

    private Match lockMatch(long id) {
        List<Match> rows = jdbc.query(MATCH_COLS + " FOR UPDATE", (rs, i) -> toMatch(rs), id);
        if (rows.isEmpty()) throw new IllegalStateException("Không tìm thấy trận đấu");
        return rows.get(0);
    }

    private List<Turn> turns(long matchId) {
        return jdbc.query("SELECT * FROM battle_turns WHERE match_id = ? ORDER BY q_no", (rs, i) -> toTurn(rs), matchId);
    }

    private Turn lastTurn(long matchId) {
        List<Turn> rows = jdbc.query("SELECT * FROM battle_turns WHERE match_id = ? ORDER BY q_no DESC LIMIT 1", (rs, i) -> toTurn(rs), matchId);
        return rows.isEmpty() ? null : rows.get(0);
    }

    private Question question(long id) {
        return jdbc.queryForObject("SELECT id, topic, difficulty, body, opt_a, opt_b, opt_c, opt_d, correct, explanation FROM quiz_questions WHERE id = ?",
                (rs, i) -> toQuestion(rs), id);
    }

    private Stage stage(long id) {
        List<Stage> rows = jdbc.query("SELECT * FROM battle_stages WHERE id = ?", (rs, i) -> toStage(rs), id);
        if (rows.isEmpty()) throw new IllegalStateException("Không tìm thấy màn chơi");
        return rows.get(0);
    }

    private String userName(long userId) {
        List<String> rows = jdbc.query("SELECT name FROM users WHERE id = ?", (rs, i) -> rs.getString("name"), userId);
        return QuizBoardRules.displayName(rows.isEmpty() ? null : rows.get(0));
    }

    // ---------------------------------------------------------------- profile

    private void ensureProfile(long userId) {
        jdbc.update("INSERT IGNORE INTO battle_profiles (user_id) VALUES (?)", userId);
    }

    private String fighterOf(long userId) {
        ensureProfile(userId);
        String key = jdbc.queryForObject("SELECT fighter FROM battle_profiles WHERE user_id = ?", String.class, userId);
        int best = quiz.rankOf(userId)[1];
        return BattleRules.fighterOpen(key, best) ? key : BattleRules.FIGHTERS.get(0).key();
    }

    private void requireOn(String key) {
        if (!funSettings.enabled() || !settings.enabled()) throw new IllegalStateException("Võ đài Leo đang tạm đóng");
        if (key != null && !settings.on(key)) throw new IllegalStateException("Chế độ này đang tạm đóng");
    }

    /** The lobby: rank, energy, items, fighters, regions, stats and a match in progress to resume. */
    @Transactional
    public Map<String, Object> lobby(long userId) {
        ensureProfile(userId);
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("enabled", funSettings.enabled() && settings.enabled());
        out.put("modes", Map.of("ranked", settings.on("ranked_enabled"), "stage", settings.on("stage_enabled"),
                "live", settings.on("live_enabled"), "friend", settings.on("friend_enabled")));
        out.put("coinName", funSettings.coinName());
        out.put("coins", coins.balance(userId));
        out.put("rank", quiz.rankView(userId));
        out.put("energy", quiz.energyView(userId));
        Map<String, Integer> owned = quiz.ownedItems(userId);
        Map<String, Object> items = new LinkedHashMap<>();
        for (String k : List.of(QuizItems.MULT2, QuizItems.MULT3, QuizItems.SHIELD, QuizItems.FIFTY, QuizItems.TIME)) {
            items.put(k, Map.of("label", QuizItems.LABELS.get(k), "qty", owned.getOrDefault(k, 0)));
        }
        out.put("items", items);
        int best = quiz.rankOf(userId)[1];
        String chosen = fighterOf(userId);
        List<Map<String, Object>> fighters = new ArrayList<>();
        for (BattleRules.Fighter f : BattleRules.FIGHTERS) {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("key", f.key());
            row.put("name", f.name());
            row.put("color", f.color());
            row.put("open", best >= f.unlockRank());
            row.put("unlockRank", QuizRules.RANKS.get(Math.min(f.unlockRank(), QuizRules.RANKS.size() - 1)).label());
            row.put("chosen", f.key().equals(chosen));
            fighters.add(row);
        }
        out.put("fighters", fighters);
        out.put("stats", jdbc.queryForMap("SELECT matches, wins, losses, best_combo AS bestCombo, specials, ultimates FROM battle_profiles WHERE user_id = ?", userId));
        out.put("regions", regionsSummary(userId, best));
        out.put("rankedEnergy", settings.n("ranked_energy"));
        out.put("rankedHp", settings.n("ranked_hp"));
        out.put("rankedQuestions", settings.n("ranked_questions"));
        out.put("queueWaitSeconds", settings.n("queue_wait_seconds"));
        out.put("winCoins", settings.n("win_coins"));
        out.put("winRewardsLeft", winRewardsLeft(userId));
        out.put("seconds", List.of(settings.n("sec_1"), settings.n("sec_2"), settings.n("sec_3"), settings.n("sec_4"), settings.n("sec_5")));
        List<Long> active = jdbc.queryForList("SELECT id FROM battle_matches WHERE (p1_id = ? OR p2_id = ?) AND status IN ('waiting', 'live') ORDER BY id DESC LIMIT 1",
                Long.class, userId, userId);
        out.put("activeMatchId", active.isEmpty() ? null : active.get(0));
        List<Map<String, Object>> emotes = new ArrayList<>();
        for (BattleRules.Emote e : BattleRules.EMOTES) emotes.add(Map.of("key", e.key(), "text", e.text()));
        out.put("emotes", emotes);
        return out;
    }

    private int winRewardsLeft(long userId) {
        Map<String, Object> row = jdbc.queryForMap("SELECT reward_day, rewards_today FROM battle_profiles WHERE user_id = ?", userId);
        Object day = row.get("reward_day");
        int used = day != null && day.toString().startsWith(today().toString()) ? ((Number) row.get("rewards_today")).intValue() : 0;
        return Math.max(settings.n("win_rewards_daily") - used, 0);
    }

    private List<Map<String, Object>> regionsSummary(long userId, int bestRank) {
        Map<Integer, int[]> stars = new HashMap<>();
        jdbc.query("SELECT s.region, COUNT(*) AS stages, COALESCE(SUM(p.best_stars), 0) AS got, COALESCE(SUM(p.best_stars > 0), 0) AS cleared "
                        + "FROM battle_stages s LEFT JOIN battle_stage_progress p ON p.stage_id = s.id AND p.user_id = ? WHERE s.active = 1 GROUP BY s.region",
                rs -> { stars.put(rs.getInt("region"), new int[]{rs.getInt("stages"), rs.getInt("got"), rs.getInt("cleared")}); }, userId);
        Set<Integer> chests = new HashSet<>(jdbc.queryForList("SELECT region FROM battle_region_rewards WHERE user_id = ?", Integer.class, userId));
        List<Map<String, Object>> out = new ArrayList<>();
        for (int r = 0; r < REGION_NAMES.size(); r++) {
            int[] s = stars.getOrDefault(r, new int[]{0, 0, 0});
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("region", r);
            row.put("name", REGION_NAMES.get(r));
            row.put("rankName", QuizRules.RANKS.get(r).label());
            row.put("rankKey", QuizRules.RANKS.get(r).key());
            row.put("open", bestRank >= r);
            row.put("stages", s[0]);
            row.put("cleared", s[2]);
            row.put("stars", s[1]);
            row.put("maxStars", s[0] * 3);
            row.put("chest", chests.contains(r));
            out.add(row);
        }
        return out;
    }

    /** The map of one region: every stage with the person's stars and whether it is open. */
    public Map<String, Object> region(long userId, int region) {
        if (region < 0 || region >= REGION_NAMES.size()) throw new IllegalStateException("Không có vùng này");
        int best = quiz.rankOf(userId)[1];
        Map<Long, Integer> got = new HashMap<>();
        jdbc.query("SELECT stage_id, best_stars FROM battle_stage_progress WHERE user_id = ?", rs -> { got.put(rs.getLong("stage_id"), rs.getInt("best_stars")); }, userId);
        List<Stage> stages = jdbc.query("SELECT * FROM battle_stages WHERE region = ? AND active = 1 ORDER BY stage_no", (rs, i) -> toStage(rs), region);
        List<Map<String, Object>> rows = new ArrayList<>();
        boolean prevCleared = true;
        for (Stage s : stages) {
            int stars = got.getOrDefault(s.id(), 0);
            Map<String, Object> row = stageView(s);
            row.put("stars", stars);
            row.put("open", best >= region && prevCleared);
            rows.add(row);
            prevCleared = stars > 0;
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("region", region);
        out.put("name", REGION_NAMES.get(region));
        out.put("rankName", QuizRules.RANKS.get(region).label());
        out.put("open", best >= region);
        out.put("stages", rows);
        out.put("chest", !jdbc.queryForList("SELECT region FROM battle_region_rewards WHERE user_id = ? AND region = ?", Integer.class, userId, region).isEmpty());
        out.put("chestCoins", settings.n("region_coins"));
        out.put("energy", quiz.energyView(userId));
        return out;
    }

    private Map<String, Object> stageView(Stage s) {
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("id", s.id());
        row.put("region", s.region());
        row.put("regionName", REGION_NAMES.get(Math.min(Math.max(s.region(), 0), REGION_NAMES.size() - 1)));
        row.put("stageNo", s.stageNo());
        row.put("kind", s.kind());
        row.put("monsterKey", s.monsterKey());
        row.put("monsterName", s.monsterName());
        row.put("skill", s.skill());
        row.put("skillText", s.skill() == null ? null : SKILL_TEXT.get(s.skill()));
        row.put("hp", s.hp());
        row.put("questions", s.questions());
        row.put("energy", s.energy());
        return row;
    }

    @Transactional
    public Map<String, Object> setFighter(long userId, String key) {
        int best = quiz.rankOf(userId)[1];
        if (!BattleRules.fighterOpen(key, best)) throw new IllegalStateException("Bạn chưa mở nhân vật này");
        ensureProfile(userId);
        jdbc.update("UPDATE battle_profiles SET fighter = ? WHERE user_id = ?", key, userId);
        return lobby(userId);
    }

    private void requireNoActive(long userId) {
        // work old matches forward first: a match left hours ago ends by itself here, a stale room closes
        for (Long id : jdbc.queryForList("SELECT id FROM battle_matches WHERE (p1_id = ? OR p2_id = ?) AND status IN ('waiting', 'live')", Long.class, userId, userId)) {
            Match m = lockMatch(id);
            if (STATUS_WAITING.equals(m.status()) && m.createdAt() != null && m.createdAt().isBefore(now().minusMinutes(settings.n("room_minutes")))) {
                jdbc.update("UPDATE battle_matches SET status = 'aborted', ended_at = ? WHERE id = ?", Timestamp.valueOf(now()), id);
            } else if (STATUS_LIVE.equals(m.status())) {
                advance(m);
            }
        }
        Integer n = jdbc.queryForObject("SELECT COUNT(*) FROM battle_matches WHERE (p1_id = ? OR p2_id = ?) AND status IN ('waiting', 'live')", Integer.class, userId, userId);
        if (n != null && n > 0) throw new IllegalStateException("Bạn đang có một trận chưa xong, vào tiếp trận đó nhé");
    }

    private static List<String> prepItems(String mult, boolean shield) {
        List<String> items = new ArrayList<>();
        if (mult != null && !mult.isBlank()) {
            if (!QuizItems.MULT2.equals(mult) && !QuizItems.MULT3.equals(mult)) throw new IllegalArgumentException("Sao may mắn không hợp lệ");
            items.add(mult);
        }
        if (shield) items.add(QuizItems.SHIELD);
        return items;
    }

    // ---------------------------------------------------------------- creating matches

    private long insertMatch(String mode, String status, int rank, long p1, Long p2, String f1, String f2, String p2Name,
                             int hp1, int hp2, int qCount, Long stageId, Long ghostMatch, Long ghostUser, Integer ghostRate,
                             Integer levelFixed, String items1, String items2, String roomCode, LocalDateTime startsAt) {
        GeneratedKeyHolder keys = new GeneratedKeyHolder();
        jdbc.update(con -> {
            var ps = con.prepareStatement("INSERT INTO battle_matches (mode, status, rank_idx, p1_id, p2_id, p1_fighter, p2_fighter, p2_name, hp1, hp2, hp_max1, hp_max2, q_count, stage_id, ghost_match_id, ghost_user_id, ghost_rate, level_fixed, items1, items2, room_code, starts_at, created_at) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            int i = 1;
            ps.setString(i++, mode);
            ps.setString(i++, status);
            ps.setInt(i++, rank);
            ps.setLong(i++, p1);
            ps.setObject(i++, p2);
            ps.setString(i++, f1);
            ps.setString(i++, f2);
            ps.setString(i++, p2Name);
            ps.setInt(i++, hp1);
            ps.setInt(i++, hp2);
            ps.setInt(i++, hp1);
            ps.setInt(i++, hp2);
            ps.setInt(i++, qCount);
            ps.setObject(i++, stageId);
            ps.setObject(i++, ghostMatch);
            ps.setObject(i++, ghostUser);
            ps.setObject(i++, ghostRate);
            ps.setObject(i++, levelFixed);
            ps.setString(i++, items1);
            ps.setString(i++, items2);
            ps.setString(i++, roomCode);
            ps.setTimestamp(i++, startsAt == null ? null : Timestamp.valueOf(startsAt));
            ps.setTimestamp(i, Timestamp.valueOf(now()));
            return ps;
        }, keys);
        return Objects.requireNonNull(keys.getKey()).longValue();
    }

    /** Starts a stage of Hành trình Võ đài against its monster. */
    @Transactional
    public Map<String, Object> startStage(long userId, long stageId) {
        requireOn("stage_enabled");
        requireNoActive(userId);
        Stage s = stage(stageId);
        if (!s.active()) throw new IllegalStateException("Màn này đang đóng");
        int best = quiz.rankOf(userId)[1];
        if (best < s.region()) throw new IllegalStateException("Đạt hạng " + QuizRules.RANKS.get(s.region()).label() + " ở Leo rank để mở vùng này");
        if (s.stageNo() > 1) {
            Integer prev = jdbc.queryForObject("SELECT COUNT(*) FROM battle_stages s JOIN battle_stage_progress p ON p.stage_id = s.id AND p.user_id = ? "
                    + "WHERE s.region = ? AND s.stage_no < ? AND s.active = 1 AND p.best_stars > 0", Integer.class, userId, s.region(), s.stageNo());
            Integer need = jdbc.queryForObject("SELECT COUNT(*) FROM battle_stages WHERE region = ? AND stage_no < ? AND active = 1", Integer.class, s.region(), s.stageNo());
            if (prev == null || need == null || prev < need) throw new IllegalStateException("Qua màn trước để mở màn này nhé");
        }
        quiz.spendEnergyAmount(userId, s.energy());
        long id = insertMatch(BattleRules.MODE_STAGE, STATUS_LIVE, s.region(), userId, null, fighterOf(userId), s.monsterKey(), s.monsterName(),
                settings.n("stage_hp"), s.hp(), s.questions(), s.id(), null, null, null, null, "", "", null, now().plusNanos(settings.n("countdown_ms") * 1_000_000L));
        events.record(userId, GameEventService.GAME_BATTLE, "match", BattleRules.MODE_STAGE + " " + s.id(), 0);
        return state(userId, id, null);
    }

    /** Starts a ranked match against a recorded match of someone of the same rank, or "Leo máy" when none fits. */
    @Transactional
    public Map<String, Object> startRanked(long userId, String mult, boolean shield) {
        requireOn("ranked_enabled");
        requireNoActive(userId);
        List<String> items = prepItems(mult, shield);
        quiz.requireItems(userId, items);
        int rank = quiz.rankOf(userId)[0];
        quiz.spendEnergyAmount(userId, settings.n("ranked_energy"));
        quiz.consumeItems(userId, items, "battle");
        jdbc.update("DELETE FROM battle_queue WHERE user_id = ?", userId);
        int hp = settings.n("ranked_hp");
        LocalDateTime starts = now().plusNanos(settings.n("countdown_ms") * 1_000_000L);
        Map<String, Object> ghost = pickGhost(userId, rank);
        long id;
        if (ghost != null) {
            id = insertMatch(BattleRules.MODE_GHOST, STATUS_LIVE, rank, userId, null, fighterOf(userId), (String) ghost.get("fighter"), (String) ghost.get("name"),
                    hp, hp, settings.n("ranked_questions"), null, (Long) ghost.get("matchId"), (Long) ghost.get("userId"), (Integer) ghost.get("rate"),
                    null, String.join(",", items), "", null, starts);
        } else {
            String botFighter = BattleRules.FIGHTERS.get(1 + random.nextInt(BattleRules.FIGHTERS.size() - 1)).key();
            id = insertMatch(BattleRules.MODE_BOT, STATUS_LIVE, rank, userId, null, fighterOf(userId), botFighter, "Leo máy",
                    hp, hp, settings.n("ranked_questions"), null, null, null, BattleRules.botRate(rank), null, String.join(",", items), "", null, starts);
        }
        events.record(userId, GameEventService.GAME_BATTLE, "match", ghost != null ? BattleRules.MODE_GHOST : BattleRules.MODE_BOT, 0);
        return state(userId, id, null);
    }

    /** A finished, unflagged ranked match of another person of this rank, recent enough, with enough answered questions. */
    private Map<String, Object> pickGhost(long userId, int rank) {
        Timestamp since = Timestamp.valueOf(now().minusDays(settings.n("ghost_days")));
        List<Map<String, Object>> rows = jdbc.queryForList(
                "SELECT m.id, m.p1_id, m.p1_fighter, COUNT(t.id) AS turns, COALESCE(SUM(t.c1), 0) AS rights FROM battle_matches m "
                        + "JOIN battle_turns t ON t.match_id = m.id AND t.a1 IS NOT NULL AND t.a1 >= 0 "
                        + "WHERE m.mode IN ('ghost', 'bot', 'live') AND m.status = 'ended' AND m.rank_idx = ? AND m.p1_id <> ? AND m.flagged1 = 0 AND m.ended_at > ? "
                        + "GROUP BY m.id, m.p1_id, m.p1_fighter HAVING COUNT(t.id) >= ? ORDER BY RAND() LIMIT 1",
                rank, userId, since, settings.n("ghost_min_turns"));
        if (rows.isEmpty()) return null;
        Map<String, Object> r = rows.get(0);
        long owner = ((Number) r.get("p1_id")).longValue();
        int turns = ((Number) r.get("turns")).intValue();
        int rights = ((Number) r.get("rights")).intValue();
        Map<String, Object> out = new HashMap<>();
        out.put("matchId", ((Number) r.get("id")).longValue());
        out.put("userId", owner);
        out.put("fighter", r.get("p1_fighter"));
        out.put("name", userName(owner));
        out.put("rate", turns == 0 ? 50 : rights * 100 / turns);
        return out;
    }

    // ---------------------------------------------------------------- live queue

    /** Joins (or refreshes) the queue for a live ranked match and tries to pair at once. */
    @Transactional
    public Map<String, Object> queueJoin(long userId, String mult, boolean shield) {
        requireOn("live_enabled");
        requireOn("ranked_enabled");
        requireNoActive(userId);
        List<String> items = prepItems(mult, shield);
        quiz.requireItems(userId, items);
        Map<String, Object> energy = quiz.energyView(userId);
        if (((Number) energy.get("value")).intValue() < settings.n("ranked_energy")) {
            throw new IllegalStateException("Cần " + settings.n("ranked_energy") + " năng lượng để vào trận");
        }
        int rank = quiz.rankOf(userId)[0];
        Timestamp at = Timestamp.valueOf(now());
        jdbc.update("REPLACE INTO battle_queue (user_id, rank_idx, items, joined_at, seen_at, match_id) VALUES (?, ?, ?, ?, ?, NULL)",
                userId, rank, String.join(",", items), at, at);
        return queuePoll(userId);
    }

    /** Called every second while waiting: `{matchId}` once paired, else how long the person has waited. */
    @Transactional
    public Map<String, Object> queuePoll(long userId) {
        List<Map<String, Object>> mine = jdbc.queryForList("SELECT rank_idx, items, joined_at, match_id FROM battle_queue WHERE user_id = ? FOR UPDATE", userId);
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("queueWaitSeconds", settings.n("queue_wait_seconds"));
        if (mine.isEmpty()) {
            out.put("waiting", false);
            return out;
        }
        Map<String, Object> me = mine.get(0);
        if (me.get("match_id") != null) {
            long matchId = ((Number) me.get("match_id")).longValue();
            jdbc.update("DELETE FROM battle_queue WHERE user_id = ?", userId);
            out.put("waiting", false);
            out.put("matchId", matchId);
            return out;
        }
        LocalDateTime now = now();
        jdbc.update("UPDATE battle_queue SET seen_at = ? WHERE user_id = ?", Timestamp.valueOf(now), userId);
        LocalDateTime joined = toLdt(me.get("joined_at"));
        long waited = Duration.between(joined, now).toMillis();
        int myRank = ((Number) me.get("rank_idx")).intValue();
        List<Map<String, Object>> others = jdbc.queryForList(
                "SELECT user_id, rank_idx, items, joined_at FROM battle_queue WHERE match_id IS NULL AND user_id <> ? AND seen_at > ? ORDER BY joined_at FOR UPDATE",
                userId, Timestamp.valueOf(now.minusSeconds(6)));
        for (Map<String, Object> o : others) {
            long otherId = ((Number) o.get("user_id")).longValue();
            long otherWaited = Duration.between(toLdt(o.get("joined_at")), now).toMillis();
            if (!BattleRules.rankGapOk(((Number) o.get("rank_idx")).intValue() - myRank, Math.max(waited, otherWaited))) continue;
            Long matchId = pairLive(otherId, csv((String) o.get("items")), userId, csv((String) me.get("items")));
            if (matchId == null) continue;
            jdbc.update("UPDATE battle_queue SET match_id = ? WHERE user_id = ?", matchId, otherId);
            jdbc.update("DELETE FROM battle_queue WHERE user_id = ?", userId);
            out.put("waiting", false);
            out.put("matchId", matchId);
            return out;
        }
        out.put("waiting", true);
        out.put("waitedSeconds", waited / 1000);
        return out;
    }

    private static LocalDateTime toLdt(Object v) {
        if (v instanceof LocalDateTime l) return l;
        if (v instanceof Timestamp t) return t.toLocalDateTime();
        return LocalDateTime.parse(String.valueOf(v).replace(' ', 'T'));
    }

    /** Pays the energy and items of both and makes the match; null when one of them cannot pay any more (that one leaves the queue). */
    private Long pairLive(long first, List<String> items1, long second, List<String> items2) {
        int cost = settings.n("ranked_energy");
        for (long[] pair : new long[][]{{first, 0}, {second, 1}}) {
            long u = pair[0];
            try {
                quiz.requireItems(u, pair[1] == 0 ? items1 : items2);
                Map<String, Object> energy = quiz.energyView(u);
                if (((Number) energy.get("value")).intValue() < cost) throw new IllegalStateException("energy");
            } catch (RuntimeException e) {
                jdbc.update("DELETE FROM battle_queue WHERE user_id = ?", u);
                return null;
            }
        }
        quiz.spendEnergyAmount(first, cost);
        quiz.spendEnergyAmount(second, cost);
        quiz.consumeItems(first, items1, "battle");
        quiz.consumeItems(second, items2, "battle");
        int rank = Math.min(quiz.rankOf(first)[0], quiz.rankOf(second)[0]);
        int hp = settings.n("ranked_hp");
        long id = insertMatch(BattleRules.MODE_LIVE, STATUS_LIVE, rank, first, second, fighterOf(first), fighterOf(second), null, hp, hp,
                settings.n("ranked_questions"), null, null, null, null, null, String.join(",", items1), String.join(",", items2), null,
                now().plusNanos((settings.n("countdown_ms") + 2000) * 1_000_000L));
        events.record(first, GameEventService.GAME_BATTLE, "match", BattleRules.MODE_LIVE, 0);
        events.record(second, GameEventService.GAME_BATTLE, "match", BattleRules.MODE_LIVE, 0);
        return id;
    }

    @Transactional
    public Map<String, Object> queueLeave(long userId) {
        jdbc.update("DELETE FROM battle_queue WHERE user_id = ? AND match_id IS NULL", userId);
        return Map.of("waiting", false);
    }

    // ---------------------------------------------------------------- friend rooms

    @Transactional
    public Map<String, Object> createRoom(long userId, int questions, int level, int hp) {
        requireOn("friend_enabled");
        requireNoActive(userId);
        if (!BattleRules.friendOptionsOk(questions, level, hp)) throw new IllegalArgumentException("Luật phòng không hợp lệ");
        String code = null;
        Timestamp fresh = Timestamp.valueOf(now().minusMinutes(settings.n("room_minutes")));
        for (int i = 0; i < 20 && code == null; i++) {
            String c = BattleRules.roomCode(random);
            Integer used = jdbc.queryForObject("SELECT COUNT(*) FROM battle_matches WHERE room_code = ? AND status IN ('waiting', 'live') AND created_at > ?", Integer.class, c, fresh);
            if (used == null || used == 0) code = c;
        }
        if (code == null) throw new IllegalStateException("Chưa tạo được phòng, bạn thử lại nhé");
        int rank = quiz.rankOf(userId)[0];
        long id = insertMatch(BattleRules.MODE_FRIEND, STATUS_WAITING, rank, userId, null, fighterOf(userId), null, null, hp, hp, questions,
                null, null, null, null, level == 0 ? null : level, "", "", code, null);
        return state(userId, id, null);
    }

    @Transactional
    public Map<String, Object> joinRoom(long userId, String code) {
        requireOn("friend_enabled");
        String clean = code == null ? "" : code.replaceAll("[^0-9]", "");
        Timestamp fresh = Timestamp.valueOf(now().minusMinutes(settings.n("room_minutes")));
        List<Long> ids = jdbc.queryForList("SELECT id FROM battle_matches WHERE room_code = ? AND mode = 'friend' AND status = 'waiting' AND created_at > ? ORDER BY id DESC LIMIT 1",
                Long.class, clean, fresh);
        if (ids.isEmpty()) throw new IllegalStateException("Không tìm thấy phòng " + clean + ", bạn kiểm tra lại mã nhé");
        Match m = lockMatch(ids.get(0));
        if (m.p1() == userId || (m.p2() != null && m.p2() == userId)) return state(userId, m.id(), null);
        requireNoActive(userId);
        if (m.p2() != null) throw new IllegalStateException("Phòng đã đủ hai người");
        jdbc.update("UPDATE battle_matches SET p2_id = ?, p2_fighter = ?, ready2 = 0 WHERE id = ?", userId, fighterOf(userId), m.id());
        return state(userId, m.id(), null);
    }

    /** Ready switch in a friend room; when both are ready the match starts after the countdown. */
    @Transactional
    public Map<String, Object> ready(long userId, long matchId, boolean ready) {
        Match m = lockMatch(matchId);
        int side = m.sideOf(userId);
        if (side == 0) throw new IllegalStateException("Bạn không ở phòng này");
        if (!STATUS_WAITING.equals(m.status())) return state(userId, matchId, null);
        jdbc.update("UPDATE battle_matches SET ready" + side + " = ? WHERE id = ?", ready ? 1 : 0, matchId);
        Match after = match(matchId);
        if (after.p2() != null && after.ready1() && after.ready2()) {
            jdbc.update("UPDATE battle_matches SET status = 'live', starts_at = ? WHERE id = ?",
                    Timestamp.valueOf(now().plusNanos(settings.n("countdown_ms") * 1_000_000L)), matchId);
            events.record(after.p1(), GameEventService.GAME_BATTLE, "match", BattleRules.MODE_FRIEND, 0);
            events.record(after.p2(), GameEventService.GAME_BATTLE, "match", BattleRules.MODE_FRIEND, 0);
        }
        return state(userId, matchId, null);
    }

    /** Leaves a waiting room (the host closes it), or gives up a match that is running (the other side wins). */
    @Transactional
    public Map<String, Object> leave(long userId, long matchId) {
        Match m = lockMatch(matchId);
        int side = m.sideOf(userId);
        if (side == 0) throw new IllegalStateException("Bạn không ở trận này");
        if (STATUS_WAITING.equals(m.status())) {
            if (side == 1) jdbc.update("UPDATE battle_matches SET status = 'aborted', ended_at = ? WHERE id = ?", Timestamp.valueOf(now()), matchId);
            else jdbc.update("UPDATE battle_matches SET p2_id = NULL, p2_fighter = NULL, ready2 = 0, ready1 = 0 WHERE id = ?", matchId);
            return Map.of("left", true);
        }
        if (STATUS_LIVE.equals(m.status())) {
            advance(m);
            m = match(matchId);
            if (STATUS_LIVE.equals(m.status())) {
                jdbc.update("UPDATE battle_matches SET hp" + side + " = 0 WHERE id = ?", matchId);
                finish(match(matchId), true);
            }
        }
        return state(userId, matchId, null);
    }

    // ---------------------------------------------------------------- the engine

    /** Works the match forward to the present: opens turns, resolves expired ones, ends the match. */
    void advance(Match start) {
        Match m = start;
        for (int guard = 0; guard < 200; guard++) {
            if (!STATUS_LIVE.equals(m.status()) || m.startsAt() == null || now().isBefore(m.startsAt())) return;
            Turn t = lastTurn(m.id());
            if (t == null) {
                createTurn(m, 1, m.startsAt(), null);
                return;
            }
            if (!t.resolved()) {
                if (allAnswered(m, t) || pastDeadline(m, t)) {
                    resolve(m, t);
                    m = match(m.id());
                    continue;
                }
                return;
            }
            if (t.qNo() >= m.qCount()) {
                finish(m, false);
                return;
            }
            LocalDateTime opens = t.resolvedAt().plusNanos(settings.n("reveal_ms") * 1_000_000L);
            createTurn(m, t.qNo() + 1, opens, t);
            m = match(m.id());
            Turn created = lastTurn(m.id());
            if (created == null || !pastDeadline(m, created)) return;
        }
    }

    private boolean allAnswered(Match m, Turn t) {
        if (t.a1() == null) return false;
        return !m.twoHumans() || t.a2() != null;
    }

    private boolean pastDeadline(Match m, Turn t) {
        LocalDateTime limit = t.deadline(1);
        if (m.twoHumans() && t.deadline(2).isAfter(limit)) limit = t.deadline(2);
        return now().isAfter(limit.plusNanos(settings.n("grace_ms") * 1_000_000L));
    }

    private int pickDifficulty(Match m) {
        if (m.levelFixed() != null && m.levelFixed() >= 1 && m.levelFixed() <= 5) return m.levelFixed();
        String key = QuizRules.RANKS.get(Math.min(Math.max(m.rank(), 0), QuizRules.RANKS.size() - 1)).key();
        int[] mix = quizSettings.rankMix().get(key);
        return QuizRules.pickDifficulty(mix, random.nextDouble());
    }

    private static List<Integer> levelOrder(int difficulty) {
        List<Integer> order = new ArrayList<>();
        order.add(difficulty);
        for (int step = 1; step < 5; step++) {
            if (difficulty - step >= 1) order.add(difficulty - step);
            if (difficulty + step <= 5) order.add(difficulty + step);
        }
        return order;
    }

    /** A question of `level` (then nearer levels) not used in this match, and if possible not seen by the players lately. */
    private Question pickQuestion(Match m, int level) {
        Timestamp since = Timestamp.valueOf(now().minusDays(settings.n("no_repeat_days")));
        long p2 = m.p2() == null ? -1 : m.p2();
        for (boolean fresh : new boolean[]{true, false}) {
            for (int l : levelOrder(level)) {
                StringBuilder sql = new StringBuilder("SELECT id, topic, difficulty, body, opt_a, opt_b, opt_c, opt_d, correct, explanation FROM quiz_questions q "
                        + "WHERE q.status = 'active' AND q.difficulty = ? AND q.id NOT IN (SELECT question_id FROM battle_turns WHERE match_id = ?)");
                List<Object> args = new ArrayList<>(List.of(l, m.id()));
                if (fresh) {
                    sql.append(" AND q.id NOT IN (SELECT t.question_id FROM battle_turns t JOIN battle_matches bm ON bm.id = t.match_id "
                            + "WHERE (bm.p1_id IN (?, ?) OR bm.p2_id IN (?, ?)) AND t.opens_at > ?)");
                    args.addAll(List.of(m.p1(), p2, m.p1(), p2, since));
                }
                sql.append(" ORDER BY RAND() LIMIT 1");
                List<Question> rows = jdbc.query(sql.toString(), (rs, i) -> toQuestion(rs), args.toArray());
                if (!rows.isEmpty()) return rows.get(0);
            }
        }
        return null;
    }

    private int[] shuffled() {
        List<Integer> list = new ArrayList<>(List.of(0, 1, 2, 3));
        Collections.shuffle(list, random);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    private void createTurn(Match m, int qNo, LocalDateTime opens, Turn previous) {
        BattleRules.Params p = settings.params();
        Question q = null;
        Integer presetCorrect = null;
        Integer presetMs = null;
        boolean presetTimeout = false;
        if (BattleRules.MODE_GHOST.equals(m.mode()) && m.ghostMatchId() != null) {
            List<Map<String, Object>> rec = jdbc.queryForList("SELECT question_id, a1, c1, ms1 FROM battle_turns WHERE match_id = ? AND q_no = ?", m.ghostMatchId(), qNo);
            if (!rec.isEmpty()) {
                Map<String, Object> r = rec.get(0);
                List<Question> same = jdbc.query("SELECT id, topic, difficulty, body, opt_a, opt_b, opt_c, opt_d, correct, explanation FROM quiz_questions WHERE id = ? AND status = 'active'",
                        (rs, i) -> toQuestion(rs), ((Number) r.get("question_id")).longValue());
                if (!same.isEmpty()) {
                    q = same.get(0);
                    Object a = r.get("a1");
                    presetTimeout = a == null || ((Number) a).intValue() < 0;
                    presetCorrect = r.get("c1") == null ? 0 : ((Number) r.get("c1")).intValue();
                    presetMs = r.get("ms1") == null ? null : ((Number) r.get("ms1")).intValue();
                }
            }
        }
        if (q == null) q = pickQuestion(m, pickDifficulty(m));
        if (q == null) {
            // the bank is empty: end the match where it stands
            finish(m, false);
            return;
        }
        int seconds = BattleRules.seconds(p, q.difficulty(), q.body() == null ? 0 : q.body().length());
        int[] order = shuffled();
        int correctShown = indexOf(order, q.correct());
        // time cuts carried from the previous turn: the star storm of the other side, the wind of a boss after a wrong answer
        int cut1 = 0;
        int cut2 = 0;
        Stage stage = m.stage() && m.stageId() != null ? stage(m.stageId()) : null;
        if (previous != null) {
            if (BattleRules.MOVE_STARS.equals(previous.move2())) cut1 += p.stunMs();
            if (BattleRules.MOVE_STARS.equals(previous.move1()) && m.twoHumans()) cut2 += p.stunMs();
            if (stage != null && BattleRules.SKILL_WIND.equals(stage.skill()) && (previous.c1() == null || previous.c1() == 0)) cut1 += p.windMs();
        }
        cut1 = Math.min(cut1, (seconds - 3) * 1000);
        cut2 = Math.min(cut2, (seconds - 3) * 1000);
        Integer fog = stage != null && BattleRules.SKILL_FOG.equals(stage.skill()) && m.combo1() < 3 ? random.nextInt(4) : null;

        Integer a2 = null, ms2 = null, c2 = null;
        if (BattleRules.MODE_GHOST.equals(m.mode()) || BattleRules.MODE_BOT.equals(m.mode())) {
            boolean right;
            if (presetCorrect != null) {
                right = presetCorrect == 1;
                ms2 = presetMs == null ? null : Math.min(presetMs, seconds * 1000);
            } else {
                right = BattleRules.simulatedRight(m.ghostRate() == null ? 50 : m.ghostRate(), random);
                ms2 = BattleRules.simulatedMs(seconds, random);
            }
            if (presetTimeout) {
                a2 = -1;
                c2 = 0;
                ms2 = null;
            } else {
                a2 = right ? correctShown : (correctShown + 1 + random.nextInt(3)) % 4;
                c2 = right ? 1 : 0;
                if (ms2 == null) ms2 = BattleRules.simulatedMs(seconds, random);
            }
        }
        LocalDateTime expires = opens.plusSeconds(seconds);
        jdbc.update("INSERT INTO battle_turns (match_id, q_no, question_id, difficulty, option_order, seconds, opens_at, expires_at, cut1, cut2, fog, a2, ms2, c2) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                m.id(), qNo, q.id(), q.difficulty(), join(order), seconds, Timestamp.valueOf(opens), Timestamp.valueOf(expires),
                Math.max(cut1, 0), Math.max(cut2, 0), fog, a2, ms2, c2);
        jdbc.update("UPDATE quiz_questions SET times_served = times_served + 1 WHERE id = ?", q.id());
    }

    private void resolve(Match m, Turn t) {
        BattleRules.Params p = settings.params();
        Question q = question(t.questionId());
        int correctShown = indexOf(t.order(), q.correct());
        Stage stage = m.stage() && m.stageId() != null ? stage(m.stageId()) : null;
        boolean c1 = t.a1() != null && t.a1() >= 0 && t.a1() == correctShown;
        boolean c2;
        if (stage != null) c2 = false;
        else if (m.twoHumans()) c2 = t.a2() != null && t.a2() >= 0 && t.a2() == correctShown;
        else c2 = t.c2() != null && t.c2() == 1;
        int combo1 = c1 ? m.combo1() + 1 : 0;
        int combo2 = stage != null ? 0 : (c2 ? m.combo2() + 1 : 0);
        long total1 = Duration.between(t.opensAt(), t.deadline(1)).toMillis();
        long total2 = Duration.between(t.opensAt(), t.deadline(2)).toMillis();
        BattleRules.Hit h1 = c1 ? BattleRules.hit(p, t.difficulty(), t.ms1() == null ? total1 : t.ms1(), total1, combo1,
                stage != null && BattleRules.SKILL_STONE.equals(stage.skill())) : null;
        BattleRules.Hit h2 = c2 ? BattleRules.hit(p, t.difficulty(), t.ms2() == null ? total2 : t.ms2(), total2, combo2, false) : null;

        int hp1 = m.hp1();
        int hp2 = m.hp2();
        int d1 = 0;
        int d2 = 0;
        String move1 = h1 == null ? null : h1.move();
        String move2 = h2 == null ? null : h2.move();
        Integer first = null;
        int heal = 0;
        int wrongRun = c1 ? 0 : m.wrongRun1() + 1;
        StringBuilder note = new StringBuilder();
        if (stage != null) {
            if (h1 != null) {
                d1 = h1.damage();
                hp2 -= d1;
                if (BattleRules.SKILL_STONE.equals(stage.skill()) && combo1 < 3) note.append("Giáp đá chặn bớt đòn. ");
            }
            if (!c1 && hp2 > 0) {
                d2 = stage.damage();
                move2 = "quai";
                hp1 -= d2;
                if (BattleRules.SKILL_HEAL.equals(stage.skill()) && wrongRun >= 2) {
                    heal = Math.min(p.healHp(), m.max2() - hp2);
                    hp2 += heal;
                    wrongRun = 0;
                    if (heal > 0) note.append(stage.monsterName()).append(" hồi ").append(heal).append(" máu. ");
                }
                if (BattleRules.SKILL_WIND.equals(stage.skill())) note.append("Gió lốc: câu sau bớt thời gian. ");
            }
        } else if (h1 != null && h2 != null) {
            first = BattleRules.firstHitter(t.ms1(), t.ms2());
            if (first == 1) {
                d1 = h1.damage();
                hp2 -= d1;
                if (hp2 > 0) { d2 = h2.damage(); hp1 -= d2; } else move2 = null;
            } else {
                d2 = h2.damage();
                hp1 -= d2;
                if (hp1 > 0) { d1 = h1.damage(); hp2 -= d1; } else move1 = null;
            }
        } else {
            if (h1 != null) { d1 = h1.damage(); hp2 -= d1; }
            if (h2 != null) { d2 = h2.damage(); hp1 -= d2; }
        }
        hp1 = Math.max(hp1, 0);
        hp2 = Math.max(hp2, 0);
        int fastMs = settings.n("flag_fast_ms");
        boolean flag1 = t.flag1() || (c1 && t.ms1() != null && BattleRules.flagged(true, t.ms1(), fastMs, false));
        boolean flag2 = t.flag2() || (m.twoHumans() && c2 && t.ms2() != null && BattleRules.flagged(true, t.ms2(), fastMs, false));

        jdbc.update("UPDATE battle_turns SET a1 = COALESCE(a1, -1), a2 = CASE WHEN ? = 1 THEN COALESCE(a2, -1) ELSE a2 END, c1 = ?, c2 = ?, d1 = ?, d2 = ?, move1 = ?, move2 = ?, "
                        + "first_hit = ?, heal2 = ?, note = ?, flag1 = ?, flag2 = ?, resolved_at = ? WHERE id = ?",
                m.twoHumans() ? 1 : 0, c1 ? 1 : 0, stage != null ? 0 : (c2 ? 1 : 0), d1, d2, move1, move2, first, heal,
                note.isEmpty() ? null : note.toString().trim(), flag1 ? 1 : 0, flag2 ? 1 : 0, Timestamp.valueOf(now()), t.id());
        jdbc.update("UPDATE battle_matches SET hp1 = ?, hp2 = ?, combo1 = ?, combo2 = ?, best_combo1 = GREATEST(best_combo1, ?), best_combo2 = GREATEST(best_combo2, ?), "
                        + "wrong_run1 = ?, flagged1 = GREATEST(flagged1, ?), flagged2 = GREATEST(flagged2, ?) WHERE id = ?",
                hp1, hp2, combo1, combo2, combo1, combo2, wrongRun, flag1 ? 1 : 0, flag2 ? 1 : 0, m.id());
        if (c1) jdbc.update("UPDATE quiz_questions SET times_correct = times_correct + 1 WHERE id = ?", q.id());
        if (move1 != null && BattleRules.special(move1)) special(m.p1(), move1);
        if (m.twoHumans() && m.p2() != null && move2 != null && BattleRules.special(move2)) special(m.p2(), move2);
        if (hp1 <= 0 || hp2 <= 0) finish(match(m.id()), true);
    }

    private void special(long userId, String move) {
        ensureProfile(userId);
        jdbc.update("UPDATE battle_profiles SET specials = specials + 1, ultimates = ultimates + ? WHERE user_id = ?",
                BattleRules.MOVE_ULTIMATE.equals(move) ? 1 : 0, userId);
        events.record(userId, GameEventService.GAME_BATTLE, "special", move, 0);
        if (BattleRules.MOVE_ULTIMATE.equals(move)) {
            achievements.grant(userId, ACHIEVEMENT_TYPE, "ultimate", "Tuyệt kỹ đầu tiên ở Võ đài Leo", "Đúng liền 10 câu trong một trận", "tuyet_ky");
        }
    }

    // ---------------------------------------------------------------- the end of a match

    private void finish(Match m, boolean ko) {
        if (!STATUS_LIVE.equals(m.status())) return;
        List<Turn> list = turns(m.id());
        long right1 = 0, right2 = 0;
        for (Turn t : list) {
            if (t.c1() != null && t.c1() == 1 && t.ms1() != null) right1 += t.ms1();
            if (t.c2() != null && t.c2() == 1 && t.ms2() != null) right2 += t.ms2();
        }
        int winner = BattleRules.winner(m.stage(), m.hp1(), m.max1(), m.hp2(), m.max2(), right1, right2);
        String lastMove1 = null;
        String lastMove2 = null;
        for (Turn t : list) {
            if (t.move1() != null) lastMove1 = t.move1();
            if (t.move2() != null) lastMove2 = t.move2();
        }
        jdbc.update("UPDATE battle_matches SET status = 'ended', winner = ?, ko = ?, ended_at = ? WHERE id = ?", winner, ko ? 1 : 0, Timestamp.valueOf(now()), m.id());
        Map<String, Object> r1 = settle(m, 1, winner, lastMove1);
        writeResult(m.id(), 1, r1);
        if (m.twoHumans() && m.p2() != null) {
            Map<String, Object> r2 = settle(m, 2, winner, lastMove2);
            writeResult(m.id(), 2, r2);
        }
    }

    private void writeResult(long matchId, int side, Map<String, Object> result) {
        try {
            jdbc.update("UPDATE battle_matches SET result" + side + " = ? WHERE id = ?", mapper.writeValueAsString(result), matchId);
        } catch (Exception e) {
            log.warn("[battle] result of match {} side {} not saved: {}", matchId, side, e.getMessage());
        }
    }

    /** Stats, stars, coins and rewards of one side; the outcome is seen from that side (1 = won). */
    private Map<String, Object> settle(Match m, int side, int winner, String lastMove) {
        long userId = side == 1 ? m.p1() : m.p2();
        int mine = winner == 0 ? 0 : (winner == side ? 1 : 2);
        boolean won = mine == 1;
        int hp = side == 1 ? m.hp1() : m.hp2();
        int max = side == 1 ? m.max1() : m.max2();
        int bestCombo = side == 1 ? m.best1() : m.best2();
        boolean flagged = side == 1 ? m.flagged1() : m.flagged2();
        List<String> items = csv(side == 1 ? m.items1() : m.items2());
        ensureProfile(userId);
        jdbc.update("UPDATE battle_profiles SET matches = matches + 1, wins = wins + ?, losses = losses + ?, best_combo = GREATEST(best_combo, ?) WHERE user_id = ?",
                won ? 1 : 0, mine == 2 ? 1 : 0, bestCombo, userId);
        events.record(userId, GameEventService.GAME_BATTLE, won ? "win" : mine == 2 ? "lose" : "draw", m.mode(), 0);

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("outcome", won ? "win" : mine == 2 ? "lose" : "draw");
        out.put("ko", m.hp1() <= 0 || m.hp2() <= 0);
        out.put("flagged", flagged);
        out.put("bestCombo", bestCombo);
        out.put("coins", 0);
        if (m.ranked()) {
            int mult = items.contains(QuizItems.MULT3) ? 3 : items.contains(QuizItems.MULT2) ? 2 : 1;
            boolean shield = items.contains(QuizItems.SHIELD);
            int winStars = BattleRules.winStars(hp, max, lastMove);
            Map<String, Object> rank = quiz.applyBattle(userId, mine, winStars, mult, shield, flagged);
            out.put("rank", rank);
            out.put("flawless", won && winStars == 2);
            if (won && !flagged && settings.n("win_coins") > 0 && winRewardsLeft(userId) > 0) {
                int paid = (int) coins.credit(userId, settings.n("win_coins"), CoinService.SOURCE_BATTLE, "Thắng trận Võ đài Leo");
                jdbc.update("UPDATE battle_profiles SET rewards_today = CASE WHEN reward_day = ? THEN rewards_today + 1 ELSE 1 END, reward_day = ? WHERE user_id = ?",
                        today(), today(), userId);
                out.put("coins", paid);
            }
        } else if (m.stage() && m.stageId() != null) {
            out.putAll(settleStage(userId, stage(m.stageId()), won, hp, max));
        }
        return out;
    }

    private Map<String, Object> settleStage(long userId, Stage s, boolean won, int hp, int max) {
        Map<String, Object> out = new LinkedHashMap<>();
        int stars = BattleRules.stageStars(won, hp, max);
        out.put("stageStars", stars);
        if (!won) return out;
        List<Integer> before = jdbc.queryForList("SELECT best_stars FROM battle_stage_progress WHERE user_id = ? AND stage_id = ?", Integer.class, userId, s.id());
        boolean first = before.isEmpty() || before.get(0) == 0;
        jdbc.update("INSERT INTO battle_stage_progress (user_id, stage_id, best_stars, clears, first_clear_at) VALUES (?, ?, ?, 1, ?) "
                        + "ON DUPLICATE KEY UPDATE best_stars = GREATEST(best_stars, VALUES(best_stars)), clears = clears + 1, first_clear_at = COALESCE(first_clear_at, VALUES(first_clear_at))",
                userId, s.id(), stars, Timestamp.valueOf(now()));
        events.record(userId, GameEventService.GAME_BATTLE, "stage_clear", s.region() + "-" + s.stageNo() + " " + stars, 0);
        out.put("firstClear", first);
        if (first) {
            int pay = switch (s.kind()) {
                case "boss" -> settings.n("boss_coins");
                case "elite" -> settings.n("elite_coins");
                default -> settings.n("stage_coins");
            };
            if (pay > 0) out.put("coins", (int) coins.credit(userId, pay, CoinService.SOURCE_BATTLE, "Qua màn " + s.monsterName()));
            if ("boss".equals(s.kind())) {
                if (settings.on("boss_sticker")) {
                    try {
                        out.put("sticker", stickers.dropRandom(userId, "battle", "boss:" + s.id()));
                    } catch (Exception e) {
                        log.warn("[battle] boss sticker for user {} not given: {}", userId, e.getMessage());
                    }
                }
                out.put("achievement", achievements.grant(userId, ACHIEVEMENT_TYPE, "boss:" + s.id(), "Hạ " + s.monsterName(),
                        "Vùng " + REGION_NAMES.get(Math.min(s.region(), REGION_NAMES.size() - 1)) + " ở Võ đài Leo", s.monsterKey()));
            }
        }
        Integer full = jdbc.queryForObject("SELECT COUNT(*) FROM battle_stages s LEFT JOIN battle_stage_progress p ON p.stage_id = s.id AND p.user_id = ? "
                + "WHERE s.region = ? AND s.active = 1 AND COALESCE(p.best_stars, 0) < 3", Integer.class, userId, s.region());
        if (full != null && full == 0 && jdbc.update("INSERT IGNORE INTO battle_region_rewards (user_id, region) VALUES (?, ?)", userId, s.region()) == 1) {
            Map<String, Object> chest = new LinkedHashMap<>();
            int coinsChest = settings.n("region_coins");
            if (coinsChest > 0) chest.put("coins", (int) coins.credit(userId, coinsChest, CoinService.SOURCE_BATTLE, "Rương vùng " + REGION_NAMES.get(s.region())));
            List<String> given = quiz.grantRandomItems(userId, settings.n("region_items"), "battle", "region:" + s.region());
            List<String> labels = new ArrayList<>();
            for (String g : given) labels.add(QuizItems.LABELS.get(g));
            chest.put("items", labels);
            out.put("chest", chest);
            events.record(userId, GameEventService.GAME_BATTLE, "chest", String.valueOf(s.region()), coinsChest);
        }
        return out;
    }

    // ---------------------------------------------------------------- playing

    /** Reads (and works forward) a match; `sinceEmote` returns only newer emotes. */
    @Transactional
    public Map<String, Object> state(long userId, long matchId, Long sinceEmote) {
        Match m = lockMatch(matchId);
        int side = m.sideOf(userId);
        if (side == 0) throw new IllegalStateException("Bạn không ở trận này");
        if (STATUS_WAITING.equals(m.status()) && m.createdAt() != null && m.createdAt().isBefore(now().minusMinutes(settings.n("room_minutes")))) {
            jdbc.update("UPDATE battle_matches SET status = 'aborted', ended_at = ? WHERE id = ?", Timestamp.valueOf(now()), matchId);
        }
        advance(m);
        return view(match(matchId), side, sinceEmote);
    }

    /** `option` is the shown position 0..3 (null = no answer); `away` = the page was hidden during the question. */
    @Transactional
    public Map<String, Object> answer(long userId, long matchId, int qNo, Integer option, boolean away) {
        Match m = lockMatch(matchId);
        int side = m.sideOf(userId);
        if (side == 0) throw new IllegalStateException("Bạn không ở trận này");
        advance(m);
        m = match(matchId);
        if (!STATUS_LIVE.equals(m.status())) return view(m, side, null);
        Turn t = lastTurn(matchId);
        if (t == null || t.qNo() != qNo || t.resolved()) return view(m, side, null);
        LocalDateTime now = now();
        if (now.isBefore(t.opensAt())) throw new IllegalStateException("Câu hỏi chưa mở");
        Integer done = side == 1 ? t.a1() : t.a2();
        if (done != null && (side == 1 || m.twoHumans())) return view(m, side, null);
        boolean late = now.isAfter(t.deadline(side).plusNanos(settings.n("grace_ms") * 1_000_000L));
        int chosen = option == null || late || option < 0 || option > 3 ? -1 : option;
        if (side == 1 && t.hidden1() != null && chosen >= 0 && Arrays.stream(parseInts(t.hidden1())).anyMatch(h -> h == chosen)) {
            throw new IllegalStateException("Đáp án này đã bị loại");
        }
        int ms = (int) Math.min(Duration.between(t.opensAt(), now).toMillis(), Integer.MAX_VALUE);
        boolean flag = away && settings.on("flag_away");
        jdbc.update("UPDATE battle_turns SET a" + side + " = ?, ms" + side + " = ?, flag" + side + " = GREATEST(flag" + side + ", ?) WHERE id = ?",
                chosen, chosen < 0 ? null : ms, flag ? 1 : 0, t.id());
        Turn after = lastTurn(matchId);
        if (allAnswered(m, after)) resolve(m, after);
        advanceIfReady(matchId);
        return view(match(matchId), side, null);
    }

    private void advanceIfReady(long matchId) {
        Match m = match(matchId);
        Turn t = lastTurn(matchId);
        // the next question is made only once its reveal time has passed (advance does it on the next read)
        if (t != null && !t.resolved()) advance(m);
    }

    /** 50:50 or "Thêm giờ" inside a stage (quiz items, at most `lifelines` per stage). */
    @Transactional
    public Map<String, Object> lifeline(long userId, long matchId, String item) {
        Match m = lockMatch(matchId);
        if (m.sideOf(userId) != 1 || !m.stage()) throw new IllegalStateException("Vật phẩm chỉ dùng được ở Hành trình Võ đài");
        if (!QuizItems.FIFTY.equals(item) && !QuizItems.TIME.equals(item)) throw new IllegalArgumentException("Vật phẩm không dùng được trong trận");
        advance(m);
        m = match(matchId);
        Turn t = lastTurn(matchId);
        if (!STATUS_LIVE.equals(m.status()) || t == null || t.resolved() || now().isBefore(t.opensAt()) || t.a1() != null) {
            throw new IllegalStateException("Chưa có câu hỏi để dùng vật phẩm");
        }
        List<String> used = csv(m.lifelines1());
        if (used.size() >= settings.n("lifelines")) throw new IllegalStateException("Mỗi màn chỉ dùng " + settings.n("lifelines") + " vật phẩm");
        if (QuizItems.FIFTY.equals(item) && t.hidden1() != null) throw new IllegalStateException("Câu này đã dùng 50:50");
        if (QuizItems.TIME.equals(item) && t.extra1() > 0) throw new IllegalStateException("Câu này đã thêm giờ");
        quiz.requireItems(userId, List.of(item));
        quiz.consumeItems(userId, List.of(item), "battle:" + matchId);
        if (QuizItems.FIFTY.equals(item)) {
            Question q = question(t.questionId());
            int correctShown = indexOf(t.order(), q.correct());
            List<Integer> wrong = new ArrayList<>(List.of(0, 1, 2, 3));
            wrong.remove((Integer) correctShown);
            Collections.shuffle(wrong, random);
            jdbc.update("UPDATE battle_turns SET hidden1 = ? WHERE id = ?", Math.min(wrong.get(0), wrong.get(1)) + "," + Math.max(wrong.get(0), wrong.get(1)), t.id());
        } else {
            jdbc.update("UPDATE battle_turns SET extra1 = ? WHERE id = ?", settings.n("extra_seconds") * 1000, t.id());
        }
        used.add(item);
        jdbc.update("UPDATE battle_matches SET lifelines1 = ? WHERE id = ?", String.join(",", used), matchId);
        return view(match(matchId), 1, null);
    }

    /** A preset emote in a live or friend match. */
    @Transactional
    public Map<String, Object> emote(long userId, long matchId, String key) {
        Match m = lockMatch(matchId);
        int side = m.sideOf(userId);
        if (side == 0 || !m.twoHumans()) throw new IllegalStateException("Biểu cảm chỉ dùng khi đấu với người");
        if (BattleRules.emote(key) == null) throw new IllegalArgumentException("Biểu cảm không hợp lệ");
        Integer sent = jdbc.queryForObject("SELECT COUNT(*) FROM battle_emotes WHERE match_id = ? AND side = ?", Integer.class, matchId, side);
        if (sent != null && sent >= settings.n("emotes_per_match")) throw new IllegalStateException("Bạn đã dùng hết biểu cảm của trận này");
        jdbc.update("INSERT INTO battle_emotes (match_id, side, emote, created_at) VALUES (?, ?, ?, ?)", matchId, side, key, Timestamp.valueOf(now()));
        return Map.of("sent", true);
    }

    /** Recent matches of the person, for "Xem lại trận". */
    public List<Map<String, Object>> history(long userId) {
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT id, mode, winner, ko, p1_id, p2_id, p2_name, ended_at FROM battle_matches "
                + "WHERE (p1_id = ? OR p2_id = ?) AND status = 'ended' ORDER BY id DESC LIMIT 20", userId, userId);
        List<Map<String, Object>> out = new ArrayList<>();
        for (Map<String, Object> r : rows) {
            int side = ((Number) r.get("p1_id")).longValue() == userId ? 1 : 2;
            Object w = r.get("winner");
            int winner = w == null ? 0 : ((Number) w).intValue();
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("id", r.get("id"));
            row.put("mode", r.get("mode"));
            row.put("outcome", winner == 0 ? "draw" : winner == side ? "win" : "lose");
            Object other = side == 1 ? r.get("p2_id") : r.get("p1_id");
            row.put("opponent", other != null ? userName(((Number) other).longValue()) : r.get("p2_name"));
            row.put("endedAt", r.get("ended_at") == null ? 0 : epoch(toLdt(r.get("ended_at"))));
            out.add(row);
        }
        return out;
    }

    /** Every question of a finished match with both answers and the explanation. */
    public Map<String, Object> review(long userId, long matchId) {
        Match m = match(matchId);
        int side = m.sideOf(userId);
        if (side == 0) throw new IllegalStateException("Bạn không ở trận này");
        if (!STATUS_ENDED.equals(m.status()) && !STATUS_ABORTED.equals(m.status())) throw new IllegalStateException("Trận chưa kết thúc");
        List<Map<String, Object>> rows = new ArrayList<>();
        for (Turn t : turns(matchId)) {
            if (!t.resolved()) continue;
            Question q = question(t.questionId());
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("qNo", t.qNo());
            row.put("body", q.body());
            List<String> options = new ArrayList<>();
            for (int o : t.order()) options.add(q.options()[o]);
            row.put("options", options);
            row.put("correctIndex", indexOf(t.order(), q.correct()));
            row.put("explanation", q.explanation());
            row.put("difficulty", t.difficulty());
            row.put("levelLabel", QuizRules.LEVEL_LABELS.get(t.difficulty()));
            Integer mineA = side == 1 ? t.a1() : t.a2();
            row.put("mine", mineA == null || mineA < 0 ? null : mineA);
            row.put("mineCorrect", side == 1 ? Objects.equals(t.c1(), 1) : Objects.equals(t.c2(), 1));
            rows.add(row);
        }
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("id", matchId);
        out.put("mode", m.mode());
        out.put("questions", rows);
        return out;
    }

    // ---------------------------------------------------------------- the view

    private Map<String, Object> fighterSide(Match m, int side, boolean me) {
        Map<String, Object> out = new LinkedHashMap<>();
        boolean one = side == 1;
        Long uid = one ? Long.valueOf(m.p1()) : m.p2();
        String name;
        String kind;
        if (one || (m.twoHumans() && uid != null)) {
            name = uid == null ? null : userName(uid);
            kind = "player";
        } else if (m.stage()) {
            name = m.p2Name();
            kind = "monster";
        } else {
            name = m.p2Name();
            kind = BattleRules.MODE_GHOST.equals(m.mode()) ? "ghost" : BattleRules.MODE_BOT.equals(m.mode()) ? "bot" : "player";
        }
        out.put("name", me ? "Bạn" : name);
        out.put("realName", name);
        out.put("kind", kind);
        String f = one ? m.f1() : m.f2();
        out.put("fighter", f);
        if (!"monster".equals(kind) && f != null) {
            BattleRules.Fighter fr = BattleRules.fighter(f);
            out.put("fighterName", fr.name());
            out.put("color", fr.color());
        }
        out.put("hp", one ? m.hp1() : m.hp2());
        out.put("hpMax", one ? m.max1() : m.max2());
        out.put("combo", one ? m.combo1() : m.combo2());
        out.put("bestCombo", one ? m.best1() : m.best2());
        return out;
    }

    private Map<String, Object> view(Match m, int side, Long sinceEmote) {
        int other = side == 1 ? 2 : 1;
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("id", m.id());
        out.put("mode", m.mode());
        out.put("status", m.status());
        out.put("serverNow", clock.millis());
        out.put("startsAt", m.startsAt() == null ? null : epoch(m.startsAt()));
        out.put("qCount", m.qCount());
        out.put("revealMs", settings.n("reveal_ms"));
        out.put("me", fighterSide(m, side, true));
        out.put("opp", fighterSide(m, other, false));
        if (m.stage() && m.stageId() != null) {
            Stage s = stage(m.stageId());
            Map<String, Object> sv = stageView(s);
            sv.put("lifelinesLeft", Math.max(settings.n("lifelines") - csv(m.lifelines1()).size(), 0));
            sv.put("fogMs", settings.n("fog_ms"));
            out.put("stage", sv);
        }
        if (BattleRules.MODE_FRIEND.equals(m.mode())) {
            Map<String, Object> room = new LinkedHashMap<>();
            room.put("code", m.roomCode());
            room.put("host", side == 1);
            room.put("meReady", side == 1 ? m.ready1() : m.ready2());
            room.put("oppReady", side == 1 ? m.ready2() : m.ready1());
            room.put("oppJoined", m.p2() != null);
            room.put("questions", m.qCount());
            room.put("level", m.levelFixed() == null ? 0 : m.levelFixed());
            room.put("levelLabel", m.levelFixed() == null ? "Theo hạng chủ phòng" : QuizRules.LEVEL_LABELS.get(m.levelFixed()));
            room.put("hp", m.max1());
            out.put("room", room);
        }

        List<Turn> list = STATUS_WAITING.equals(m.status()) ? List.of() : turns(m.id());
        Turn current = null;
        Turn last = null;
        for (Turn t : list) {
            if (t.resolved()) last = t;
            else current = t;
        }
        if (current != null) out.put("turn", turnView(m, current, side));
        if (last != null) {
            out.put("last", lastView(m, last, side));
            if (current == null && STATUS_LIVE.equals(m.status())) {
                out.put("nextOpensAt", epoch(last.resolvedAt().plusNanos(settings.n("reveal_ms") * 1_000_000L)));
            }
        }
        if (STATUS_ENDED.equals(m.status())) {
            Map<String, Object> result = new LinkedHashMap<>();
            String raw = side == 1 ? m.result1() : m.result2();
            if (raw != null) {
                try {
                    result.putAll(mapper.readValue(raw, Map.class));
                } catch (Exception e) {
                    log.warn("[battle] result of match {} unreadable: {}", m.id(), e.getMessage());
                }
            }
            if (!result.containsKey("outcome")) {
                int w = m.winner() == null ? 0 : m.winner();
                result.put("outcome", w == 0 ? "draw" : w == side ? "win" : "lose");
            }
            result.put("questionsPlayed", list.stream().filter(Turn::resolved).count());
            long right = list.stream().filter(t -> t.resolved() && Objects.equals(side == 1 ? t.c1() : t.c2(), 1)).count();
            result.put("right", right);
            int dealt = 0;
            for (Turn t : list) dealt += side == 1 ? t.d1() : t.d2();
            result.put("damage", dealt);
            out.put("result", result);
        }
        if (m.twoHumans()) {
            List<Map<String, Object>> emotes = new ArrayList<>();
            jdbc.query("SELECT id, side, emote, created_at FROM battle_emotes WHERE match_id = ? AND id > ? ORDER BY id DESC LIMIT 10",
                    rs -> {
                        BattleRules.Emote e = BattleRules.emote(rs.getString("emote"));
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("id", rs.getLong("id"));
                        row.put("mine", rs.getInt("side") == side);
                        row.put("text", e == null ? rs.getString("emote") : e.text());
                        row.put("at", epoch(time(rs, "created_at")));
                        emotes.add(row);
                    }, m.id(), sinceEmote == null ? 0 : sinceEmote);
            Collections.reverse(emotes);
            out.put("emotes", emotes);
        }
        return out;
    }

    private Map<String, Object> turnView(Match m, Turn t, int side) {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("qNo", t.qNo());
        out.put("difficulty", t.difficulty());
        out.put("levelLabel", QuizRules.LEVEL_LABELS.get(t.difficulty()));
        out.put("seconds", t.seconds());
        out.put("opensAt", epoch(t.opensAt()));
        out.put("expiresAt", epoch(t.deadline(side)));
        out.put("cutMs", side == 1 ? t.cut1() : t.cut2());
        Integer mine = side == 1 ? t.a1() : t.a2();
        out.put("answered", mine != null && (side == 1 || m.twoHumans()));
        out.put("myAnswer", mine == null || mine < 0 || !(side == 1 || m.twoHumans()) ? null : mine);
        if (m.twoHumans()) out.put("oppAnswered", (side == 1 ? t.a2() : t.a1()) != null);
        if (!now().isBefore(t.opensAt())) {
            Question q = question(t.questionId());
            out.put("body", q.body());
            List<String> options = new ArrayList<>();
            for (int o : t.order()) options.add(q.options()[o]);
            out.put("options", options);
            out.put("topicLabel", jdbc.query("SELECT label FROM quiz_topics WHERE topic_key = ?", (rs, i) -> rs.getString("label"), q.topic()).stream().findFirst().orElse(q.topic()));
            if (side == 1 && t.hidden1() != null) out.put("hidden", Arrays.stream(parseInts(t.hidden1())).boxed().toList());
            if (t.fog() != null && side == 1) out.put("fog", t.fog());
        }
        return out;
    }

    private Map<String, Object> lastView(Match m, Turn t, int side) {
        Question q = question(t.questionId());
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("qNo", t.qNo());
        out.put("correctIndex", indexOf(t.order(), q.correct()));
        out.put("explanation", q.explanation());
        out.put("resolvedAt", epoch(t.resolvedAt()));
        out.put("me", sideResult(t, side, true));
        out.put("opp", sideResult(t, side == 1 ? 2 : 1, m.twoHumans() || !m.stage()));
        out.put("first", t.firstHit() == null ? null : (t.firstHit() == side ? "me" : "opp"));
        out.put("heal", side == 1 ? t.heal2() : 0);
        out.put("note", t.note());
        return out;
    }

    private static Map<String, Object> sideResult(Turn t, int side, boolean answers) {
        Map<String, Object> out = new LinkedHashMap<>();
        Integer a = side == 1 ? t.a1() : t.a2();
        out.put("answer", answers && a != null && a >= 0 ? a : null);
        out.put("correct", Objects.equals(side == 1 ? t.c1() : t.c2(), 1));
        out.put("ms", side == 1 ? t.ms1() : t.ms2());
        out.put("damage", side == 1 ? t.d1() : t.d2());
        out.put("move", side == 1 ? t.move1() : t.move2());
        return out;
    }
}
