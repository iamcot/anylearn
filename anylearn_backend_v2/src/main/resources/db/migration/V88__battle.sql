-- Võ đài Leo (plan 23): quiz battles. A right answer is a hit; streaks of 3, 5, 7 and 10 are bigger moves.
-- Modes: stage (against a monster of Hành trình Võ đài), ghost (ranked, against a recorded real match),
-- bot (ranked, "Leo máy" when no recording fits), live (ranked, two people matched at random), friend (room code, no stars).

CREATE TABLE battle_profiles (
    user_id        BIGINT      NOT NULL PRIMARY KEY,
    fighter        VARCHAR(30) NOT NULL DEFAULT 'leo',
    matches        INT         NOT NULL DEFAULT 0,
    wins           INT         NOT NULL DEFAULT 0,
    losses         INT         NOT NULL DEFAULT 0,
    best_combo     INT         NOT NULL DEFAULT 0,
    specials       INT         NOT NULL DEFAULT 0,
    ultimates      INT         NOT NULL DEFAULT 0,
    reward_day     DATE        NULL,
    rewards_today  INT         NOT NULL DEFAULT 0,
    updated_at     DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- the stages of Hành trình Võ đài: region = rank index (0 Đồng … 7 Huyền thoại), 6 stages each; edited in the back office
CREATE TABLE battle_stages (
    id            BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    region        TINYINT      NOT NULL,
    stage_no      TINYINT      NOT NULL,
    kind          VARCHAR(10)  NOT NULL,             -- normal / elite / boss
    monster_key   VARCHAR(40)  NOT NULL,
    monster_name  VARCHAR(80)  NOT NULL,
    skill         VARCHAR(10)  NULL,                 -- fog / wind / stone / heal
    hp            INT          NOT NULL,
    questions     INT          NOT NULL,
    damage        INT          NOT NULL,             -- the monster's hit on a wrong answer or a timeout
    energy        INT          NOT NULL,
    active        TINYINT      NOT NULL DEFAULT 1,
    UNIQUE KEY uq_battle_stage (region, stage_no)
);

CREATE TABLE battle_stage_progress (
    user_id        BIGINT   NOT NULL,
    stage_id       BIGINT   NOT NULL,
    best_stars     TINYINT  NOT NULL DEFAULT 0,
    clears         INT      NOT NULL DEFAULT 0,
    first_clear_at DATETIME NULL,
    PRIMARY KEY (user_id, stage_id)
);

-- one row per region chest opened (all stages of a region at 3 stars), paid once
CREATE TABLE battle_region_rewards (
    user_id    BIGINT   NOT NULL,
    region     TINYINT  NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (user_id, region)
);

CREATE TABLE battle_matches (
    id             BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    mode           VARCHAR(10)  NOT NULL,
    status         VARCHAR(10)  NOT NULL,            -- waiting (friend room) / live / ended / aborted
    rank_idx       TINYINT      NOT NULL DEFAULT 0,
    p1_id          BIGINT       NOT NULL,
    p2_id          BIGINT       NULL,                -- the second person (live, friend); NULL for a monster, ghost or bot
    p1_fighter     VARCHAR(30)  NOT NULL DEFAULT 'leo',
    p2_fighter     VARCHAR(30)  NULL,
    p2_name        VARCHAR(80)  NULL,                -- ghost owner's short name, "Leo máy", or the monster's name
    hp1            INT          NOT NULL,
    hp2            INT          NOT NULL,
    hp_max1        INT          NOT NULL,
    hp_max2        INT          NOT NULL,
    combo1         INT          NOT NULL DEFAULT 0,
    combo2         INT          NOT NULL DEFAULT 0,
    best_combo1    INT          NOT NULL DEFAULT 0,
    best_combo2    INT          NOT NULL DEFAULT 0,
    wrong_run1     INT          NOT NULL DEFAULT 0,  -- wrong answers in a row of player 1 (the heal skill)
    ready1         TINYINT      NOT NULL DEFAULT 0,
    ready2         TINYINT      NOT NULL DEFAULT 0,
    stage_id       BIGINT       NULL,
    ghost_match_id BIGINT       NULL,
    ghost_user_id  BIGINT       NULL,
    ghost_rate     INT          NULL,                -- percent right of the ghost or bot, for questions past the recording
    q_count        INT          NOT NULL,
    level_fixed    TINYINT      NULL,                -- friend room: every question of this level (NULL = by rank)
    items1         VARCHAR(60)  NOT NULL DEFAULT '',
    items2         VARCHAR(60)  NOT NULL DEFAULT '',
    lifelines1     VARCHAR(60)  NOT NULL DEFAULT '',
    room_code      CHAR(4)      NULL,
    winner         TINYINT      NULL,                -- 1, 2, or 0 for a draw
    ko             TINYINT      NOT NULL DEFAULT 0,
    flagged1       TINYINT      NOT NULL DEFAULT 0,
    flagged2       TINYINT      NOT NULL DEFAULT 0,
    result1        TEXT         NULL,                -- JSON: stars, coins, reward of player 1 once settled
    result2        TEXT         NULL,
    starts_at      DATETIME(3)  NULL,
    ended_at       DATETIME(3)  NULL,
    created_at     DATETIME(3)  NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    KEY ix_battle_p1 (p1_id, status),
    KEY ix_battle_p2 (p2_id, status),
    KEY ix_battle_ghost (mode, status, rank_idx, ended_at),
    KEY ix_battle_room (room_code, status)
);

-- one row per question of a match; the answers of a ghost, bot or monster side are written when the turn is made
-- and never leave the server before the turn is resolved
CREATE TABLE battle_turns (
    id            BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    match_id      BIGINT       NOT NULL,
    q_no          INT          NOT NULL,
    question_id   BIGINT       NOT NULL,
    difficulty    TINYINT      NOT NULL,
    option_order  VARCHAR(20)  NOT NULL,
    seconds       INT          NOT NULL,
    opens_at      DATETIME(3)  NOT NULL,
    expires_at    DATETIME(3)  NOT NULL,
    cut1          INT          NOT NULL DEFAULT 0,   -- milliseconds taken off player 1's time (Bão sao, Gió lốc)
    cut2          INT          NOT NULL DEFAULT 0,
    extra1        INT          NOT NULL DEFAULT 0,   -- milliseconds added by the "Thêm giờ" item (stages only)
    hidden1       VARCHAR(10)  NULL,                 -- 50:50 (stages only)
    fog           TINYINT      NULL,                 -- option blurred for the first seconds (boss skill)
    a1            TINYINT      NULL,
    ms1           INT          NULL,
    c1            TINYINT      NULL,
    a2            TINYINT      NULL,
    ms2           INT          NULL,
    c2            TINYINT      NULL,
    d1            INT          NOT NULL DEFAULT 0,   -- damage dealt by player 1
    d2            INT          NOT NULL DEFAULT 0,
    move1         VARCHAR(12)  NULL,
    move2         VARCHAR(12)  NULL,
    first_hit     TINYINT      NULL,                 -- 1 or 2: who hit first when both were right
    heal2         INT          NOT NULL DEFAULT 0,
    note          VARCHAR(160) NULL,
    flag1         TINYINT      NOT NULL DEFAULT 0,
    flag2         TINYINT      NOT NULL DEFAULT 0,
    resolved_at   DATETIME(3)  NULL,
    UNIQUE KEY uq_battle_turn (match_id, q_no),
    KEY ix_battle_turn_q (question_id)
);

CREATE TABLE battle_emotes (
    id         BIGINT      NOT NULL AUTO_INCREMENT PRIMARY KEY,
    match_id   BIGINT      NOT NULL,
    side       TINYINT     NOT NULL,
    emote      VARCHAR(20) NOT NULL,
    created_at DATETIME(3) NOT NULL DEFAULT CURRENT_TIMESTAMP(3),
    KEY ix_battle_emote (match_id, id)
);

-- people waiting for a live ranked match
CREATE TABLE battle_queue (
    user_id      BIGINT      NOT NULL PRIMARY KEY,
    rank_idx     TINYINT     NOT NULL,
    items        VARCHAR(60) NOT NULL DEFAULT '',
    joined_at    DATETIME(3) NOT NULL,
    seen_at      DATETIME(3) NOT NULL,
    match_id     BIGINT      NULL,
    KEY ix_battle_queue (match_id, rank_idx, seen_at)
);

INSERT INTO battle_stages (region, stage_no, kind, monster_key, monster_name, skill, hp, questions, damage, energy) VALUES
(0, 1, 'normal', 'bo_ngu_gat', 'Bọ Ngủ Gật', NULL, 90, 10, 15, 3),
(0, 2, 'normal', 'sau_luoi', 'Sâu Lười', NULL, 90, 10, 15, 3),
(0, 3, 'normal', 'bo_ngu_gat', 'Bọ Ngủ Gật', NULL, 100, 10, 15, 3),
(0, 4, 'normal', 'sau_luoi', 'Sâu Lười', NULL, 100, 10, 15, 3),
(0, 5, 'elite', 'oc_cham', 'Ốc Chậm Chạp', NULL, 130, 12, 18, 4),
(0, 6, 'boss', 'nam_ngai_ngu', 'Nấm Ngái Ngủ', 'heal', 160, 15, 22, 5),
(1, 1, 'normal', 'soc_hay_quen', 'Sóc Hay Quên', NULL, 102, 10, 17, 3),
(1, 2, 'normal', 'ech_lo_dang', 'Ếch Lơ Đãng', NULL, 102, 10, 17, 3),
(1, 3, 'normal', 'soc_hay_quen', 'Sóc Hay Quên', NULL, 112, 10, 17, 3),
(1, 4, 'normal', 'ech_lo_dang', 'Ếch Lơ Đãng', NULL, 112, 10, 17, 3),
(1, 5, 'elite', 'cu_quen_bai', 'Cú Quên Bài', 'fog', 150, 12, 20, 4),
(1, 6, 'boss', 'gau_mo_mang', 'Gấu Mơ Màng', 'wind', 185, 15, 24, 5),
(2, 1, 'normal', 'may_xam_lem', 'Mây Xám Lém', NULL, 114, 10, 19, 3),
(2, 2, 'normal', 'chim_se_bao', 'Chim Sẻ Bão', NULL, 114, 10, 19, 3),
(2, 3, 'normal', 'may_xam_lem', 'Mây Xám Lém', NULL, 124, 10, 19, 3),
(2, 4, 'normal', 'chim_se_bao', 'Chim Sẻ Bão', NULL, 124, 10, 19, 3),
(2, 5, 'elite', 'de_cung_dau', 'Dê Cứng Đầu', 'stone', 170, 12, 22, 4),
(2, 6, 'boss', 'rong_may_mu', 'Rồng Mây Mù', 'fog', 210, 15, 26, 5),
(3, 1, 'normal', 'muc_nhoe_chu', 'Mực Nhòe Chữ', NULL, 126, 10, 21, 3),
(3, 2, 'normal', 'cua_noi_ngang', 'Cua Nói Ngang', NULL, 126, 10, 21, 3),
(3, 3, 'normal', 'muc_nhoe_chu', 'Mực Nhòe Chữ', NULL, 136, 10, 21, 3),
(3, 4, 'normal', 'cua_noi_ngang', 'Cua Nói Ngang', NULL, 136, 10, 21, 3),
(3, 5, 'elite', 'ca_noc_phong', 'Cá Nóc Phồng', 'heal', 190, 12, 24, 4),
(3, 6, 'boss', 'bach_tuoc_roi', 'Bạch Tuộc Rối Rắm', 'fog', 235, 15, 28, 5),
(4, 1, 'normal', 'doi_pha_le', 'Dơi Pha Lê', NULL, 138, 10, 23, 3),
(4, 2, 'normal', 'than_lan_doi_mau', 'Thằn Lằn Đổi Màu', NULL, 138, 10, 23, 3),
(4, 3, 'normal', 'doi_pha_le', 'Dơi Pha Lê', NULL, 148, 10, 23, 3),
(4, 4, 'normal', 'than_lan_doi_mau', 'Thằn Lằn Đổi Màu', NULL, 148, 10, 23, 3),
(4, 5, 'elite', 'rua_da', 'Rùa Đá', 'stone', 210, 12, 26, 4),
(4, 6, 'boss', 'khong_lo_pha_le', 'Khổng Lồ Pha Lê', 'stone', 260, 15, 30, 5),
(5, 1, 'normal', 'sach_bay', 'Sách Bay Nghịch', NULL, 150, 10, 25, 3),
(5, 2, 'normal', 'but_chi_cau', 'Bút Chì Cáu Kỉnh', NULL, 150, 10, 25, 3),
(5, 3, 'normal', 'sach_bay', 'Sách Bay Nghịch', NULL, 160, 10, 25, 3),
(5, 4, 'normal', 'but_chi_cau', 'Bút Chì Cáu Kỉnh', NULL, 160, 10, 25, 3),
(5, 5, 'elite', 'dong_ho_voi', 'Đồng Hồ Vội Vàng', 'wind', 230, 12, 28, 4),
(5, 6, 'boss', 'phu_thuy_muc', 'Phù Thủy Mực Tím', 'fog', 285, 15, 32, 5),
(6, 1, 'normal', 'ky_nhong_lua', 'Kỳ Nhông Lửa', NULL, 162, 10, 27, 3),
(6, 2, 'normal', 'da_nung_hon', 'Đá Nung Hờn', NULL, 162, 10, 27, 3),
(6, 3, 'normal', 'ky_nhong_lua', 'Kỳ Nhông Lửa', NULL, 172, 10, 27, 3),
(6, 4, 'normal', 'da_nung_hon', 'Đá Nung Hờn', NULL, 172, 10, 27, 3),
(6, 5, 'elite', 'phuong_lua', 'Phượng Lửa Kiêu', 'wind', 250, 12, 30, 4),
(6, 6, 'boss', 'rong_lua', 'Rồng Lửa Hỏi Khó', 'heal', 310, 15, 34, 5),
(7, 1, 'normal', 'bong_sao_lac', 'Bóng Sao Lạc', NULL, 174, 10, 29, 3),
(7, 2, 'normal', 'robot_do_so', 'Rô-bốt Đố Số', NULL, 174, 10, 29, 3),
(7, 3, 'normal', 'bong_sao_lac', 'Bóng Sao Lạc', NULL, 184, 10, 29, 3),
(7, 4, 'normal', 'robot_do_so', 'Rô-bốt Đố Số', NULL, 184, 10, 29, 3),
(7, 5, 'elite', 'hiep_si_gio', 'Hiệp Sĩ Gió', 'wind', 270, 12, 32, 4),
(7, 6, 'boss', 'vua_quen_lang', 'Vua Quên Lãng', 'stone', 335, 15, 36, 5);
