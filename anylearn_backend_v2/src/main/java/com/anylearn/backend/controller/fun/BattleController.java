package com.anylearn.backend.controller.fun;

import com.anylearn.backend.dto.response.ApiResponse;
import com.anylearn.backend.entity.User;
import com.anylearn.backend.service.battle.BattleService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.function.Supplier;

/** Võ đài Leo for players (plan 23). Login needed; the path follows the "battle" access mode of Vui học. */
@RestController
@RequestMapping("/api/battle")
@RequiredArgsConstructor
public class BattleController {

    private final BattleService battle;

    private ApiResponse<?> run(User user, Supplier<Object> body) {
        if (user == null) return ApiResponse.fail("Unauthorized");
        try {
            return ApiResponse.ok(body.get());
        } catch (IllegalStateException | IllegalArgumentException e) {
            return ApiResponse.fail(e.getMessage());
        }
    }

    private static int num(Map<String, Object> body, String key, int def) {
        return body != null && body.get(key) instanceof Number n ? n.intValue() : def;
    }

    private static String str(Map<String, Object> body, String key) {
        return body != null && body.get(key) instanceof String s ? s : null;
    }

    private static boolean flag(Map<String, Object> body, String key) {
        return body != null && Boolean.TRUE.equals(body.get(key));
    }

    @GetMapping("/lobby")
    public ApiResponse<?> lobby(@AuthenticationPrincipal User user) {
        return run(user, () -> battle.lobby(user.getId()));
    }

    @GetMapping("/region/{region}")
    public ApiResponse<?> region(@AuthenticationPrincipal User user, @PathVariable int region) {
        return run(user, () -> battle.region(user.getId(), region));
    }

    @PutMapping("/fighter")
    public ApiResponse<?> fighter(@AuthenticationPrincipal User user, @RequestBody Map<String, Object> body) {
        return run(user, () -> battle.setFighter(user.getId(), str(body, "fighter")));
    }

    @PostMapping("/stage/{id}/start")
    public ApiResponse<?> startStage(@AuthenticationPrincipal User user, @PathVariable long id) {
        return run(user, () -> battle.startStage(user.getId(), id));
    }

    /** Ranked match against a recorded real player ("bóng") or the Leo bot when none fits. */
    @PostMapping("/ranked")
    public ApiResponse<?> ranked(@AuthenticationPrincipal User user, @RequestBody(required = false) Map<String, Object> body) {
        return run(user, () -> battle.startRanked(user.getId(), str(body, "mult"), flag(body, "shield")));
    }

    @PostMapping("/queue")
    public ApiResponse<?> queueJoin(@AuthenticationPrincipal User user, @RequestBody(required = false) Map<String, Object> body) {
        return run(user, () -> battle.queueJoin(user.getId(), str(body, "mult"), flag(body, "shield")));
    }

    /** Called every 2 s while waiting: pairs two live players, or answers {waiting, waitedSeconds}. */
    @GetMapping("/queue")
    public ApiResponse<?> queuePoll(@AuthenticationPrincipal User user) {
        return run(user, () -> battle.queuePoll(user.getId()));
    }

    @DeleteMapping("/queue")
    public ApiResponse<?> queueLeave(@AuthenticationPrincipal User user) {
        return run(user, () -> battle.queueLeave(user.getId()));
    }

    @PostMapping("/room")
    public ApiResponse<?> createRoom(@AuthenticationPrincipal User user, @RequestBody(required = false) Map<String, Object> body) {
        return run(user, () -> battle.createRoom(user.getId(), num(body, "questions", 10), num(body, "level", 0), num(body, "hp", 150)));
    }

    @PostMapping("/room/join")
    public ApiResponse<?> joinRoom(@AuthenticationPrincipal User user, @RequestBody Map<String, Object> body) {
        return run(user, () -> battle.joinRoom(user.getId(), str(body, "code")));
    }

    @PostMapping("/match/{id}/ready")
    public ApiResponse<?> ready(@AuthenticationPrincipal User user, @PathVariable long id, @RequestBody(required = false) Map<String, Object> body) {
        return run(user, () -> battle.ready(user.getId(), id, body == null || !Boolean.FALSE.equals(body.get("ready"))));
    }

    @PostMapping("/match/{id}/leave")
    public ApiResponse<?> leave(@AuthenticationPrincipal User user, @PathVariable long id) {
        return run(user, () -> battle.leave(user.getId(), id));
    }

    /** The match screen polls this (about every 1 s while a question is open). {@code since} = last emote id seen. */
    @GetMapping("/match/{id}")
    public ApiResponse<?> state(@AuthenticationPrincipal User user, @PathVariable long id, @RequestParam(required = false) Long since) {
        return run(user, () -> battle.state(user.getId(), id, since));
    }

    @PostMapping("/match/{id}/answer")
    public ApiResponse<?> answer(@AuthenticationPrincipal User user, @PathVariable long id, @RequestBody Map<String, Object> body) {
        Integer option = body.get("option") instanceof Number n ? n.intValue() : null;
        return run(user, () -> battle.answer(user.getId(), id, num(body, "qNo", 0), option, flag(body, "away")));
    }

    @PostMapping("/match/{id}/lifeline")
    public ApiResponse<?> lifeline(@AuthenticationPrincipal User user, @PathVariable long id, @RequestBody Map<String, Object> body) {
        return run(user, () -> battle.lifeline(user.getId(), id, str(body, "item")));
    }

    @PostMapping("/match/{id}/emote")
    public ApiResponse<?> emote(@AuthenticationPrincipal User user, @PathVariable long id, @RequestBody Map<String, Object> body) {
        return run(user, () -> battle.emote(user.getId(), id, str(body, "key")));
    }

    @GetMapping("/history")
    public ApiResponse<?> history(@AuthenticationPrincipal User user) {
        return run(user, () -> battle.history(user.getId()));
    }

    @GetMapping("/match/{id}/review")
    public ApiResponse<?> review(@AuthenticationPrincipal User user, @PathVariable long id) {
        return run(user, () -> battle.review(user.getId(), id));
    }
}
