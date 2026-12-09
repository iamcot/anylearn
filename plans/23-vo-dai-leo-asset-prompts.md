# Võ đài Leo: prompt ảnh và âm thanh

Sinh tự động: `python3 scripts/battle_assets.py prompts` (đừng sửa tay, sửa trong script rồi chạy lại).

## Cách dùng

- **Tự động, một lệnh**: ghi OPENAI_API_KEY, ELEVENLABS_API_KEY, ELEVENLABS_VOICE_ID vào `assets/battle/.env` (git bỏ qua) rồi chạy `./scripts/battle_assets.sh` (tier 1; `--tier 2` = tất cả, `--audio` / `--images` = một nửa, `--dry-run` = xem chi phí). Script tạo ảnh + âm thanh ElevenLabs, cắt sprite, build, in tình trạng; chạy lại chỉ làm phần còn thiếu.
- **ChatGPT bằng tay**: `python3 scripts/battle_assets.py helper --only fighters` chép từng prompt vào clipboard, bạn dán vào ChatGPT (đính kèm ảnh tham chiếu ghi bên dưới), tải ảnh về, script tự đổi tên và cất vào `assets/battle/src/`. Hoặc tự lưu file đúng tên ở cột "Lưu thành".
- **ElevenLabs bằng tay**: Sound Effects / Music / Text to Speech, dán prompt, tải mp3, lưu đúng tên.
- Xong chạy `python3 scripts/battle_assets.py build`: cắt sheet, xóa nền, nén webp/mp3 vào `anylearn_v2/public/battle/` và cập nhật danh sách cho game. Thiếu file nào game dùng hình vẽ tạm, không lỗi.
- Tier 1 = đủ để game đẹp (nhân vật đứng + sheet đứng/đánh, quái đứng, hiệu ứng chiêu, nền, âm chính). Tier 2 = làm mượt thêm.
- Ảnh sprite: ChatGPT vẽ lưới 3 x 2 (6 khung). Nếu khung lệch cỡ, script vẫn cắt cùng một khung để nhân vật không nhảy; khung nào hỏng thì vẽ lại cả tấm.

## Nhân vật (Leo 7 hệ)

### `fighters/leo_idle` · tier 1
Lưu thành `assets/battle/src/fighters/leo_idle.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lá": classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy. Pose: standing ready in a friendly fighting stance, facing right, small confident smile. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_idle_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_idle_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lá": classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy. Pose: idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_attack_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_attack_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lá": classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy. Pose: flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, a big jagged starburst of leaf-green energy twice the size of the head. Frame 5: bounce back to the middle of the cell, body springy, little sparkles. Frame 6: land back in the start spot, proud smile, ready stance. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_special_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_special_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lá": classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy. Pose: book-power blast facing right, the whole body throws it. Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. Frame 2: lean far back like a spring, eyes shut tight, leaf-green energy swirling around the body. Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. Frame 4: belly thrust forward, a huge cone of leaf-green energy bursting out of the book to the right edge of the cell, ears thrown back. Frame 5: recoil, sliding back a little with dust puffs under the feet. Frame 6: stand tall, wink, small sparkles fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_hurt` · tier 2
Lưu thành `assets/battle/src/fighters/leo_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lá": classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy. Pose: hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_win_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_win_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lá": classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy. Pose: victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_ko` · tier 2
Lưu thành `assets/battle/src/fighters/leo_ko.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lá": classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy. Pose: sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_lua_idle` · tier 1
Lưu thành `assets/battle/src/fighters/leo_lua_idle.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lửa": warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy. Pose: standing ready in a friendly fighting stance, facing right, small confident smile. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_lua_idle_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_lua_idle_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lửa": warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy. Pose: idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_lua_attack_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_lua_attack_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lửa": warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy. Pose: flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, a big jagged starburst of warm orange fire energy twice the size of the head. Frame 5: bounce back to the middle of the cell, body springy, little sparkles. Frame 6: land back in the start spot, proud smile, ready stance. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_lua_special_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_lua_special_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lửa": warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy. Pose: book-power blast facing right, the whole body throws it. Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. Frame 2: lean far back like a spring, eyes shut tight, warm orange fire energy swirling around the body. Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. Frame 4: belly thrust forward, a huge cone of warm orange fire energy bursting out of the book to the right edge of the cell, ears thrown back. Frame 5: recoil, sliding back a little with dust puffs under the feet. Frame 6: stand tall, wink, small sparkles fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_lua_hurt` · tier 2
Lưu thành `assets/battle/src/fighters/leo_lua_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lửa": warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy. Pose: hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_lua_win_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_lua_win_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lửa": warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy. Pose: victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_lua_ko` · tier 2
Lưu thành `assets/battle/src/fighters/leo_lua_ko.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Lửa": warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy. Pose: sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_bang_idle` · tier 1
Lưu thành `assets/battle/src/fighters/leo_bang_idle.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Băng": light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy. Pose: standing ready in a friendly fighting stance, facing right, small confident smile. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_bang_idle_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_bang_idle_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_bang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Băng": light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy. Pose: idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_bang_attack_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_bang_attack_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_bang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Băng": light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy. Pose: flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, a big jagged starburst of sparkling ice-crystal energy twice the size of the head. Frame 5: bounce back to the middle of the cell, body springy, little sparkles. Frame 6: land back in the start spot, proud smile, ready stance. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_bang_special_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_bang_special_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_bang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Băng": light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy. Pose: book-power blast facing right, the whole body throws it. Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. Frame 2: lean far back like a spring, eyes shut tight, sparkling ice-crystal energy swirling around the body. Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. Frame 4: belly thrust forward, a huge cone of sparkling ice-crystal energy bursting out of the book to the right edge of the cell, ears thrown back. Frame 5: recoil, sliding back a little with dust puffs under the feet. Frame 6: stand tall, wink, small sparkles fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_bang_hurt` · tier 2
Lưu thành `assets/battle/src/fighters/leo_bang_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_bang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Băng": light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy. Pose: hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_bang_win_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_bang_win_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_bang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Băng": light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy. Pose: victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_bang_ko` · tier 2
Lưu thành `assets/battle/src/fighters/leo_bang_ko.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_bang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Băng": light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy. Pose: sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_hoa_idle` · tier 1
Lưu thành `assets/battle/src/fighters/leo_hoa_idle.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Hoa": pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy. Pose: standing ready in a friendly fighting stance, facing right, small confident smile. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_hoa_idle_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_hoa_idle_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_hoa_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Hoa": pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy. Pose: idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_hoa_attack_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_hoa_attack_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_hoa_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Hoa": pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy. Pose: flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, a big jagged starburst of swirling petal energy twice the size of the head. Frame 5: bounce back to the middle of the cell, body springy, little sparkles. Frame 6: land back in the start spot, proud smile, ready stance. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_hoa_special_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_hoa_special_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_hoa_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Hoa": pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy. Pose: book-power blast facing right, the whole body throws it. Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. Frame 2: lean far back like a spring, eyes shut tight, swirling petal energy swirling around the body. Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. Frame 4: belly thrust forward, a huge cone of swirling petal energy bursting out of the book to the right edge of the cell, ears thrown back. Frame 5: recoil, sliding back a little with dust puffs under the feet. Frame 6: stand tall, wink, small sparkles fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_hoa_hurt` · tier 2
Lưu thành `assets/battle/src/fighters/leo_hoa_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_hoa_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Hoa": pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy. Pose: hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_hoa_win_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_hoa_win_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_hoa_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Hoa": pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy. Pose: victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_hoa_ko` · tier 2
Lưu thành `assets/battle/src/fighters/leo_hoa_ko.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_hoa_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Hoa": pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy. Pose: sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_sam_idle` · tier 1
Lưu thành `assets/battle/src/fighters/leo_sam_idle.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sấm": sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy. Pose: standing ready in a friendly fighting stance, facing right, small confident smile. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_sam_idle_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_sam_idle_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_sam_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sấm": sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy. Pose: idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_sam_attack_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_sam_attack_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_sam_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sấm": sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy. Pose: flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, a big jagged starburst of crackling yellow spark energy twice the size of the head. Frame 5: bounce back to the middle of the cell, body springy, little sparkles. Frame 6: land back in the start spot, proud smile, ready stance. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_sam_special_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_sam_special_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_sam_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sấm": sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy. Pose: book-power blast facing right, the whole body throws it. Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. Frame 2: lean far back like a spring, eyes shut tight, crackling yellow spark energy swirling around the body. Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. Frame 4: belly thrust forward, a huge cone of crackling yellow spark energy bursting out of the book to the right edge of the cell, ears thrown back. Frame 5: recoil, sliding back a little with dust puffs under the feet. Frame 6: stand tall, wink, small sparkles fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_sam_hurt` · tier 2
Lưu thành `assets/battle/src/fighters/leo_sam_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_sam_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sấm": sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy. Pose: hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_sam_win_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_sam_win_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_sam_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sấm": sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy. Pose: victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_sam_ko` · tier 2
Lưu thành `assets/battle/src/fighters/leo_sam_ko.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_sam_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sấm": sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy. Pose: sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_dem_idle` · tier 1
Lưu thành `assets/battle/src/fighters/leo_dem_idle.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sao Đêm": soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy. Pose: standing ready in a friendly fighting stance, facing right, small confident smile. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_dem_idle_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_dem_idle_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_dem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sao Đêm": soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy. Pose: idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_dem_attack_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_dem_attack_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_dem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sao Đêm": soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy. Pose: flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, a big jagged starburst of twinkling starlight energy twice the size of the head. Frame 5: bounce back to the middle of the cell, body springy, little sparkles. Frame 6: land back in the start spot, proud smile, ready stance. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_dem_special_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_dem_special_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_dem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sao Đêm": soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy. Pose: book-power blast facing right, the whole body throws it. Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. Frame 2: lean far back like a spring, eyes shut tight, twinkling starlight energy swirling around the body. Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. Frame 4: belly thrust forward, a huge cone of twinkling starlight energy bursting out of the book to the right edge of the cell, ears thrown back. Frame 5: recoil, sliding back a little with dust puffs under the feet. Frame 6: stand tall, wink, small sparkles fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_dem_hurt` · tier 2
Lưu thành `assets/battle/src/fighters/leo_dem_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_dem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sao Đêm": soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy. Pose: hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_dem_win_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_dem_win_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_dem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sao Đêm": soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy. Pose: victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_dem_ko` · tier 2
Lưu thành `assets/battle/src/fighters/leo_dem_ko.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_dem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Sao Đêm": soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy. Pose: sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_cau_vong_idle` · tier 1
Lưu thành `assets/battle/src/fighters/leo_cau_vong_idle.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Cầu Vồng": teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy. Pose: standing ready in a friendly fighting stance, facing right, small confident smile. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_cau_vong_idle_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_cau_vong_idle_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_cau_vong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Cầu Vồng": teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy. Pose: idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_cau_vong_attack_sheet` · tier 1
Lưu thành `assets/battle/src/fighters/leo_cau_vong_attack_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_cau_vong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Cầu Vồng": teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy. Pose: flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, a big jagged starburst of rainbow energy twice the size of the head. Frame 5: bounce back to the middle of the cell, body springy, little sparkles. Frame 6: land back in the start spot, proud smile, ready stance. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_cau_vong_special_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_cau_vong_special_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_cau_vong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Cầu Vồng": teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy. Pose: book-power blast facing right, the whole body throws it. Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. Frame 2: lean far back like a spring, eyes shut tight, rainbow energy swirling around the body. Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. Frame 4: belly thrust forward, a huge cone of rainbow energy bursting out of the book to the right edge of the cell, ears thrown back. Frame 5: recoil, sliding back a little with dust puffs under the feet. Frame 6: stand tall, wink, small sparkles fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: start in the left third of the cell, leave empty space in front so the lunge can travel forward. Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_cau_vong_hurt` · tier 2
Lưu thành `assets/battle/src/fighters/leo_cau_vong_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_cau_vong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Cầu Vồng": teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy. Pose: hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `fighters/leo_cau_vong_win_sheet` · tier 2
Lưu thành `assets/battle/src/fighters/leo_cau_vong_win_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_cau_vong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Cầu Vồng": teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy. Pose: victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fighters/leo_cau_vong_ko` · tier 2
Lưu thành `assets/battle/src/fighters/leo_cau_vong_ko.png` · cỡ 1024x1024 · đính kèm: `assets/leo-front.png`, `assets/battle/src/fighters/leo_cau_vong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the outfit below change. Outfit and colour of "Leo Cầu Vồng": teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy. Pose: sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

## Quái 8 vùng

### `monsters/bo_ngu_gat_idle` · tier 1
Lưu thành `assets/battle/src/monsters/bo_ngu_gat_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bọ Ngủ Gật": a round sleepy ladybug with a nightcap, half-closed eyes, yawning. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bo_ngu_gat_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/bo_ngu_gat_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/bo_ngu_gat_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bọ Ngủ Gật": a round sleepy ladybug with a nightcap, half-closed eyes, yawning. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/bo_ngu_gat_attack` · tier 2
Lưu thành `assets/battle/src/monsters/bo_ngu_gat_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bo_ngu_gat_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bọ Ngủ Gật": a round sleepy ladybug with a nightcap, half-closed eyes, yawning. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bo_ngu_gat_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/bo_ngu_gat_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bo_ngu_gat_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bọ Ngủ Gật": a round sleepy ladybug with a nightcap, half-closed eyes, yawning. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bo_ngu_gat_ko` · tier 2
Lưu thành `assets/battle/src/monsters/bo_ngu_gat_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bo_ngu_gat_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bọ Ngủ Gật": a round sleepy ladybug with a nightcap, half-closed eyes, yawning. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sau_luoi_idle` · tier 1
Lưu thành `assets/battle/src/monsters/sau_luoi_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sâu Lười": a chubby lazy green caterpillar lying on a leaf like a hammock. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sau_luoi_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/sau_luoi_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/sau_luoi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sâu Lười": a chubby lazy green caterpillar lying on a leaf like a hammock. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/sau_luoi_attack` · tier 2
Lưu thành `assets/battle/src/monsters/sau_luoi_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/sau_luoi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sâu Lười": a chubby lazy green caterpillar lying on a leaf like a hammock. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sau_luoi_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/sau_luoi_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/sau_luoi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sâu Lười": a chubby lazy green caterpillar lying on a leaf like a hammock. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sau_luoi_ko` · tier 2
Lưu thành `assets/battle/src/monsters/sau_luoi_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/sau_luoi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sâu Lười": a chubby lazy green caterpillar lying on a leaf like a hammock. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/oc_cham_idle` · tier 1
Lưu thành `assets/battle/src/monsters/oc_cham_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Ốc Chậm": a slow snail with a spiral shell shaped like an alarm clock. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/oc_cham_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/oc_cham_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/oc_cham_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Ốc Chậm": a slow snail with a spiral shell shaped like an alarm clock. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/oc_cham_attack` · tier 2
Lưu thành `assets/battle/src/monsters/oc_cham_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/oc_cham_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Ốc Chậm": a slow snail with a spiral shell shaped like an alarm clock. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/oc_cham_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/oc_cham_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/oc_cham_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Ốc Chậm": a slow snail with a spiral shell shaped like an alarm clock. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/oc_cham_ko` · tier 2
Lưu thành `assets/battle/src/monsters/oc_cham_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/oc_cham_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Ốc Chậm": a slow snail with a spiral shell shaped like an alarm clock. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/nam_ngai_ngu_idle` · tier 1
Lưu thành `assets/battle/src/monsters/nam_ngai_ngu_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Nấm Ngại Ngủ": a big shy mushroom king with a red spotted cap, a tiny crown and a pillow, healing spores around. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/nam_ngai_ngu_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/nam_ngai_ngu_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/nam_ngai_ngu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Nấm Ngại Ngủ": a big shy mushroom king with a red spotted cap, a tiny crown and a pillow, healing spores around. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/nam_ngai_ngu_attack` · tier 1
Lưu thành `assets/battle/src/monsters/nam_ngai_ngu_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/nam_ngai_ngu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Nấm Ngại Ngủ": a big shy mushroom king with a red spotted cap, a tiny crown and a pillow, healing spores around. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/nam_ngai_ngu_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/nam_ngai_ngu_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/nam_ngai_ngu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Nấm Ngại Ngủ": a big shy mushroom king with a red spotted cap, a tiny crown and a pillow, healing spores around. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/nam_ngai_ngu_ko` · tier 1
Lưu thành `assets/battle/src/monsters/nam_ngai_ngu_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/nam_ngai_ngu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Nấm Ngại Ngủ": a big shy mushroom king with a red spotted cap, a tiny crown and a pillow, healing spores around. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/soc_hay_quen_idle` · tier 1
Lưu thành `assets/battle/src/monsters/soc_hay_quen_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sóc Hay Quên": a forgetful squirrel with sticky notes stuck on its tail, a confused question-mark look. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/soc_hay_quen_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/soc_hay_quen_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/soc_hay_quen_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sóc Hay Quên": a forgetful squirrel with sticky notes stuck on its tail, a confused question-mark look. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/soc_hay_quen_attack` · tier 2
Lưu thành `assets/battle/src/monsters/soc_hay_quen_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/soc_hay_quen_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sóc Hay Quên": a forgetful squirrel with sticky notes stuck on its tail, a confused question-mark look. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/soc_hay_quen_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/soc_hay_quen_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/soc_hay_quen_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sóc Hay Quên": a forgetful squirrel with sticky notes stuck on its tail, a confused question-mark look. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/soc_hay_quen_ko` · tier 2
Lưu thành `assets/battle/src/monsters/soc_hay_quen_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/soc_hay_quen_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sóc Hay Quên": a forgetful squirrel with sticky notes stuck on its tail, a confused question-mark look. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ech_lo_dang_idle` · tier 1
Lưu thành `assets/battle/src/monsters/ech_lo_dang_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Ếch Lơ Đãng": a dreamy daydreaming frog with big round glasses looking at the sky. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ech_lo_dang_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/ech_lo_dang_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/ech_lo_dang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Ếch Lơ Đãng": a dreamy daydreaming frog with big round glasses looking at the sky. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/ech_lo_dang_attack` · tier 2
Lưu thành `assets/battle/src/monsters/ech_lo_dang_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ech_lo_dang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Ếch Lơ Đãng": a dreamy daydreaming frog with big round glasses looking at the sky. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ech_lo_dang_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/ech_lo_dang_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ech_lo_dang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Ếch Lơ Đãng": a dreamy daydreaming frog with big round glasses looking at the sky. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ech_lo_dang_ko` · tier 2
Lưu thành `assets/battle/src/monsters/ech_lo_dang_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ech_lo_dang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Ếch Lơ Đãng": a dreamy daydreaming frog with big round glasses looking at the sky. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cu_quen_bai_idle` · tier 1
Lưu thành `assets/battle/src/monsters/cu_quen_bai_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cú Quên Bài": a sleepy owl with a messy pile of books on its head, wrapped in a foggy cloud. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cu_quen_bai_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/cu_quen_bai_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/cu_quen_bai_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cú Quên Bài": a sleepy owl with a messy pile of books on its head, wrapped in a foggy cloud. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/cu_quen_bai_attack` · tier 2
Lưu thành `assets/battle/src/monsters/cu_quen_bai_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/cu_quen_bai_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cú Quên Bài": a sleepy owl with a messy pile of books on its head, wrapped in a foggy cloud. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cu_quen_bai_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/cu_quen_bai_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/cu_quen_bai_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cú Quên Bài": a sleepy owl with a messy pile of books on its head, wrapped in a foggy cloud. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cu_quen_bai_ko` · tier 2
Lưu thành `assets/battle/src/monsters/cu_quen_bai_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/cu_quen_bai_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cú Quên Bài": a sleepy owl with a messy pile of books on its head, wrapped in a foggy cloud. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/gau_mo_mang_idle` · tier 1
Lưu thành `assets/battle/src/monsters/gau_mo_mang_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Gấu Mơ Màng": a big fluffy brown bear in pyjamas hugging a giant pillow, swirling wind around it. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/gau_mo_mang_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/gau_mo_mang_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/gau_mo_mang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Gấu Mơ Màng": a big fluffy brown bear in pyjamas hugging a giant pillow, swirling wind around it. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/gau_mo_mang_attack` · tier 1
Lưu thành `assets/battle/src/monsters/gau_mo_mang_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/gau_mo_mang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Gấu Mơ Màng": a big fluffy brown bear in pyjamas hugging a giant pillow, swirling wind around it. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/gau_mo_mang_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/gau_mo_mang_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/gau_mo_mang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Gấu Mơ Màng": a big fluffy brown bear in pyjamas hugging a giant pillow, swirling wind around it. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/gau_mo_mang_ko` · tier 1
Lưu thành `assets/battle/src/monsters/gau_mo_mang_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/gau_mo_mang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Gấu Mơ Màng": a big fluffy brown bear in pyjamas hugging a giant pillow, swirling wind around it. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/may_xam_lem_idle` · tier 1
Lưu thành `assets/battle/src/monsters/may_xam_lem_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mây Xám Lem": a grumpy little grey rain cloud with a smudge on its face. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/may_xam_lem_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/may_xam_lem_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/may_xam_lem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mây Xám Lem": a grumpy little grey rain cloud with a smudge on its face. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/may_xam_lem_attack` · tier 2
Lưu thành `assets/battle/src/monsters/may_xam_lem_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/may_xam_lem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mây Xám Lem": a grumpy little grey rain cloud with a smudge on its face. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/may_xam_lem_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/may_xam_lem_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/may_xam_lem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mây Xám Lem": a grumpy little grey rain cloud with a smudge on its face. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/may_xam_lem_ko` · tier 2
Lưu thành `assets/battle/src/monsters/may_xam_lem_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/may_xam_lem_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mây Xám Lem": a grumpy little grey rain cloud with a smudge on its face. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/chim_se_bao_idle` · tier 1
Lưu thành `assets/battle/src/monsters/chim_se_bao_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Chim Sẻ Bão": a small fluffy sparrow with wild windswept feathers. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/chim_se_bao_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/chim_se_bao_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/chim_se_bao_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Chim Sẻ Bão": a small fluffy sparrow with wild windswept feathers. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/chim_se_bao_attack` · tier 2
Lưu thành `assets/battle/src/monsters/chim_se_bao_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/chim_se_bao_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Chim Sẻ Bão": a small fluffy sparrow with wild windswept feathers. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/chim_se_bao_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/chim_se_bao_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/chim_se_bao_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Chim Sẻ Bão": a small fluffy sparrow with wild windswept feathers. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/chim_se_bao_ko` · tier 2
Lưu thành `assets/battle/src/monsters/chim_se_bao_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/chim_se_bao_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Chim Sẻ Bão": a small fluffy sparrow with wild windswept feathers. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/de_cung_dau_idle` · tier 1
Lưu thành `assets/battle/src/monsters/de_cung_dau_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Dê Cứng Đầu": a stubborn mountain goat with stone-grey curly horns and rock patches. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/de_cung_dau_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/de_cung_dau_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/de_cung_dau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Dê Cứng Đầu": a stubborn mountain goat with stone-grey curly horns and rock patches. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/de_cung_dau_attack` · tier 2
Lưu thành `assets/battle/src/monsters/de_cung_dau_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/de_cung_dau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Dê Cứng Đầu": a stubborn mountain goat with stone-grey curly horns and rock patches. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/de_cung_dau_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/de_cung_dau_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/de_cung_dau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Dê Cứng Đầu": a stubborn mountain goat with stone-grey curly horns and rock patches. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/de_cung_dau_ko` · tier 2
Lưu thành `assets/battle/src/monsters/de_cung_dau_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/de_cung_dau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Dê Cứng Đầu": a stubborn mountain goat with stone-grey curly horns and rock patches. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_may_mu_idle` · tier 1
Lưu thành `assets/battle/src/monsters/rong_may_mu_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Mây Mù": a long friendly cloud dragon made of puffy fog, sleepy eyes, misty breath. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_may_mu_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/rong_may_mu_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/rong_may_mu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Mây Mù": a long friendly cloud dragon made of puffy fog, sleepy eyes, misty breath. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/rong_may_mu_attack` · tier 1
Lưu thành `assets/battle/src/monsters/rong_may_mu_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rong_may_mu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Mây Mù": a long friendly cloud dragon made of puffy fog, sleepy eyes, misty breath. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_may_mu_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/rong_may_mu_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rong_may_mu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Mây Mù": a long friendly cloud dragon made of puffy fog, sleepy eyes, misty breath. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_may_mu_ko` · tier 1
Lưu thành `assets/battle/src/monsters/rong_may_mu_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rong_may_mu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Mây Mù": a long friendly cloud dragon made of puffy fog, sleepy eyes, misty breath. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/muc_nhoe_chu_idle` · tier 1
Lưu thành `assets/battle/src/monsters/muc_nhoe_chu_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mực Nhòe Chữ": a tiny squid that leaves blurry ink smudges, wearing a beret. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/muc_nhoe_chu_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/muc_nhoe_chu_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/muc_nhoe_chu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mực Nhòe Chữ": a tiny squid that leaves blurry ink smudges, wearing a beret. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/muc_nhoe_chu_attack` · tier 2
Lưu thành `assets/battle/src/monsters/muc_nhoe_chu_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/muc_nhoe_chu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mực Nhòe Chữ": a tiny squid that leaves blurry ink smudges, wearing a beret. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/muc_nhoe_chu_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/muc_nhoe_chu_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/muc_nhoe_chu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mực Nhòe Chữ": a tiny squid that leaves blurry ink smudges, wearing a beret. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/muc_nhoe_chu_ko` · tier 2
Lưu thành `assets/battle/src/monsters/muc_nhoe_chu_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/muc_nhoe_chu_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Mực Nhòe Chữ": a tiny squid that leaves blurry ink smudges, wearing a beret. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cua_noi_ngang_idle` · tier 1
Lưu thành `assets/battle/src/monsters/cua_noi_ngang_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Cua Nói Ngang": a sideways-walking crab holding a tiny megaphone, cheeky grin. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cua_noi_ngang_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/cua_noi_ngang_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/cua_noi_ngang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Cua Nói Ngang": a sideways-walking crab holding a tiny megaphone, cheeky grin. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/cua_noi_ngang_attack` · tier 2
Lưu thành `assets/battle/src/monsters/cua_noi_ngang_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/cua_noi_ngang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Cua Nói Ngang": a sideways-walking crab holding a tiny megaphone, cheeky grin. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cua_noi_ngang_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/cua_noi_ngang_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/cua_noi_ngang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Cua Nói Ngang": a sideways-walking crab holding a tiny megaphone, cheeky grin. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/cua_noi_ngang_ko` · tier 2
Lưu thành `assets/battle/src/monsters/cua_noi_ngang_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/cua_noi_ngang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Cua Nói Ngang": a sideways-walking crab holding a tiny megaphone, cheeky grin. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ca_noc_phong_idle` · tier 1
Lưu thành `assets/battle/src/monsters/ca_noc_phong_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cá Nóc Phồng": a puffer fish puffed up like a balloon with soft spikes, a bandage it can heal with. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ca_noc_phong_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/ca_noc_phong_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/ca_noc_phong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cá Nóc Phồng": a puffer fish puffed up like a balloon with soft spikes, a bandage it can heal with. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/ca_noc_phong_attack` · tier 2
Lưu thành `assets/battle/src/monsters/ca_noc_phong_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ca_noc_phong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cá Nóc Phồng": a puffer fish puffed up like a balloon with soft spikes, a bandage it can heal with. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ca_noc_phong_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/ca_noc_phong_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ca_noc_phong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cá Nóc Phồng": a puffer fish puffed up like a balloon with soft spikes, a bandage it can heal with. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ca_noc_phong_ko` · tier 2
Lưu thành `assets/battle/src/monsters/ca_noc_phong_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ca_noc_phong_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Cá Nóc Phồng": a puffer fish puffed up like a balloon with soft spikes, a bandage it can heal with. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bach_tuoc_roi_idle` · tier 1
Lưu thành `assets/battle/src/monsters/bach_tuoc_roi_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Bạch Tuộc Rối": a giant purple octopus tangled in its own arms and question marks, sprays fog-ink. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bach_tuoc_roi_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/bach_tuoc_roi_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/bach_tuoc_roi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Bạch Tuộc Rối": a giant purple octopus tangled in its own arms and question marks, sprays fog-ink. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/bach_tuoc_roi_attack` · tier 1
Lưu thành `assets/battle/src/monsters/bach_tuoc_roi_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bach_tuoc_roi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Bạch Tuộc Rối": a giant purple octopus tangled in its own arms and question marks, sprays fog-ink. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bach_tuoc_roi_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/bach_tuoc_roi_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bach_tuoc_roi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Bạch Tuộc Rối": a giant purple octopus tangled in its own arms and question marks, sprays fog-ink. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bach_tuoc_roi_ko` · tier 1
Lưu thành `assets/battle/src/monsters/bach_tuoc_roi_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bach_tuoc_roi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Bạch Tuộc Rối": a giant purple octopus tangled in its own arms and question marks, sprays fog-ink. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/doi_pha_le_idle` · tier 1
Lưu thành `assets/battle/src/monsters/doi_pha_le_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Dơi Pha Lê": a small bat with shiny crystal wings, upside-down grin. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/doi_pha_le_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/doi_pha_le_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/doi_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Dơi Pha Lê": a small bat with shiny crystal wings, upside-down grin. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/doi_pha_le_attack` · tier 2
Lưu thành `assets/battle/src/monsters/doi_pha_le_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/doi_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Dơi Pha Lê": a small bat with shiny crystal wings, upside-down grin. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/doi_pha_le_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/doi_pha_le_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/doi_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Dơi Pha Lê": a small bat with shiny crystal wings, upside-down grin. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/doi_pha_le_ko` · tier 2
Lưu thành `assets/battle/src/monsters/doi_pha_le_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/doi_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Dơi Pha Lê": a small bat with shiny crystal wings, upside-down grin. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/than_lan_doi_mau_idle` · tier 1
Lưu thành `assets/battle/src/monsters/than_lan_doi_mau_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Thằn Lằn Đổi Màu": a chameleon whose skin shifts through gem colours, curly tail. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/than_lan_doi_mau_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/than_lan_doi_mau_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/than_lan_doi_mau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Thằn Lằn Đổi Màu": a chameleon whose skin shifts through gem colours, curly tail. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/than_lan_doi_mau_attack` · tier 2
Lưu thành `assets/battle/src/monsters/than_lan_doi_mau_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/than_lan_doi_mau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Thằn Lằn Đổi Màu": a chameleon whose skin shifts through gem colours, curly tail. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/than_lan_doi_mau_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/than_lan_doi_mau_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/than_lan_doi_mau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Thằn Lằn Đổi Màu": a chameleon whose skin shifts through gem colours, curly tail. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/than_lan_doi_mau_ko` · tier 2
Lưu thành `assets/battle/src/monsters/than_lan_doi_mau_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/than_lan_doi_mau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Thằn Lằn Đổi Màu": a chameleon whose skin shifts through gem colours, curly tail. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rua_da_idle` · tier 1
Lưu thành `assets/battle/src/monsters/rua_da_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Rùa Đá": a sturdy turtle whose shell is a pile of mossy stones, slow and proud. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rua_da_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/rua_da_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/rua_da_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Rùa Đá": a sturdy turtle whose shell is a pile of mossy stones, slow and proud. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/rua_da_attack` · tier 2
Lưu thành `assets/battle/src/monsters/rua_da_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rua_da_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Rùa Đá": a sturdy turtle whose shell is a pile of mossy stones, slow and proud. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rua_da_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/rua_da_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rua_da_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Rùa Đá": a sturdy turtle whose shell is a pile of mossy stones, slow and proud. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rua_da_ko` · tier 2
Lưu thành `assets/battle/src/monsters/rua_da_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rua_da_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Rùa Đá": a sturdy turtle whose shell is a pile of mossy stones, slow and proud. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/khong_lo_pha_le_idle` · tier 1
Lưu thành `assets/battle/src/monsters/khong_lo_pha_le_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Khổng Lồ Pha Lê": a big gentle crystal golem with a glowing gem heart and stone armour plates. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/khong_lo_pha_le_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/khong_lo_pha_le_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/khong_lo_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Khổng Lồ Pha Lê": a big gentle crystal golem with a glowing gem heart and stone armour plates. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/khong_lo_pha_le_attack` · tier 1
Lưu thành `assets/battle/src/monsters/khong_lo_pha_le_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/khong_lo_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Khổng Lồ Pha Lê": a big gentle crystal golem with a glowing gem heart and stone armour plates. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/khong_lo_pha_le_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/khong_lo_pha_le_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/khong_lo_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Khổng Lồ Pha Lê": a big gentle crystal golem with a glowing gem heart and stone armour plates. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/khong_lo_pha_le_ko` · tier 1
Lưu thành `assets/battle/src/monsters/khong_lo_pha_le_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/khong_lo_pha_le_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Khổng Lồ Pha Lê": a big gentle crystal golem with a glowing gem heart and stone armour plates. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sach_bay_idle` · tier 1
Lưu thành `assets/battle/src/monsters/sach_bay_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sách Bay": a mischievous flying book flapping its pages like wings, little fangs made of bookmarks. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sach_bay_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/sach_bay_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/sach_bay_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sách Bay": a mischievous flying book flapping its pages like wings, little fangs made of bookmarks. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/sach_bay_attack` · tier 2
Lưu thành `assets/battle/src/monsters/sach_bay_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/sach_bay_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sách Bay": a mischievous flying book flapping its pages like wings, little fangs made of bookmarks. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sach_bay_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/sach_bay_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/sach_bay_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sách Bay": a mischievous flying book flapping its pages like wings, little fangs made of bookmarks. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/sach_bay_ko` · tier 2
Lưu thành `assets/battle/src/monsters/sach_bay_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/sach_bay_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Sách Bay": a mischievous flying book flapping its pages like wings, little fangs made of bookmarks. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/but_chi_cau_idle` · tier 1
Lưu thành `assets/battle/src/monsters/but_chi_cau_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bút Chì Cáu": a grumpy pencil with an eraser hat, scribbling angrily. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/but_chi_cau_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/but_chi_cau_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/but_chi_cau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bút Chì Cáu": a grumpy pencil with an eraser hat, scribbling angrily. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/but_chi_cau_attack` · tier 2
Lưu thành `assets/battle/src/monsters/but_chi_cau_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/but_chi_cau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bút Chì Cáu": a grumpy pencil with an eraser hat, scribbling angrily. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/but_chi_cau_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/but_chi_cau_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/but_chi_cau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bút Chì Cáu": a grumpy pencil with an eraser hat, scribbling angrily. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/but_chi_cau_ko` · tier 2
Lưu thành `assets/battle/src/monsters/but_chi_cau_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/but_chi_cau_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bút Chì Cáu": a grumpy pencil with an eraser hat, scribbling angrily. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/dong_ho_voi_idle` · tier 1
Lưu thành `assets/battle/src/monsters/dong_ho_voi_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Đồng Hồ Vội": a hurried alarm clock running on two little legs, sweating, gusts of wind from its bells. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/dong_ho_voi_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/dong_ho_voi_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/dong_ho_voi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Đồng Hồ Vội": a hurried alarm clock running on two little legs, sweating, gusts of wind from its bells. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/dong_ho_voi_attack` · tier 2
Lưu thành `assets/battle/src/monsters/dong_ho_voi_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/dong_ho_voi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Đồng Hồ Vội": a hurried alarm clock running on two little legs, sweating, gusts of wind from its bells. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/dong_ho_voi_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/dong_ho_voi_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/dong_ho_voi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Đồng Hồ Vội": a hurried alarm clock running on two little legs, sweating, gusts of wind from its bells. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/dong_ho_voi_ko` · tier 2
Lưu thành `assets/battle/src/monsters/dong_ho_voi_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/dong_ho_voi_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Đồng Hồ Vội": a hurried alarm clock running on two little legs, sweating, gusts of wind from its bells. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phu_thuy_muc_idle` · tier 1
Lưu thành `assets/battle/src/monsters/phu_thuy_muc_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Phù Thủy Mực": a cute ink witch in a pointy hat made of a fountain-pen nib, swirling ink fog magic. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phu_thuy_muc_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/phu_thuy_muc_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/phu_thuy_muc_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Phù Thủy Mực": a cute ink witch in a pointy hat made of a fountain-pen nib, swirling ink fog magic. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/phu_thuy_muc_attack` · tier 1
Lưu thành `assets/battle/src/monsters/phu_thuy_muc_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/phu_thuy_muc_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Phù Thủy Mực": a cute ink witch in a pointy hat made of a fountain-pen nib, swirling ink fog magic. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phu_thuy_muc_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/phu_thuy_muc_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/phu_thuy_muc_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Phù Thủy Mực": a cute ink witch in a pointy hat made of a fountain-pen nib, swirling ink fog magic. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phu_thuy_muc_ko` · tier 1
Lưu thành `assets/battle/src/monsters/phu_thuy_muc_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/phu_thuy_muc_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Phù Thủy Mực": a cute ink witch in a pointy hat made of a fountain-pen nib, swirling ink fog magic. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ky_nhong_lua_idle` · tier 1
Lưu thành `assets/battle/src/monsters/ky_nhong_lua_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Kỳ Nhông Lửa": a small salamander with a flickering flame tail, playful. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ky_nhong_lua_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/ky_nhong_lua_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/ky_nhong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Kỳ Nhông Lửa": a small salamander with a flickering flame tail, playful. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/ky_nhong_lua_attack` · tier 2
Lưu thành `assets/battle/src/monsters/ky_nhong_lua_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ky_nhong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Kỳ Nhông Lửa": a small salamander with a flickering flame tail, playful. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ky_nhong_lua_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/ky_nhong_lua_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ky_nhong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Kỳ Nhông Lửa": a small salamander with a flickering flame tail, playful. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/ky_nhong_lua_ko` · tier 2
Lưu thành `assets/battle/src/monsters/ky_nhong_lua_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/ky_nhong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Kỳ Nhông Lửa": a small salamander with a flickering flame tail, playful. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/da_nung_hon_idle` · tier 1
Lưu thành `assets/battle/src/monsters/da_nung_hon_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Đá Nung Hờn": a sulking warm lava rock with glowing orange cracks, pouty face. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/da_nung_hon_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/da_nung_hon_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/da_nung_hon_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Đá Nung Hờn": a sulking warm lava rock with glowing orange cracks, pouty face. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/da_nung_hon_attack` · tier 2
Lưu thành `assets/battle/src/monsters/da_nung_hon_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/da_nung_hon_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Đá Nung Hờn": a sulking warm lava rock with glowing orange cracks, pouty face. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/da_nung_hon_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/da_nung_hon_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/da_nung_hon_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Đá Nung Hờn": a sulking warm lava rock with glowing orange cracks, pouty face. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/da_nung_hon_ko` · tier 2
Lưu thành `assets/battle/src/monsters/da_nung_hon_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/da_nung_hon_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Đá Nung Hờn": a sulking warm lava rock with glowing orange cracks, pouty face. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phuong_lua_idle` · tier 1
Lưu thành `assets/battle/src/monsters/phuong_lua_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Phượng Lửa": a small fiery phoenix chick with ember feathers, blowing hot wind. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phuong_lua_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/phuong_lua_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/phuong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Phượng Lửa": a small fiery phoenix chick with ember feathers, blowing hot wind. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/phuong_lua_attack` · tier 2
Lưu thành `assets/battle/src/monsters/phuong_lua_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/phuong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Phượng Lửa": a small fiery phoenix chick with ember feathers, blowing hot wind. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phuong_lua_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/phuong_lua_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/phuong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Phượng Lửa": a small fiery phoenix chick with ember feathers, blowing hot wind. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/phuong_lua_ko` · tier 2
Lưu thành `assets/battle/src/monsters/phuong_lua_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/phuong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Phượng Lửa": a small fiery phoenix chick with ember feathers, blowing hot wind. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_lua_idle` · tier 1
Lưu thành `assets/battle/src/monsters/rong_lua_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Lửa": a chubby red fire dragon with tiny wings, a big belly and a warm smile, healing ember glow. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_lua_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/rong_lua_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/rong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Lửa": a chubby red fire dragon with tiny wings, a big belly and a warm smile, healing ember glow. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/rong_lua_attack` · tier 1
Lưu thành `assets/battle/src/monsters/rong_lua_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Lửa": a chubby red fire dragon with tiny wings, a big belly and a warm smile, healing ember glow. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_lua_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/rong_lua_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Lửa": a chubby red fire dragon with tiny wings, a big belly and a warm smile, healing ember glow. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/rong_lua_ko` · tier 1
Lưu thành `assets/battle/src/monsters/rong_lua_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/rong_lua_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Rồng Lửa": a chubby red fire dragon with tiny wings, a big belly and a warm smile, healing ember glow. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bong_sao_lac_idle` · tier 1
Lưu thành `assets/battle/src/monsters/bong_sao_lac_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bóng Sao Lạc": a lost little star spirit with a lantern, glowing softly. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bong_sao_lac_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/bong_sao_lac_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/bong_sao_lac_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bóng Sao Lạc": a lost little star spirit with a lantern, glowing softly. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/bong_sao_lac_attack` · tier 2
Lưu thành `assets/battle/src/monsters/bong_sao_lac_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bong_sao_lac_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bóng Sao Lạc": a lost little star spirit with a lantern, glowing softly. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bong_sao_lac_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/bong_sao_lac_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bong_sao_lac_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bóng Sao Lạc": a lost little star spirit with a lantern, glowing softly. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/bong_sao_lac_ko` · tier 2
Lưu thành `assets/battle/src/monsters/bong_sao_lac_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/bong_sao_lac_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Bóng Sao Lạc": a lost little star spirit with a lantern, glowing softly. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/robot_do_so_idle` · tier 1
Lưu thành `assets/battle/src/monsters/robot_do_so_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Robot Đố Số": a boxy toy robot with a number-pad belly and blinking antenna. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/robot_do_so_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/robot_do_so_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/robot_do_so_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Robot Đố Số": a boxy toy robot with a number-pad belly and blinking antenna. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/robot_do_so_attack` · tier 2
Lưu thành `assets/battle/src/monsters/robot_do_so_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/robot_do_so_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Robot Đố Số": a boxy toy robot with a number-pad belly and blinking antenna. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/robot_do_so_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/robot_do_so_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/robot_do_so_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Robot Đố Số": a boxy toy robot with a number-pad belly and blinking antenna. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/robot_do_so_ko` · tier 2
Lưu thành `assets/battle/src/monsters/robot_do_so_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/robot_do_so_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a small cartoon monster "Robot Đố Số": a boxy toy robot with a number-pad belly and blinking antenna. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/hiep_si_gio_idle` · tier 1
Lưu thành `assets/battle/src/monsters/hiep_si_gio_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Hiệp Sĩ Gió": a small knight in silver armour with a windmill-shaped shield, cape blowing. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/hiep_si_gio_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/hiep_si_gio_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/hiep_si_gio_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Hiệp Sĩ Gió": a small knight in silver armour with a windmill-shaped shield, cape blowing. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/hiep_si_gio_attack` · tier 2
Lưu thành `assets/battle/src/monsters/hiep_si_gio_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/hiep_si_gio_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Hiệp Sĩ Gió": a small knight in silver armour with a windmill-shaped shield, cape blowing. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/hiep_si_gio_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/hiep_si_gio_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/hiep_si_gio_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Hiệp Sĩ Gió": a small knight in silver armour with a windmill-shaped shield, cape blowing. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/hiep_si_gio_ko` · tier 2
Lưu thành `assets/battle/src/monsters/hiep_si_gio_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/hiep_si_gio_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a sturdy elite cartoon monster "Hiệp Sĩ Gió": a small knight in silver armour with a windmill-shaped shield, cape blowing. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/vua_quen_lang_idle` · tier 1
Lưu thành `assets/battle/src/monsters/vua_quen_lang_idle.png` · cỡ 1024x1024

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Vua Quên Lãng": a big grumpy king made of grey stone with a crooked crown and an hourglass sceptre, stone armour. Pose: standing facing left, ready to fight, mischievous but cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/vua_quen_lang_idle_sheet` · tier 2
Lưu thành `assets/battle/src/monsters/vua_quen_lang_idle_sheet.png` · cỡ 1024x1024 · lưới 2 x 2 = 4 khung · đính kèm: `assets/battle/src/monsters/vua_quen_lang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Vua Quên Lãng": a big grumpy king made of grey stone with a crooked crown and an hourglass sceptre, stone armour. Pose: idle loop facing left: bob up and down, blink. A sprite sheet: 2 columns x 2 rows grid of equal cells, 4 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `monsters/vua_quen_lang_attack` · tier 1
Lưu thành `assets/battle/src/monsters/vua_quen_lang_attack.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/vua_quen_lang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Vua Quên Lãng": a big grumpy king made of grey stone with a crooked crown and an hourglass sceptre, stone armour. Pose: attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/vua_quen_lang_hurt` · tier 2
Lưu thành `assets/battle/src/monsters/vua_quen_lang_hurt.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/vua_quen_lang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Vua Quên Lãng": a big grumpy king made of grey stone with a crooked crown and an hourglass sceptre, stone armour. Pose: hit facing left, eyes squeezed shut, bouncing back, funny (no injury). Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

### `monsters/vua_quen_lang_ko` · tier 1
Lưu thành `assets/battle/src/monsters/vua_quen_lang_ko.png` · cỡ 1024x1024 · đính kèm: `assets/battle/src/monsters/vua_quen_lang_idle.png`

```
Use the attached picture as the character reference: same character, same proportions, same line style. Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. a big imposing (still cute) boss cartoon monster "Vua Quên Lãng": a big grumpy king made of grey stone with a crooked crown and an hourglass sceptre, stone armour. Pose: defeated: flat on the ground with swirly eyes and little stars, funny and cute. Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.
```

## Hiệu ứng chiêu

### `fx/hit_sheet` · tier 1
Lưu thành `assets/battle/src/fx/hit_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: a small white-yellow impact burst with four sparkles, comic style. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/kep_sheet` · tier 1
Lưu thành `assets/battle/src/fx/kep_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: two quick impact bursts one after the other, white and light blue streaks. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/chuong_sheet` · tier 1
Lưu thành `assets/battle/src/fx/chuong_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: a big round green energy palm wave rushing to the right with leaves and sparkles, expanding then fading. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/bao_sao_sheet` · tier 1
Lưu thành `assets/battle/src/fx/bao_sao_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: a whirling storm of many golden stars spiralling outward, then scattering. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/tuyet_ky_sheet` · tier 1
Lưu thành `assets/battle/src/fx/tuyet_ky_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: a huge rainbow light beam bursting from an open glowing book, rays, stars and confetti, the biggest effect. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/fog_sheet` · tier 2
Lưu thành `assets/battle/src/fx/fog_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: a soft grey-lilac fog cloud rolling in and thinning out. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/wind_sheet` · tier 2
Lưu thành `assets/battle/src/fx/wind_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: curved white-blue wind gusts swirling from right to left. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/stone_sheet` · tier 2
Lưu thành `assets/battle/src/fx/stone_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: grey stone armour plates closing around like a shield with a shimmer. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

### `fx/heal_sheet` · tier 2
Lưu thành `assets/battle/src/fx/heal_sheet.png` · cỡ 1536x1024 · lưới 3 x 2 = 6 khung

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Visual effect, no character: soft green plus signs and sparkles rising in a gentle spiral. A sprite sheet: 3 columns x 2 rows grid of equal cells, 6 animation frames read left to right, top to bottom. The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.
```

## Nền

### `bg/region_0` · tier 1
Lưu thành `assets/battle/src/bg/region_0.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Đồi Cỏ Non: gentle green hills, daisies, a dirt path, fluffy clouds, morning sun. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/region_1` · tier 1
Lưu thành `assets/battle/src/bg/region_1.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Rừng Lá Thì Thầm: a friendly forest with tall trees, glowing mushrooms, light beams through leaves. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/region_2` · tier 1
Lưu thành `assets/battle/src/bg/region_2.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Thung Lũng Mây: a valley among floating clouds, rope bridges, distant mountains. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/region_3` · tier 1
Lưu thành `assets/battle/src/bg/region_3.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Biển Gương: a calm shiny sea and a sandy beach with shells and coral, a mirror-like reflection. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/region_4` · tier 1
Lưu thành `assets/battle/src/bg/region_4.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Hang Pha Lê: a cave full of glowing pink and blue crystals, soft sparkles. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/region_5` · tier 1
Lưu thành `assets/battle/src/bg/region_5.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Thư Viện Bay: a magical library with floating books and staircases, warm lamps. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/region_6` · tier 1
Lưu thành `assets/battle/src/bg/region_6.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Núi Lửa Đố Vui: a cartoon volcano island, warm orange sky, harmless lava rivers, palm trees. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/region_7` · tier 1
Lưu thành `assets/battle/src/bg/region_7.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: Lâu Đài Sao: a starry night castle in the sky with crescent moon, lanterns and stars. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.
```

### `bg/ranked` · tier 1
Lưu thành `assets/battle/src/bg/ranked.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: A cheerful quiz arena at dusk: a round stage with a soft spotlight, banners with book symbols (no letters), crowd of blurred shapes, empty fighting floor across the lower third, no characters.
```

### `bg/friend` · tier 2
Lưu thành `assets/battle/src/bg/friend.png` · cỡ 1024x1536

```
Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. No text, no letters, no numbers, no logo, no watermark, no frame. Game background, portrait, no characters: A cosy schoolyard after class with trees and a big chalkboard (blank), warm afternoon light, empty play area across the lower third, no characters.
```

## Âm thanh (ElevenLabs Sound Effects)

### `sfx/tap` · tier 1
Lưu thành `assets/battle/audio/sfx/tap.mp3`

```
soft bubbly UI tap, 0.3 seconds
```

### `sfx/right` · tier 1
Lưu thành `assets/battle/audio/sfx/right.mp3`

```
bright happy correct-answer chime, two rising notes, 0.8 seconds
```

### `sfx/wrong` · tier 1
Lưu thành `assets/battle/audio/sfx/wrong.mp3`

```
gentle cartoon wrong-answer bonk, soft and not scary, 0.7 seconds
```

### `sfx/hit` · tier 1
Lưu thành `assets/battle/audio/sfx/hit.mp3`

```
light cartoon punch whoosh and pop, 0.5 seconds
```

### `sfx/kep` · tier 1
Lưu thành `assets/battle/audio/sfx/kep.mp3`

```
two quick cartoon punches pop pop, 0.7 seconds
```

### `sfx/chuong` · tier 1
Lưu thành `assets/battle/audio/sfx/chuong.mp3`

```
magical energy palm blast: whoosh, swell and sparkling impact, 1.5 seconds
```

### `sfx/bao_sao` · tier 1
Lưu thành `assets/battle/audio/sfx/bao_sao.mp3`

```
swirling star storm: twinkling chimes spinning faster and a shimmering burst, 2 seconds
```

### `sfx/tuyet_ky` · tier 1
Lưu thành `assets/battle/audio/sfx/tuyet_ky.mp3`

```
epic but kid-friendly ultimate move: rising choir-like synth, big magical boom, sparkles raining down, 3 seconds
```

### `sfx/hurt` · tier 2
Lưu thành `assets/battle/audio/sfx/hurt.mp3`

```
cute cartoon ouch squeak, 0.5 seconds
```

### `sfx/ko` · tier 2
Lưu thành `assets/battle/audio/sfx/ko.mp3`

```
cartoon knock-out: dizzy slide whistle down and soft thud with birds tweeting, 1.5 seconds
```

### `sfx/win` · tier 1
Lưu thành `assets/battle/audio/sfx/win.mp3`

```
short victory fanfare with bells, cheerful, 2.5 seconds
```

### `sfx/lose` · tier 1
Lưu thành `assets/battle/audio/sfx/lose.mp3`

```
short gentle sad trombone, friendly and funny, 2 seconds
```

### `sfx/countdown` · tier 2
Lưu thành `assets/battle/audio/sfx/countdown.mp3`

```
three soft beeps and a higher go beep, 3 seconds
```

### `sfx/match_found` · tier 1
Lưu thành `assets/battle/audio/sfx/match_found.mp3`

```
exciting match found: drum roll and a bright ding, 1.2 seconds
```

### `sfx/emote` · tier 2
Lưu thành `assets/battle/audio/sfx/emote.mp3`

```
tiny pop bubble, 0.3 seconds
```

### `sfx/fog` · tier 2
Lưu thành `assets/battle/audio/sfx/fog.mp3`

```
soft misty whoosh, 1 second
```

### `sfx/wind` · tier 2
Lưu thành `assets/battle/audio/sfx/wind.mp3`

```
quick cartoon gust of wind, 1 second
```

### `sfx/stone` · tier 2
Lưu thành `assets/battle/audio/sfx/stone.mp3`

```
stone shield clunk with a shimmer, 0.8 seconds
```

### `sfx/heal` · tier 2
Lưu thành `assets/battle/audio/sfx/heal.mp3`

```
gentle magical heal sparkle rising, 1 second
```

### `sfx/star_gain` · tier 2
Lưu thành `assets/battle/audio/sfx/star_gain.mp3`

```
twinkle star collected, 0.6 seconds
```

### `sfx/coin` · tier 2
Lưu thành `assets/battle/audio/sfx/coin.mp3`

```
coin clink, 0.5 seconds
```

## Nhạc (ElevenLabs Music)

### `music/m_battle` · tier 1
Lưu thành `assets/battle/audio/music/m_battle.mp3`

```
Upbeat playful chiptune and orchestra hybrid battle music for a kids quiz game, 140 bpm, bouncy bass, bright synth lead, loopable, not scary, 60 seconds
```

### `music/m_boss` · tier 2
Lưu thành `assets/battle/audio/music/m_boss.mp3`

```
Exciting boss battle music for a kids game, heroic and a little dramatic but friendly, drums and brass with chiptune lead, loopable, 60 seconds
```

### `music/m_lobby` · tier 2
Lưu thành `assets/battle/audio/music/m_lobby.mp3`

```
Relaxed cheerful lobby music for a kids game, ukulele, marimba and light drums, loopable, 45 seconds
```

## Lời bình (ElevenLabs Text to Speech, giọng Việt vui, trẻ)

### `voice/v_ready` · tier 1
Lưu thành `assets/battle/audio/voice/v_ready.mp3`

```
Sẵn sàng chưa? Bắt đầu!
```

### `voice/v_chuong` · tier 1
Lưu thành `assets/battle/audio/voice/v_chuong.mp3`

```
Chưởng Leo!
```

### `voice/v_bao_sao` · tier 1
Lưu thành `assets/battle/audio/voice/v_bao_sao.mp3`

```
Bão sao!
```

### `voice/v_tuyet_ky` · tier 1
Lưu thành `assets/battle/audio/voice/v_tuyet_ky.mp3`

```
Tuyệt kỹ!
```

### `voice/v_ko` · tier 1
Lưu thành `assets/battle/audio/voice/v_ko.mp3`

```
Hạ gục!
```

### `voice/v_win` · tier 1
Lưu thành `assets/battle/audio/voice/v_win.mp3`

```
Chiến thắng!
```

### `voice/v_lose` · tier 1
Lưu thành `assets/battle/audio/voice/v_lose.mp3`

```
Tiếc quá! Lần sau cố lên nhé!
```

### `voice/v_perfect` · tier 2
Lưu thành `assets/battle/audio/voice/v_perfect.mp3`

```
Hoàn hảo!
```

### `voice/v_combo` · tier 2
Lưu thành `assets/battle/audio/voice/v_combo.mp3`

```
Liên hoàn!
```
