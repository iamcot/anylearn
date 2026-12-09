package com.anylearn.backend.service.battle;

import com.anylearn.backend.service.quiz.QuizRules;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Võ đài Leo against the real schema (needs MySQL or MariaDB like the other flow tests); every test rolls back.
 * A movable clock plays a whole match in a loop: open the question, answer 2 s in, jump past the reveal.
 */
@SpringBootTest
@Transactional
class BattleFlowTest {

    static class MovableClock extends Clock {
        volatile Instant now = Instant.parse("2026-12-09T03:00:00Z");
        @Override public ZoneId getZone() { return ZoneOffset.UTC; }
        @Override public Clock withZone(ZoneId zone) { return this; }
        @Override public Instant instant() { return now; }
    }

    @TestConfiguration
    static class Config {
        @Bean @Primary MovableClock battleTestClock() { return new MovableClock(); }
    }

    @Autowired MovableClock clock;
    @Autowired BattleService battle;
    @Autowired BattleSettings settings;
    @Autowired JdbcTemplate jdbc;

    private long user(String name) {
        String phone = "09" + (long) (Math.random() * 100000000L);
        jdbc.update("INSERT INTO users (name, phone, refcode, password, role, created_at) VALUES (?, ?, ?, 'x', 'member', NOW())", name, phone, phone);
        return jdbc.queryForObject("SELECT id FROM users WHERE phone = ?", Long.class, phone);
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> map(Object o) {
        return (Map<String, Object>) o;
    }

    private static long num(Object o) {
        return ((Number) o).longValue();
    }

    @BeforeEach
    void setUp() {
        jdbc.update("UPDATE quiz_questions SET status = 'hidden'");
        for (int level = 1; level <= 5; level++) {
            for (int i = 0; i < 8; i++) {
                String body = "Câu thử Võ đài " + level + "-" + i + "-" + System.nanoTime();
                // the original option B (index 1) is always right; the screen shuffles it, so tests look for the text "B"
                jdbc.update("INSERT INTO quiz_questions (topic, difficulty, body, opt_a, opt_b, opt_c, opt_d, correct, explanation, hash, status) VALUES ('science', ?, ?, 'A', 'B', 'C', 'D', 1, 'Vì B', ?, 'active')",
                        level, body, QuizRules.hash(body));
            }
        }
        Map<String, Object> numbers = new java.util.HashMap<>(settings.asMap());
        numbers.put("flag_fast_ms", 1000);
        numbers.put("no_repeat_days", 0);
        assertNull(settings.save(numbers));
    }

    /** Index of the option to press: the right one, or the next one round. */
    @SuppressWarnings("unchecked")
    private static int pick(Map<String, Object> turn, boolean right) {
        int r = ((List<String>) turn.get("options")).indexOf("B");
        return right ? r : (r + 1) % 4;
    }

    /** Moves the clock forward to whatever comes next; returns the open turn or null when the match ended. */
    private Map<String, Object> nextTurn(long user, long matchId) {
        for (int guard = 0; guard < 20; guard++) {
            Map<String, Object> st = battle.state(user, matchId, null);
            if (!"live".equals(st.get("status"))) return null;
            Map<String, Object> turn = map(st.get("turn"));
            if (turn != null && turn.containsKey("options")) {
                if (turn.get("answered") == Boolean.TRUE) {
                    clock.now = Instant.ofEpochMilli(num(turn.get("expiresAt")) + 2000);
                    continue;
                }
                clock.now = Instant.ofEpochMilli(num(turn.get("opensAt")) + 2000);
                return turn;
            }
            long at = turn != null ? num(turn.get("opensAt")) : st.get("nextOpensAt") != null ? num(st.get("nextOpensAt")) : num(st.get("startsAt"));
            clock.now = Instant.ofEpochMilli(Math.max(at, clock.millis()) + 1);
        }
        fail("the match did not move");
        return null;
    }

    private Map<String, Object> playSolo(long user, long matchId, boolean right) {
        for (int q = 0; q < 40; q++) {
            Map<String, Object> turn = nextTurn(user, matchId);
            if (turn == null) break;
            battle.answer(user, matchId, (int) num(turn.get("qNo")), pick(turn, right), false);
        }
        return battle.state(user, matchId, null);
    }

    private long firstStage() {
        return jdbc.queryForObject("SELECT id FROM battle_stages WHERE region = 0 AND stage_no = 1", Long.class);
    }

    @Test
    void lobbyListsModesAndRegions() {
        long u = user("Bé Thử Sảnh");
        Map<String, Object> lobby = battle.lobby(u);
        assertEquals(true, lobby.get("enabled"));
        assertEquals(8, ((List<?>) lobby.get("regions")).size());
        assertNotNull(lobby.get("fighters"));
        assertEquals(6, ((List<?>) map(battle.region(u, 0)).get("stages")).size());
        assertEquals(false, map(((List<?>) battle.region(u, 3).get("stages")).get(0)).get("open"));
        assertThrows(IllegalStateException.class, () -> battle.region(u, 9));
    }

    @Test
    void stageWinPaysOnceAndOpensTheNextStage() {
        long u = user("Bé Thử Màn");
        long stage = firstStage();
        long second = jdbc.queryForObject("SELECT id FROM battle_stages WHERE region = 0 AND stage_no = 2", Long.class);
        assertThrows(IllegalStateException.class, () -> battle.startStage(u, second));
        long id = num(battle.startStage(u, stage).get("id"));
        Map<String, Object> end = playSolo(u, id, true);
        assertEquals("ended", end.get("status"));
        Map<String, Object> result = map(end.get("result"));
        assertEquals("win", result.get("outcome"));
        assertEquals(3, num(result.get("stageStars")));
        assertEquals(true, result.get("firstClear"));
        assertEquals(10L, num(result.get("coins")));
        // a second clear pays nothing
        long again = num(battle.startStage(u, stage).get("id"));
        Map<String, Object> second2 = map(playSolo(u, again, true).get("result"));
        assertEquals(false, second2.get("firstClear"));
        assertFalse(second2.containsKey("coins") && num(second2.get("coins")) > 0);
        assertDoesNotThrow(() -> battle.startStage(u, second));
    }

    @Test
    void stageIsLostWhenEveryAnswerIsWrong() {
        long u = user("Bé Thử Thua");
        long id = num(battle.startStage(u, firstStage()).get("id"));
        Map<String, Object> end = playSolo(u, id, false);
        Map<String, Object> result = map(end.get("result"));
        assertEquals("lose", result.get("outcome"));
        assertEquals(0L, num(result.get("stageStars")));
        assertEquals(0L, num(map(end.get("me")).get("hp")));
    }

    @Test
    void rankedWinAgainstTheBotMovesStarsThenBecomesAGhost() {
        long a = user("Người Chơi An");
        Map<String, Object> start = battle.startRanked(a, null, false);
        assertEquals("bot", start.get("mode"));
        long id = num(start.get("id"));
        Map<String, Object> end = playSolo(a, id, true);
        Map<String, Object> result = map(end.get("result"));
        assertEquals("win", result.get("outcome"));
        assertTrue(num(map(result.get("rank")).get("starsGained")) >= 1);
        assertEquals(5L, num(result.get("coins")));
        assertEquals(1, jdbc.queryForObject("SELECT wins FROM battle_profiles WHERE user_id = ?", Integer.class, a));

        long b = user("Người Chơi Bình");
        Map<String, Object> ghost = battle.startRanked(b, null, false);
        assertEquals("ghost", ghost.get("mode"));
        assertEquals("ghost", map(ghost.get("opp")).get("kind"));
        // the ghost plays the same questions as the recording
        Map<String, Object> turn = nextTurn(b, num(ghost.get("id")));
        assertNotNull(turn);
        Long recorded = jdbc.queryForObject("SELECT question_id FROM battle_turns WHERE match_id = ? AND q_no = 1", Long.class, id);
        Long replay = jdbc.queryForObject("SELECT question_id FROM battle_turns WHERE match_id = ? AND q_no = 1", Long.class, num(ghost.get("id")));
        assertEquals(recorded, replay);
    }

    @Test
    void tooFastAnswersFlagTheMatchAndMoveNoStars() {
        long a = user("Người Chơi Nhanh");
        long id = num(battle.startRanked(a, null, false).get("id"));
        for (int q = 0; q < 20; q++) {
            Map<String, Object> turn = nextTurn(a, id);
            if (turn == null) break;
            clock.now = Instant.ofEpochMilli(num(turn.get("opensAt")) + 300);
            battle.answer(a, id, (int) num(turn.get("qNo")), pick(turn, true), false);
        }
        Map<String, Object> result = map(battle.state(a, id, null).get("result"));
        assertEquals(true, result.get("flagged"));
        assertEquals(0L, num(map(result.get("rank")).get("starsGained")));
    }

    @Test
    void liveQueuePairsTwoPlayersAndTheRightOneWins() {
        long a = user("Người Chơi Một");
        long b = user("Người Chơi Hai");
        assertEquals(true, battle.queueJoin(a, null, false).get("waiting"));
        Map<String, Object> paired = battle.queueJoin(b, null, false);
        long id = num(paired.get("matchId"));
        assertEquals(id, num(battle.queuePoll(a).get("matchId")));
        for (int q = 0; q < 40; q++) {
            Map<String, Object> turn = nextTurn(a, id);
            if (turn == null) break;
            int qNo = (int) num(turn.get("qNo"));
            battle.answer(a, id, qNo, pick(turn, true), false);
            Map<String, Object> turnB = map(battle.state(b, id, null).get("turn"));
            if (turnB != null && turnB.containsKey("options")) battle.answer(b, id, qNo, pick(turnB, false), false);
        }
        assertEquals("win", map(battle.state(a, id, null).get("result")).get("outcome"));
        assertEquals("lose", map(battle.state(b, id, null).get("result")).get("outcome"));
        assertThrows(IllegalArgumentException.class, () -> battle.emote(a, id, "nope"));
    }

    @Test
    void friendRoomStartsWhenBothAreReadyAndLeavingGivesUp() {
        long a = user("Chủ Phòng");
        long b = user("Bạn Của Chủ");
        Map<String, Object> room = battle.createRoom(a, 5, 2, 100);
        long id = num(room.get("id"));
        String code = (String) map(room.get("room")).get("code");
        assertThrows(IllegalStateException.class, () -> battle.joinRoom(b, "0000"));
        battle.joinRoom(b, code);
        battle.ready(a, id, true);
        assertEquals("waiting", battle.state(a, id, null).get("status"));
        assertEquals("live", battle.ready(b, id, true).get("status"));
        Map<String, Object> turn = nextTurn(a, id);
        assertEquals(2L, num(turn.get("difficulty")));
        battle.emote(b, id, "co_len");
        assertEquals(1, ((List<?>) battle.state(a, id, null).get("emotes")).size());
        battle.leave(b, id);
        assertEquals("win", map(battle.state(a, id, null).get("result")).get("outcome"));
    }
}
