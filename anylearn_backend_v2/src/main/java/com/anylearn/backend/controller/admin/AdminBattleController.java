package com.anylearn.backend.controller.admin;

import com.anylearn.backend.dto.response.ApiResponse;
import com.anylearn.backend.entity.User;
import com.anylearn.backend.service.battle.BattleRules;
import com.anylearn.backend.service.battle.BattleService;
import com.anylearn.backend.service.battle.BattleSettings;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

/** Back office of Võ đài Leo (plan 23): the numbers, the stage table and a few totals. */
@RestController
@RequestMapping("/admin/battle")
@RequiredArgsConstructor
public class AdminBattleController {

    private final JdbcTemplate jdbc;
    private final BattleSettings settings;

    private static boolean notAdmin(User user) {
        return user == null || !"admin".equals(user.getRole());
    }

    private long count(String sql) {
        Long v = jdbc.queryForObject(sql, Long.class);
        return v == null ? 0 : v;
    }

    @GetMapping("/settings")
    public ApiResponse<?> getSettings(@AuthenticationPrincipal User user) {
        if (notAdmin(user)) return ApiResponse.fail("Forbidden");
        return ApiResponse.ok(settings.asMap());
    }

    @PutMapping("/settings")
    public ApiResponse<?> saveSettings(@AuthenticationPrincipal User user, @RequestBody Map<String, Object> body) {
        if (notAdmin(user)) return ApiResponse.fail("Forbidden");
        String problem = settings.save(body);
        return problem == null ? getSettings(user) : ApiResponse.fail(problem);
    }

    @GetMapping("/overview")
    public ApiResponse<?> overview(@AuthenticationPrincipal User user) {
        if (notAdmin(user)) return ApiResponse.fail("Forbidden");
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("players", count("SELECT COUNT(*) FROM battle_profiles"));
        out.put("matchesToday", count("SELECT COUNT(*) FROM battle_matches WHERE created_at >= CURDATE()"));
        out.put("matches7d", count("SELECT COUNT(*) FROM battle_matches WHERE created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY)"));
        out.put("live7d", count("SELECT COUNT(*) FROM battle_matches WHERE mode = 'live' AND created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY)"));
        out.put("friend7d", count("SELECT COUNT(*) FROM battle_matches WHERE mode = 'friend' AND created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY)"));
        out.put("aborted7d", count("SELECT COUNT(*) FROM battle_matches WHERE status = 'aborted' AND created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY)"));
        out.put("flagged7d", count("SELECT COUNT(*) FROM battle_matches WHERE (flagged1 = 1 OR flagged2 = 1) AND created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY)"));
        out.put("ultimates", count("SELECT COALESCE(SUM(ultimates), 0) FROM battle_profiles"));
        out.put("coins7d", count("SELECT COALESCE(SUM(delta), 0) FROM fun_coin_ledger WHERE source = 'battle' AND created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY)"));
        out.put("modes", jdbc.queryForList("SELECT mode, COUNT(*) AS matches, SUM(winner = 1) AS p1Wins FROM battle_matches "
                + "WHERE status = 'ended' AND created_at >= DATE_SUB(CURDATE(), INTERVAL 6 DAY) GROUP BY mode"));
        out.put("stages", jdbc.queryForList("SELECT s.id, s.region, s.stage_no, s.monster_name, COUNT(p.user_id) AS cleared "
                + "FROM battle_stages s LEFT JOIN battle_stage_progress p ON p.stage_id = s.id AND p.stars > 0 GROUP BY s.id ORDER BY s.region, s.stage_no"));
        out.put("regions", BattleService.REGION_NAMES);
        return ApiResponse.ok(out);
    }

    @GetMapping("/stages")
    public ApiResponse<?> stages(@AuthenticationPrincipal User user) {
        if (notAdmin(user)) return ApiResponse.fail("Forbidden");
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("regions", BattleService.REGION_NAMES);
        out.put("skills", BattleService.SKILL_TEXT);
        out.put("stages", jdbc.queryForList("SELECT * FROM battle_stages ORDER BY region, stage_no"));
        return ApiResponse.ok(out);
    }

    /** Edits one stage; only these fields, each inside a sane range. */
    @PutMapping("/stages/{id}")
    public ApiResponse<?> saveStage(@AuthenticationPrincipal User user, @PathVariable long id, @RequestBody Map<String, Object> body) {
        if (notAdmin(user)) return ApiResponse.fail("Forbidden");
        Map<String, int[]> numeric = Map.of("hp", new int[]{20, 2000}, "questions", new int[]{3, 30}, "damage", new int[]{0, 200},
                "energy", new int[]{0, 30}, "active", new int[]{0, 1});
        for (Map.Entry<String, int[]> e : numeric.entrySet()) {
            Object v = body.get(e.getKey());
            if (v == null) continue;
            if (!(v instanceof Number n) || n.intValue() < e.getValue()[0] || n.intValue() > e.getValue()[1]) {
                return ApiResponse.fail("Giá trị " + e.getKey() + " phải từ " + e.getValue()[0] + " đến " + e.getValue()[1]);
            }
        }
        Object skill = body.get("skill");
        if (skill != null && !"".equals(skill) && !BattleRules.SKILLS.contains(String.valueOf(skill))) return ApiResponse.fail("Kỹ năng không hợp lệ");
        if (jdbc.queryForObject("SELECT COUNT(*) FROM battle_stages WHERE id = ?", Integer.class, id) == 0) return ApiResponse.fail("Không có màn này");
        for (Map.Entry<String, int[]> e : numeric.entrySet()) {
            if (body.get(e.getKey()) instanceof Number n) jdbc.update("UPDATE battle_stages SET " + e.getKey() + " = ? WHERE id = ?", n.intValue(), id);
        }
        if (body.containsKey("skill")) jdbc.update("UPDATE battle_stages SET skill = ? WHERE id = ?", skill == null || "".equals(skill) ? null : String.valueOf(skill), id);
        if (body.get("monster_name") instanceof String s && !s.isBlank()) jdbc.update("UPDATE battle_stages SET monster_name = ? WHERE id = ?", s.trim(), id);
        return stages(user);
    }
}
