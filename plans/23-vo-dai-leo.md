# Plan 23: Võ đài Leo (đấu trắc nghiệm đối kháng)

Ý tưởng và mockup: https://claude.ai/artifact/4kiiKqD92psxzEKDqbCEmy (thread "Thiết kế màn đấu trắc nghiệm đối kháng", 09/12/2026).
Quyết định 09/12/2026 (CoT): làm hết theo đề xuất, gồm cả đấu trực tiếp; nhân vật đa dạng, dễ thương, sáng sủa, có sprite và hiệu ứng chiêu; âm thanh bằng ElevenLabs; script tạo ảnh tự động như bên hoc-vui.

## Cơ chế (số mặc định, sửa ở admin "Võ đài Leo" > Cài đặt)

- Trả lời đúng = ra đòn. Câu khó có nhiều giờ hơn và đánh mạnh hơn: thời gian 8/10/13/16/20 giây, sát thương gốc 8/9/10/12/14 theo mức Rất dễ → Rất khó; câu dài thêm 1 giây mỗi 40 ký tự quá 120 (tối đa +5 giây).
- Trả lời nhanh: 1/3 thời gian đầu x1,15, 1/3 giữa x1,05.
- Chuỗi đúng: 3-4 Đòn kép (x1,2), 5 Chưởng Leo (x1,5 +15), 7 Bão sao (x1,8 +15, đối thủ mất 2 giây ở câu sau), mỗi câu thứ 10 Tuyệt kỹ (x2,2 +30). Trả lời sai thì chuỗi về 0. Đúng liền 10 câu mức Vừa hạ đúng 200 máu ở câu 10.
- Hai bên cùng đúng: ai nhanh hơn đánh trước; bị hạ gục trước thì không đánh trả.
- Hết câu mà không ai bị hạ: bên còn nhiều phần trăm máu hơn thắng, bằng nhau thì bên có tổng thời gian trả lời đúng ít hơn.

## Chế độ

| Chế độ | Đối thủ | Tốn | Tính |
|---|---|---|---|
| Hành trình (8 vùng x 6 màn) | quái; quái chỉ đánh khi người chơi sai; màn 5 tinh anh, màn 6 trùm có kỹ năng (sương mù che 1 đáp án, gió lốc bớt giờ, giáp đá giảm đòn khi chuỗi < 3, hồi máu khi người chơi sai 2 câu liền) | 3-5 năng lượng | 1-3 sao màn, Leo Xu lần đầu qua màn, trùm cho sticker + banner, đủ 3 sao cả vùng mở rương |
| Đấu hạng | bóng (một trận thật đã ghi của người cùng hạng, cùng câu, cùng đáp án, cùng tốc độ) hoặc Leo máy (55% + 5% mỗi hạng, tối đa 88%) | 5 năng lượng, dùng được Sao may mắn x2/x3 và Khiên | thắng +1 sao Leo rank (+2 nếu thắng tuyệt đối hoặc kết bằng Tuyệt kỹ), thua như trả lời sai ở Leo rank; 5 Leo Xu mỗi trận thắng, tối đa 10 lần/ngày |
| Đấu trực tiếp | người thật đang chờ, ưu tiên cùng hạng, ±1 sau 4 giây, ±2 sau 8 giây | như đấu hạng | như đấu hạng |
| Thách đấu bạn | bạn có mã phòng 4 số | không tốn | không tính sao; chủ phòng chọn 5/10/15 câu, độ khó, 100/150/200 máu |

- Vùng mở theo hạng cao nhất từng đạt ở Leo rank; màn sau mở khi qua màn trước.
- Không chat; 5 câu biểu cảm có sẵn (tối đa 5 lần mỗi trận).
- Chống gian lận: đúng dưới 1 giây hoặc rời trang trong lúc trả lời thì trận bị gắn cờ, không tính sao, không làm bóng cho người khác, không nhận Leo Xu thắng.
- 7 nhân vật (Leo Lá, Lửa, Băng, Hoa, Sấm, Sao Đêm, Cầu Vồng) mở theo hạng cao nhất; chỉ khác hình.
- Nhiệm vụ tuần mới: "Thắng ở Võ đài Leo" (3 trận, 30 Leo Xu), "Tung chiêu mạnh" (5 lần, 20 Leo Xu).

## Kỹ thuật

Xem mục "Võ đài Leo (plan 23)" trong `CLAUDE.md`. Prompt ảnh và âm thanh: `plans/23-vo-dai-leo-asset-prompts.md` (sinh bằng `python3 scripts/battle_assets.py prompts`).

## Chưa làm

- Ảnh và âm thanh thật (script và prompt đã có, chờ tạo).
- Bảng xếp hạng riêng của Võ đài (đang dùng chung bảng Leo rank qua sao).
- Đấu trực tiếp bằng websocket (đang hỏi máy chủ mỗi giây; đủ cho vài trăm trận cùng lúc).
- Rủi ro giấy phép G1 (NĐ 147/2024): đấu trực tiếp và thách đấu bạn là tương tác giữa người chơi. CoT chọn làm luôn (09/12/2026); mỗi chế độ có công tắc riêng để tắt nhanh nếu cần.
