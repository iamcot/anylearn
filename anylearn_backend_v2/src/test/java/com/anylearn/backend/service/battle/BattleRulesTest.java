package com.anylearn.backend.service.battle;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class BattleRulesTest {

    private final BattleRules.Params p = BattleRules.defaults();

    @Test
    void secondsGrowWithDifficultyAndLongText() {
        assertEquals(8, BattleRules.seconds(p, 1, 50));
        assertEquals(20, BattleRules.seconds(p, 5, 50));
        assertEquals(11, BattleRules.seconds(p, 2, 121));      // 1 char past 120 = +1 s
        assertEquals(15, BattleRules.seconds(p, 2, 2000));     // capped at +5 s
        assertEquals(8, BattleRules.seconds(p, 0, 10));        // out of range clamps to level 1
    }

    @Test
    void movesFollowTheStreak() {
        assertEquals(BattleRules.MOVE_NORMAL, BattleRules.moveFor(1));
        assertEquals(BattleRules.MOVE_NORMAL, BattleRules.moveFor(2));
        assertEquals(BattleRules.MOVE_DOUBLE, BattleRules.moveFor(3));
        assertEquals(BattleRules.MOVE_DOUBLE, BattleRules.moveFor(4));
        assertEquals(BattleRules.MOVE_PALM, BattleRules.moveFor(5));
        assertEquals(BattleRules.MOVE_NORMAL, BattleRules.moveFor(6));
        assertEquals(BattleRules.MOVE_STARS, BattleRules.moveFor(7));
        assertEquals(BattleRules.MOVE_ULTIMATE, BattleRules.moveFor(10));
        assertEquals(BattleRules.MOVE_ULTIMATE, BattleRules.moveFor(20));
        assertTrue(BattleRules.special(BattleRules.MOVE_PALM));
        assertFalse(BattleRules.special(BattleRules.MOVE_DOUBLE));
    }

    @Test
    void speedThirds() {
        assertEquals(115, BattleRules.speedPercent(p, 3000, 9000));
        assertEquals(105, BattleRules.speedPercent(p, 6000, 9000));
        assertEquals(100, BattleRules.speedPercent(p, 8000, 9000));
    }

    @Test
    void hitDamage() {
        BattleRules.Hit h = BattleRules.hit(p, 3, 1000, 13000, 1, false);
        assertEquals(12, h.damage());                         // 10 x 1.15 = 11.5 -> 12
        BattleRules.Hit palm = BattleRules.hit(p, 3, 10000, 13000, 5, false);
        assertEquals(15 + 15, palm.damage());                 // 10 x 1.5 + 15
        assertEquals(BattleRules.MOVE_PALM, palm.move());
        BattleRules.Hit stone = BattleRules.hit(p, 3, 10000, 13000, 1, true);
        assertEquals(3, stone.damage());                      // 10 x 30%
        BattleRules.Hit stoneCombo = BattleRules.hit(p, 3, 10000, 13000, 3, true);
        assertEquals(12, stoneCombo.damage());                // streak of 3 breaks the armour
    }

    @Test
    void perfectRunKnocksOutTwoHundredAtQuestionTen() {
        int hp = 200;
        int q = 0;
        while (hp > 0) {
            q++;
            hp -= BattleRules.hit(p, 3, 10000, 13000, q, false).damage();   // slow answers, middle difficulty
        }
        assertEquals(10, q);
    }

    @Test
    void firstHitterAndFlags() {
        assertEquals(1, BattleRules.firstHitter(2000, 3000));
        assertEquals(2, BattleRules.firstHitter(3000, 2000));
        assertEquals(1, BattleRules.firstHitter(2000, 2000));
        assertEquals(2, BattleRules.firstHitter(null, 2000));
        assertTrue(BattleRules.flagged(true, 500, 1000, false));
        assertFalse(BattleRules.flagged(false, 500, 1000, false));
        assertTrue(BattleRules.flagged(false, 5000, 1000, true));
    }

    @Test
    void winnerRules() {
        assertEquals(1, BattleRules.winner(false, 10, 200, 0, 200, 0, 0));
        assertEquals(2, BattleRules.winner(false, 0, 200, 10, 200, 0, 0));
        assertEquals(0, BattleRules.winner(false, 0, 200, 0, 200, 0, 0));
        assertEquals(1, BattleRules.winner(false, 120, 200, 100, 200, 0, 0));
        assertEquals(1, BattleRules.winner(false, 100, 200, 100, 200, 5000, 8000));
        assertEquals(0, BattleRules.winner(false, 100, 200, 100, 200, 5000, 5000));
        assertEquals(1, BattleRules.winner(false, 60, 100, 100, 200, 0, 0));     // share of health, not raw hp
        assertEquals(2, BattleRules.winner(true, 200, 200, 5, 100, 0, 0));       // a stage needs a KO
    }

    @Test
    void stars() {
        assertEquals(3, BattleRules.stageStars(true, 70, 100));
        assertEquals(2, BattleRules.stageStars(true, 40, 100));
        assertEquals(1, BattleRules.stageStars(true, 1, 100));
        assertEquals(0, BattleRules.stageStars(false, 100, 100));
        assertEquals(2, BattleRules.winStars(200, 200, BattleRules.MOVE_NORMAL));
        assertEquals(2, BattleRules.winStars(50, 200, BattleRules.MOVE_ULTIMATE));
        assertEquals(1, BattleRules.winStars(50, 200, BattleRules.MOVE_PALM));
    }

    @Test
    void botsQueueAndRooms() {
        assertEquals(55, BattleRules.botRate(0));
        assertEquals(88, BattleRules.botRate(7));
        Random r = new Random(1);
        for (int i = 0; i < 100; i++) {
            int ms = BattleRules.simulatedMs(10, r);
            assertTrue(ms >= 3000 && ms <= 8500);
            String code = BattleRules.roomCode(r);
            assertEquals(4, code.length());
            assertNotEquals('0', code.charAt(0));
        }
        assertTrue(BattleRules.friendOptionsOk(10, 0, 150));
        assertFalse(BattleRules.friendOptionsOk(7, 0, 150));
        assertFalse(BattleRules.friendOptionsOk(10, 6, 150));
        assertTrue(BattleRules.rankGapOk(0, 0));
        assertFalse(BattleRules.rankGapOk(1, 3000));
        assertTrue(BattleRules.rankGapOk(-1, 4000));
        assertTrue(BattleRules.rankGapOk(2, 8000));
        assertFalse(BattleRules.rankGapOk(3, 60000));
    }

    @Test
    void fightersUnlockByBestRank() {
        assertTrue(BattleRules.fighterOpen("leo", 0));
        assertFalse(BattleRules.fighterOpen("leo_cau_vong", 6));
        assertTrue(BattleRules.fighterOpen("leo_cau_vong", 7));
        assertFalse(BattleRules.fighterOpen("nope", 7));
    }
}
