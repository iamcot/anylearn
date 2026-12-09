package com.anylearn.backend.service.battle;

import com.anylearn.backend.repository.ConfigurationRepository;
import com.anylearn.backend.service.settings.NumberSettings;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Numbers of Võ đài Leo, rows `battle/{key}` of the configurations table. One field list drives reading, saving and the
 * back office form (`NumberSettingsForm`). Stage numbers (monster health, questions, damage, energy) live in `battle_stages`.
 */
@Component
public class BattleSettings {

    private final NumberSettings s;

    public BattleSettings(ConfigurationRepository repo) {
        String g0 = "Bật tắt";
        String g1 = "Thời gian mỗi câu (giây)";
        String g2 = "Sát thương";
        String g3 = "Combo";
        String g4 = "Đấu hạng";
        String g5 = "Hành trình Võ đài";
        String g6 = "Thách đấu và ghép trực tiếp";
        String g7 = "Thưởng (Leo Xu)";
        String g8 = "Nhịp trận và chống gian lận";
        s = new NumberSettings("battle", repo)
                .field("enabled", "Bật Võ đài Leo (1 = bật)", g0, 1, 0, 1)
                .field("ranked_enabled", "Bật đấu hạng", g0, 1, 0, 1)
                .field("stage_enabled", "Bật Hành trình Võ đài", g0, 1, 0, 1)
                .field("live_enabled", "Bật ghép trực tiếp ngẫu nhiên", g0, 1, 0, 1)
                .field("friend_enabled", "Bật thách đấu bạn", g0, 1, 0, 1)
                .field("sec_1", "Rất dễ", g1, 8, 4, 60)
                .field("sec_2", "Dễ", g1, 10, 4, 60)
                .field("sec_3", "Vừa", g1, 13, 4, 60)
                .field("sec_4", "Khó", g1, 16, 4, 90)
                .field("sec_5", "Rất khó", g1, 20, 4, 90)
                .field("read_chars", "Cộng 1 giây cho mỗi bao nhiêu ký tự đề quá 120", g1, 40, 10, 500)
                .field("read_max_seconds", "Cộng tối đa (giây)", g1, 5, 0, 30)
                .field("base_1", "Đòn gốc câu Rất dễ", g2, 8, 1, 100)
                .field("base_2", "Đòn gốc câu Dễ", g2, 9, 1, 100)
                .field("base_3", "Đòn gốc câu Vừa", g2, 10, 1, 100)
                .field("base_4", "Đòn gốc câu Khó", g2, 12, 1, 100)
                .field("base_5", "Đòn gốc câu Rất khó", g2, 14, 1, 100)
                .field("fast_percent", "Đòn nhanh: đúng trong 1/3 thời gian đầu (%)", g2, 115, 100, 300)
                .field("mid_percent", "Đúng trong 1/3 giữa (%)", g2, 105, 100, 300)
                .field("combo_1", "Hệ số combo 1-2 (%)", g3, 100, 50, 500)
                .field("combo_2", "Hệ số combo 3-4, Đòn kép (%)", g3, 120, 50, 500)
                .field("combo_3", "Hệ số combo 5-6, Chưởng Leo (%)", g3, 150, 50, 500)
                .field("combo_4", "Hệ số combo 7-9, Bão sao (%)", g3, 180, 50, 500)
                .field("combo_5", "Hệ số combo 10 trở lên, Tuyệt kỹ (%)", g3, 220, 50, 800)
                .field("palm_bonus", "Chưởng Leo cộng thêm", g3, 15, 0, 200)
                .field("stars_bonus", "Bão sao cộng thêm", g3, 15, 0, 200)
                .field("ultimate_bonus", "Tuyệt kỹ cộng thêm", g3, 30, 0, 300)
                .field("stun_ms", "Bão sao bớt thời gian câu sau của đối thủ (ms)", g3, 2000, 0, 10000)
                .field("ranked_energy", "Năng lượng mỗi trận đấu hạng", g4, 5, 0, 100)
                .field("ranked_hp", "Máu mỗi bên", g4, 200, 50, 1000)
                .field("ranked_questions", "Số câu tối đa một trận", g4, 15, 5, 40)
                .field("ghost_days", "Bóng đấu lấy từ trận trong (ngày)", g4, 14, 1, 365)
                .field("ghost_min_turns", "Bóng đấu cần ít nhất (câu đã trả lời)", g4, 5, 1, 40)
                .field("stage_hp", "Máu của bé ở màn chơi", g5, 100, 20, 1000)
                .field("lifelines", "Vật phẩm trong câu dùng tối đa mỗi màn (50:50, thêm giờ)", g5, 2, 0, 10)
                .field("extra_seconds", "Vật phẩm Thêm giờ cộng (giây)", g5, 10, 1, 60)
                .field("fog_ms", "Mây mù che 1 đáp án trong (ms)", g5, 3000, 500, 15000)
                .field("wind_ms", "Gió lốc bớt thời gian câu sau khi sai (ms)", g5, 3000, 0, 15000)
                .field("stone_percent", "Giáp đá: combo dưới 3 chỉ gây (% sát thương)", g5, 30, 0, 100)
                .field("heal_hp", "Hồi sức: trùm hồi máu khi bé sai 2 câu liền", g5, 20, 0, 500)
                .field("queue_wait_seconds", "Chờ ghép người thật trước khi gợi ý đấu bóng (giây)", g6, 8, 3, 120)
                .field("room_minutes", "Phòng thách đấu tự đóng sau (phút)", g6, 30, 5, 600)
                .field("emotes_per_match", "Biểu cảm tối đa mỗi người mỗi trận", g6, 5, 0, 50)
                .field("win_coins", "Thắng đấu hạng", g7, 5, 0, 10000)
                .field("win_rewards_daily", "Số trận thắng có thưởng mỗi ngày", g7, 10, 0, 1000)
                .field("stage_coins", "Qua màn thường lần đầu", g7, 10, 0, 10000)
                .field("elite_coins", "Qua màn tinh anh lần đầu", g7, 15, 0, 10000)
                .field("boss_coins", "Hạ trùm lần đầu", g7, 30, 0, 10000)
                .field("boss_sticker", "Hạ trùm lần đầu tặng sticker (1 = có)", g7, 1, 0, 1)
                .field("region_coins", "Rương vùng (đủ 3 sao cả 6 màn)", g7, 50, 0, 100000)
                .field("region_items", "Rương vùng: số vật phẩm Leo rank", g7, 2, 0, 20)
                .field("countdown_ms", "Đếm ngược trước câu đầu (ms)", g8, 3000, 0, 10000)
                .field("reveal_ms", "Xem kết quả mỗi câu trước câu sau (ms)", g8, 2600, 500, 15000)
                .field("grace_ms", "Nhận trả lời trễ do mạng (ms)", g8, 1500, 0, 10000)
                .field("flag_fast_ms", "Gắn cờ nếu đúng nhanh hơn (ms, 0 = tắt)", g8, 1000, 0, 10000)
                .field("flag_away", "Gắn cờ nếu rời trang giữa câu (1 = có)", g8, 1, 0, 1)
                .field("no_repeat_days", "Không gặp lại câu đã ra trong Võ đài (ngày)", g8, 30, 0, 365);
    }

    public int n(String key) { return s.getInt(key); }

    public boolean on(String key) { return s.on(key); }

    public boolean enabled() { return on("enabled"); }

    public BattleRules.Params params() {
        return new BattleRules.Params(
                new int[]{0, n("sec_1"), n("sec_2"), n("sec_3"), n("sec_4"), n("sec_5")},
                new int[]{0, n("base_1"), n("base_2"), n("base_3"), n("base_4"), n("base_5")},
                n("fast_percent"), n("mid_percent"),
                new int[]{n("combo_1"), n("combo_2"), n("combo_3"), n("combo_4"), n("combo_5")},
                n("palm_bonus"), n("stars_bonus"), n("ultimate_bonus"), n("stun_ms"), n("wind_ms"), n("stone_percent"), n("heal_hp"),
                n("read_chars"), n("read_max_seconds"));
    }

    public Map<String, Object> asMap() { return s.asMap(); }

    public String save(Map<String, Object> body) { return s.save(body); }
}
