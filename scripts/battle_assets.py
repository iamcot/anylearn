#!/usr/bin/env python3
"""Pictures and sounds of Võ đài Leo (plan 23): one list, four commands.

    ./scripts/battle_assets.sh                               # ONE command: keys from .env, images + sounds, build, status
    python3 scripts/battle_assets.py prompts                 # write plans/23-vo-dai-leo-asset-prompts.md (copy into ChatGPT / ElevenLabs by hand)
    python3 scripts/battle_assets.py status                  # what is made, what is missing (tier 1 first)
    python3 scripts/battle_assets.py gen --tier 1 --dry-run  # how many calls and roughly how much
    python3 scripts/battle_assets.py gen --tier 1            # make the missing ones through the APIs (OpenAI images + ElevenLabs)
    python3 scripts/battle_assets.py gen --only leo_lua      # only ids containing "leo_lua"; --force remakes existing files
    python3 scripts/battle_assets.py helper --only monsters  # ChatGPT by hand: copies each prompt, waits for the download in ~/Downloads, renames it
    python3 scripts/battle_assets.py build                   # cut sheets, remove backgrounds, write webp/mp3 to anylearn_v2/public/battle + the FE manifest

Keys (never commit them): OPENAI_API_KEY (OPENAI_IMAGE_MODEL, default gpt-image-1), ELEVENLABS_API_KEY, ELEVENLABS_VOICE_ID
(a lively Vietnamese voice; ELEVENLABS_MODEL default eleven_multilingual_v2).

Sources live in assets/battle/src/<group>/<id>.png and assets/battle/audio/<group>/<id>.mp3. A sprite sheet is drawn as a
grid (3 x 2 = 6 frames by default) because image models cannot draw a 6-wide strip; `build` cuts the grid, removes the
background, cuts every frame with the SAME box (the character keeps its size and its feet stay on one line) and lays the
frames in one row, which is what the game animates. Everything the game finds in public/battle is listed in
anylearn_v2/src/lib/battle/assetManifest.ts; anything missing falls back (sheet -> still -> drawn placeholder; no sound).

The characters are an original design: Leo, the anyLEARN mascot (assets/leo-front.png), in seven colour outfits, and 32
original monsters. Never ask for a character, style or name of an existing game or show.
"""
import argparse
import base64
import glob
import json
import os
import re
import shutil
import subprocess
import sys
import time
import urllib.request
import uuid

sys.dont_write_bytecode = True  # importing farm_assets must not touch the tracked __pycache__

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), '..'))
SRC = os.path.join(ROOT, 'assets', 'battle', 'src')
AUDIO_SRC = os.path.join(ROOT, 'assets', 'battle', 'audio')
OUT = os.path.join(ROOT, 'anylearn_v2', 'public', 'battle')
MANIFEST_TS = os.path.join(ROOT, 'anylearn_v2', 'src', 'lib', 'battle', 'assetManifest.ts')
PROMPTS_MD = os.path.join(ROOT, 'plans', '23-vo-dai-leo-asset-prompts.md')
LEO_REF = os.path.join(ROOT, 'assets', 'leo-front.png')

# ------------------------------------------------------------------ style

STYLE = ('Bright, cute, friendly 2D game art for children 6-12: chibi proportions, thick clean dark-green outlines, soft cel shading '
         'with one highlight, saturated cheerful colours, rounded shapes, big shiny eyes, rosy cheeks. Original character design. '
         'No text, no letters, no numbers, no logo, no watermark, no frame.')
TRANSPARENT = 'Single character centred, full body visible with a little margin, on a fully transparent background, no ground, no shadow.'
GRID = ('A sprite sheet: {cols} columns x {rows} rows grid of equal cells, {n} animation frames read left to right, top to bottom. '
        'The SAME character at the SAME size, scale and position in every cell, feet on the same line, only the pose changes; '
        'smooth in-between poses so the frames loop; transparent background; no grid lines, no borders, no numbers.')
# Attacks must not use GRID: with "same position, only the pose changes" the models draw a character that stands still and
# barely moves an arm. Chibi bodies have stubby limbs, so the whole body does the hitting (squash and stretch, lunge, smear).
ACTION_GRID = ('A sprite sheet: {cols} columns x {rows} rows grid of equal cells, {n} animation frames read left to right, top to bottom. '
               'The SAME character at the SAME size in every cell, feet on the same ground line, but the body MOVES inside its cell: '
               'start in the left third of the cell, leave empty space in front so the lunge can travel forward. '
               'Exaggerated cartoon animation, strong squash and stretch, big readable silhouettes, motion lines and smear frames; '
               'transparent background; no grid lines, no borders, no numbers.')
LEO = ('Leo, the anyLEARN mascot from the reference picture: a soft rounded-square body (the body is the head), two big white eyes '
       'with dark pupils and a white sparkle, pink cheeks, a small smile, oval ears on both sides used as little arms, two round '
       'feet, and an open blue book printed on the belly. Keep his exact shape, face and outline style; only the colour and the '
       'outfit below change.')
REF_NOTE = 'Use the attached picture as the character reference: same character, same proportions, same line style. '

# ------------------------------------------------------------------ the list

FIGHTERS = [
    ('leo', 'Leo Lá', 'classic fresh green body, a small two-leaf sprout on top and a green sweatband; leaf-green energy'),
    ('leo_lua', 'Leo Lửa', 'warm orange body, a red martial-arts headband whose tails flicker like friendly little flames; warm orange fire energy'),
    ('leo_bang', 'Leo Băng', 'light ice-blue body with frosty white ear tips, a white knitted scarf with snowflakes; sparkling ice-crystal energy'),
    ('leo_hoa', 'Leo Hoa', 'pastel pink body, a crown of small daisies and cherry blossoms; swirling petal energy'),
    ('leo_sam', 'Leo Sấm', 'sunny yellow body, a lightning-bolt shaped antenna and aviator goggles pushed up on the forehead; crackling yellow spark energy'),
    ('leo_dem', 'Leo Sao Đêm', 'soft lavender-purple body, a short navy cape sprinkled with stars, a crescent-moon hair clip; twinkling starlight energy'),
    ('leo_cau_vong', 'Leo Cầu Vồng', 'teal body, a flowing rainbow scarf, a tiny fluffy cloud floating above the head; rainbow energy'),
]

FIGHTER_POSES = [
    # (pose, tier, frames, grid, action)
    ('idle', 1, 1, None, 'standing ready in a friendly fighting stance, facing right, small confident smile'),
    ('idle_sheet', 1, 6, (3, 2), 'idle loop facing right: gentle breathing bob up and down, one blink in the middle, ears sway slightly'),
    ('attack_sheet', 1, 6, (3, 2), 'flying body-slam headbutt facing right, the WHOLE body attacks (the arms are tiny, do not rely on them). '
     'Frame 1: squash down low, body flattened wide, eyes determined, back foot planted. '
     'Frame 2: spring forward, body stretched long and tilted 30 degrees forward, both feet off the ground, speed lines behind. '
     'Frame 3: smear frame, body a stretched blur travelling to the right half of the cell, sprout and headband trailing back. '
     'Frame 4: IMPACT at the right edge of the cell, forehead and one ear-fist forward, body squashed flat against an invisible target, '
     'a big jagged starburst of {energy} twice the size of the head. '
     'Frame 5: bounce back to the middle of the cell, body springy, little sparkles. '
     'Frame 6: land back in the start spot, proud smile, ready stance'),
    ('special_sheet', 2, 6, (3, 2), 'book-power blast facing right, the whole body throws it. '
     'Frame 1: crouch deep, body squashed, the blue book on the belly starts to glow. '
     'Frame 2: lean far back like a spring, eyes shut tight, {energy} swirling around the body. '
     'Frame 3: lunge forward 30 degrees, body stretched long, the book on the belly flashes bright. '
     'Frame 4: belly thrust forward, a huge cone of {energy} bursting out of the book to the right edge of the cell, ears thrown back. '
     'Frame 5: recoil, sliding back a little with dust puffs under the feet. '
     'Frame 6: stand tall, wink, small sparkles fading'),
    ('hurt', 2, 1, None, 'hit and knocked back a little, facing right, eyes squeezed shut, small sweat drop, still cute (no injury, no blood)'),
    ('win_sheet', 2, 6, (3, 2), 'victory facing the viewer: hop up with both ears raised, spin, cheer, land with a happy pose'),
    ('ko', 2, 1, None, 'sitting on the ground dizzy, swirly eyes, three little stars circling the head, cute and funny (not hurt)'),
]

# (key, name, region, kind, look)
MONSTERS = [
    ('bo_ngu_gat', 'Bọ Ngủ Gật', 0, 'normal', 'a round sleepy ladybug with a nightcap, half-closed eyes, yawning'),
    ('sau_luoi', 'Sâu Lười', 0, 'normal', 'a chubby lazy green caterpillar lying on a leaf like a hammock'),
    ('oc_cham', 'Ốc Chậm', 0, 'elite', 'a slow snail with a spiral shell shaped like an alarm clock'),
    ('nam_ngai_ngu', 'Nấm Ngại Ngủ', 0, 'boss', 'a big shy mushroom king with a red spotted cap, a tiny crown and a pillow, healing spores around'),
    ('soc_hay_quen', 'Sóc Hay Quên', 1, 'normal', 'a forgetful squirrel with sticky notes stuck on its tail, a confused question-mark look'),
    ('ech_lo_dang', 'Ếch Lơ Đãng', 1, 'normal', 'a dreamy daydreaming frog with big round glasses looking at the sky'),
    ('cu_quen_bai', 'Cú Quên Bài', 1, 'elite', 'a sleepy owl with a messy pile of books on its head, wrapped in a foggy cloud'),
    ('gau_mo_mang', 'Gấu Mơ Màng', 1, 'boss', 'a big fluffy brown bear in pyjamas hugging a giant pillow, swirling wind around it'),
    ('may_xam_lem', 'Mây Xám Lem', 2, 'normal', 'a grumpy little grey rain cloud with a smudge on its face'),
    ('chim_se_bao', 'Chim Sẻ Bão', 2, 'normal', 'a small fluffy sparrow with wild windswept feathers'),
    ('de_cung_dau', 'Dê Cứng Đầu', 2, 'elite', 'a stubborn mountain goat with stone-grey curly horns and rock patches'),
    ('rong_may_mu', 'Rồng Mây Mù', 2, 'boss', 'a long friendly cloud dragon made of puffy fog, sleepy eyes, misty breath'),
    ('muc_nhoe_chu', 'Mực Nhòe Chữ', 3, 'normal', 'a tiny squid that leaves blurry ink smudges, wearing a beret'),
    ('cua_noi_ngang', 'Cua Nói Ngang', 3, 'normal', 'a sideways-walking crab holding a tiny megaphone, cheeky grin'),
    ('ca_noc_phong', 'Cá Nóc Phồng', 3, 'elite', 'a puffer fish puffed up like a balloon with soft spikes, a bandage it can heal with'),
    ('bach_tuoc_roi', 'Bạch Tuộc Rối', 3, 'boss', 'a giant purple octopus tangled in its own arms and question marks, sprays fog-ink'),
    ('doi_pha_le', 'Dơi Pha Lê', 4, 'normal', 'a small bat with shiny crystal wings, upside-down grin'),
    ('than_lan_doi_mau', 'Thằn Lằn Đổi Màu', 4, 'normal', 'a chameleon whose skin shifts through gem colours, curly tail'),
    ('rua_da', 'Rùa Đá', 4, 'elite', 'a sturdy turtle whose shell is a pile of mossy stones, slow and proud'),
    ('khong_lo_pha_le', 'Khổng Lồ Pha Lê', 4, 'boss', 'a big gentle crystal golem with a glowing gem heart and stone armour plates'),
    ('sach_bay', 'Sách Bay', 5, 'normal', 'a mischievous flying book flapping its pages like wings, little fangs made of bookmarks'),
    ('but_chi_cau', 'Bút Chì Cáu', 5, 'normal', 'a grumpy pencil with an eraser hat, scribbling angrily'),
    ('dong_ho_voi', 'Đồng Hồ Vội', 5, 'elite', 'a hurried alarm clock running on two little legs, sweating, gusts of wind from its bells'),
    ('phu_thuy_muc', 'Phù Thủy Mực', 5, 'boss', 'a cute ink witch in a pointy hat made of a fountain-pen nib, swirling ink fog magic'),
    ('ky_nhong_lua', 'Kỳ Nhông Lửa', 6, 'normal', 'a small salamander with a flickering flame tail, playful'),
    ('da_nung_hon', 'Đá Nung Hờn', 6, 'normal', 'a sulking warm lava rock with glowing orange cracks, pouty face'),
    ('phuong_lua', 'Phượng Lửa', 6, 'elite', 'a small fiery phoenix chick with ember feathers, blowing hot wind'),
    ('rong_lua', 'Rồng Lửa', 6, 'boss', 'a chubby red fire dragon with tiny wings, a big belly and a warm smile, healing ember glow'),
    ('bong_sao_lac', 'Bóng Sao Lạc', 7, 'normal', 'a lost little star spirit with a lantern, glowing softly'),
    ('robot_do_so', 'Robot Đố Số', 7, 'normal', 'a boxy toy robot with a number-pad belly and blinking antenna'),
    ('hiep_si_gio', 'Hiệp Sĩ Gió', 7, 'elite', 'a small knight in silver armour with a windmill-shaped shield, cape blowing'),
    ('vua_quen_lang', 'Vua Quên Lãng', 7, 'boss', 'a big grumpy king made of grey stone with a crooked crown and an hourglass sceptre, stone armour'),
]

MONSTER_POSES = [
    ('idle', 1, 1, None, 'standing facing left, ready to fight, mischievous but cute'),
    ('idle_sheet', 2, 4, (2, 2), 'idle loop facing left: bob up and down, blink'),
    ('attack', 2, 1, None, 'attacking facing left: the whole body lunges forward, tilted 30 degrees, stretched long with squash and stretch, speed lines behind, a cartoon impact star in front, playful not scary'),
    ('hurt', 2, 1, None, 'hit facing left, eyes squeezed shut, bouncing back, funny (no injury)'),
    ('ko', 2, 1, None, 'defeated: flat on the ground with swirly eyes and little stars, funny and cute'),
]

FX = [
    ('hit', 1, 'a small white-yellow impact burst with four sparkles, comic style'),
    ('kep', 1, 'two quick impact bursts one after the other, white and light blue streaks'),
    ('chuong', 1, 'a big round green energy palm wave rushing to the right with leaves and sparkles, expanding then fading'),
    ('bao_sao', 1, 'a whirling storm of many golden stars spiralling outward, then scattering'),
    ('tuyet_ky', 1, 'a huge rainbow light beam bursting from an open glowing book, rays, stars and confetti, the biggest effect'),
    ('fog', 2, 'a soft grey-lilac fog cloud rolling in and thinning out'),
    ('wind', 2, 'curved white-blue wind gusts swirling from right to left'),
    ('stone', 2, 'grey stone armour plates closing around like a shield with a shimmer'),
    ('heal', 2, 'soft green plus signs and sparkles rising in a gentle spiral'),
]

REGIONS = [
    'Đồi Cỏ Non: gentle green hills, daisies, a dirt path, fluffy clouds, morning sun',
    'Rừng Lá Thì Thầm: a friendly forest with tall trees, glowing mushrooms, light beams through leaves',
    'Thung Lũng Mây: a valley among floating clouds, rope bridges, distant mountains',
    'Biển Gương: a calm shiny sea and a sandy beach with shells and coral, a mirror-like reflection',
    'Hang Pha Lê: a cave full of glowing pink and blue crystals, soft sparkles',
    'Thư Viện Bay: a magical library with floating books and staircases, warm lamps',
    'Núi Lửa Đố Vui: a cartoon volcano island, warm orange sky, harmless lava rivers, palm trees',
    'Lâu Đài Sao: a starry night castle in the sky with crescent moon, lanterns and stars',
]
BACKGROUNDS = [(f'region_{i}', 1, f'{t}. Wide fighting stage: open flat ground across the lower third where two characters stand left and right, empty middle, no characters.') for i, t in enumerate(REGIONS)] + [
    ('ranked', 1, 'A cheerful quiz arena at dusk: a round stage with a soft spotlight, banners with book symbols (no letters), crowd of blurred shapes, empty fighting floor across the lower third, no characters.'),
    ('friend', 2, 'A cosy schoolyard after class with trees and a big chalkboard (blank), warm afternoon light, empty play area across the lower third, no characters.'),
]

SFX = [
    ('tap', 1, 'soft bubbly UI tap, 0.3 seconds'),
    ('right', 1, 'bright happy correct-answer chime, two rising notes, 0.8 seconds'),
    ('wrong', 1, 'gentle cartoon wrong-answer bonk, soft and not scary, 0.7 seconds'),
    ('hit', 1, 'light cartoon punch whoosh and pop, 0.5 seconds'),
    ('kep', 1, 'two quick cartoon punches pop pop, 0.7 seconds'),
    ('chuong', 1, 'magical energy palm blast: whoosh, swell and sparkling impact, 1.5 seconds'),
    ('bao_sao', 1, 'swirling star storm: twinkling chimes spinning faster and a shimmering burst, 2 seconds'),
    ('tuyet_ky', 1, 'epic but kid-friendly ultimate move: rising choir-like synth, big magical boom, sparkles raining down, 3 seconds'),
    ('hurt', 2, 'cute cartoon ouch squeak, 0.5 seconds'),
    ('ko', 2, 'cartoon knock-out: dizzy slide whistle down and soft thud with birds tweeting, 1.5 seconds'),
    ('win', 1, 'short victory fanfare with bells, cheerful, 2.5 seconds'),
    ('lose', 1, 'short gentle sad trombone, friendly and funny, 2 seconds'),
    ('countdown', 2, 'three soft beeps and a higher go beep, 3 seconds'),
    ('match_found', 1, 'exciting match found: drum roll and a bright ding, 1.2 seconds'),
    ('emote', 2, 'tiny pop bubble, 0.3 seconds'),
    ('fog', 2, 'soft misty whoosh, 1 second'),
    ('wind', 2, 'quick cartoon gust of wind, 1 second'),
    ('stone', 2, 'stone shield clunk with a shimmer, 0.8 seconds'),
    ('heal', 2, 'gentle magical heal sparkle rising, 1 second'),
    ('star_gain', 2, 'twinkle star collected, 0.6 seconds'),
    ('coin', 2, 'coin clink, 0.5 seconds'),
]
MUSIC = [
    ('m_battle', 1, 'Upbeat playful chiptune and orchestra hybrid battle music for a kids quiz game, 140 bpm, bouncy bass, bright synth lead, loopable, not scary, 60 seconds'),
    ('m_boss', 2, 'Exciting boss battle music for a kids game, heroic and a little dramatic but friendly, drums and brass with chiptune lead, loopable, 60 seconds'),
    ('m_lobby', 2, 'Relaxed cheerful lobby music for a kids game, ukulele, marimba and light drums, loopable, 45 seconds'),
]
VOICE = [
    ('v_ready', 1, 'Sẵn sàng chưa? Bắt đầu!'),
    ('v_chuong', 1, 'Chưởng Leo!'),
    ('v_bao_sao', 1, 'Bão sao!'),
    ('v_tuyet_ky', 1, 'Tuyệt kỹ!'),
    ('v_ko', 1, 'Hạ gục!'),
    ('v_win', 1, 'Chiến thắng!'),
    ('v_lose', 1, 'Tiếc quá! Lần sau cố lên nhé!'),
    ('v_perfect', 2, 'Hoàn hảo!'),
    ('v_combo', 2, 'Liên hoàn!'),
]


def items():
    """Every asset as a dict: id (path under /battle without extension), kind, tier, prompt, frames, grid, size, refs, transparent."""
    out = []
    for key, name, look in FIGHTERS:
        energy = look.split(';')[-1].strip()
        for pose, tier, frames, grid, action in FIGHTER_POSES:
            body = f'{LEO} Outfit and colour of "{name}": {look}. Pose: {action.format(energy=energy)}.'
            refs = [LEO_REF] if pose == 'idle' else [LEO_REF, os.path.join(SRC, 'fighters', f'{key}_idle.png')]
            out.append(image(f'fighters/{key}_{pose}', tier, body, frames, grid, refs))
    for key, name, region, kind, look in MONSTERS:
        size = 'a big imposing (still cute) boss' if kind == 'boss' else 'a sturdy elite' if kind == 'elite' else 'a small'
        for pose, tier, frames, grid, action in MONSTER_POSES:
            t = 1 if (pose == 'idle' or (kind == 'boss' and pose in ('attack', 'ko'))) else tier
            body = f'{size} cartoon monster "{name}": {look}. Pose: {action}.'
            refs = [] if pose == 'idle' else [os.path.join(SRC, 'monsters', f'{key}_idle.png')]
            out.append(image(f'monsters/{key}_{pose}', t, body, frames, grid, refs))
    for key, tier, look in FX:
        out.append(image(f'fx/{key}_sheet', tier, f'Visual effect, no character: {look}.', 6, (3, 2), []))
    for key, tier, look in BACKGROUNDS:
        out.append({'id': f'bg/{key}', 'kind': 'image', 'tier': tier, 'frames': 1, 'grid': None, 'refs': [], 'transparent': False,
                    'size': '1024x1536', 'prompt': f'{STYLE} Game background, portrait, no characters: {look}'})
    for key, tier, text in SFX:
        out.append({'id': f'sfx/{key}', 'kind': 'sfx', 'tier': tier, 'prompt': text})
    for key, tier, text in MUSIC:
        out.append({'id': f'music/{key}', 'kind': 'music', 'tier': tier, 'prompt': text})
    for key, tier, text in VOICE:
        out.append({'id': f'voice/{key}', 'kind': 'voice', 'tier': tier, 'prompt': text})
    return out


def image(id_, tier, body, frames, grid, refs):
    cols, rows = grid or (1, 1)
    action = id_.endswith(('_attack_sheet', '_special_sheet'))
    sheet = (ACTION_GRID if action else GRID).format(cols=cols, rows=rows, n=frames) if grid else TRANSPARENT
    size = '1536x1024' if grid and cols > rows else '1024x1024'
    return {'id': id_, 'kind': 'image', 'tier': tier, 'frames': frames, 'grid': grid, 'refs': refs, 'transparent': True,
            'size': size, 'prompt': f'{STYLE} {body} {sheet}'}


def src_path(a):
    if a['kind'] == 'image':
        return os.path.join(SRC, a['id'] + '.png')
    return os.path.join(AUDIO_SRC, a['id'] + '.mp3')


def pick(args):
    out = [a for a in items() if a['tier'] <= args.tier]
    if args.only:
        out = [a for a in out if args.only in a['id']]
    if not args.force:
        out = [a for a in out if not os.path.exists(src_path(a))]
    if args.images:
        out = [a for a in out if a['kind'] == 'image']
    if args.audio:
        out = [a for a in out if a['kind'] != 'image']
    # stills first: the sheets use them as their reference
    out.sort(key=lambda a: (a['kind'] != 'image', a.get('grid') is not None, a['id']))
    return out[: args.limit] if args.limit else out


# ------------------------------------------------------------------ prompts doc

def cmd_prompts(_args):
    lines = ['# Võ đài Leo: prompt ảnh và âm thanh', '',
             'Sinh tự động: `python3 scripts/battle_assets.py prompts` (đừng sửa tay, sửa trong script rồi chạy lại).', '',
             '## Cách dùng', '',
             '- **Tự động, một lệnh**: ghi OPENAI_API_KEY, ELEVENLABS_API_KEY, ELEVENLABS_VOICE_ID vào `assets/battle/.env` (git bỏ qua) rồi chạy `./scripts/battle_assets.sh` (tier 1; `--tier 2` = tất cả, `--audio` / `--images` = một nửa, `--dry-run` = xem chi phí). Script tạo ảnh + âm thanh ElevenLabs, cắt sprite, build, in tình trạng; chạy lại chỉ làm phần còn thiếu.',
             '- **ChatGPT bằng tay**: `python3 scripts/battle_assets.py helper --only fighters` chép từng prompt vào clipboard, bạn dán vào ChatGPT (đính kèm ảnh tham chiếu ghi bên dưới), tải ảnh về, script tự đổi tên và cất vào `assets/battle/src/`. Hoặc tự lưu file đúng tên ở cột "Lưu thành".',
             '- **ElevenLabs bằng tay**: Sound Effects / Music / Text to Speech, dán prompt, tải mp3, lưu đúng tên.',
             '- Xong chạy `python3 scripts/battle_assets.py build`: cắt sheet, xóa nền, nén webp/mp3 vào `anylearn_v2/public/battle/` và cập nhật danh sách cho game. Thiếu file nào game dùng hình vẽ tạm, không lỗi.',
             '- Tier 1 = đủ để game đẹp (nhân vật đứng + sheet đứng/đánh, quái đứng, hiệu ứng chiêu, nền, âm chính). Tier 2 = làm mượt thêm.',
             '- Ảnh sprite: ChatGPT vẽ lưới 3 x 2 (6 khung). Nếu khung lệch cỡ, script vẫn cắt cùng một khung để nhân vật không nhảy; khung nào hỏng thì vẽ lại cả tấm.', '']
    groups = {}
    for a in items():
        groups.setdefault(a['id'].split('/')[0], []).append(a)
    titles = {'fighters': 'Nhân vật (Leo 7 hệ)', 'monsters': 'Quái 8 vùng', 'fx': 'Hiệu ứng chiêu', 'bg': 'Nền', 'sfx': 'Âm thanh (ElevenLabs Sound Effects)',
              'music': 'Nhạc (ElevenLabs Music)', 'voice': 'Lời bình (ElevenLabs Text to Speech, giọng Việt vui, trẻ)'}
    for g, rows in groups.items():
        lines += [f'## {titles.get(g, g)}', '']
        for a in rows:
            save = os.path.relpath(src_path(a), ROOT)
            lines.append(f'### `{a["id"]}` · tier {a["tier"]}')
            meta = [f'Lưu thành `{save}`']
            if a['kind'] == 'image':
                meta.append(f'cỡ {a["size"]}')
                if a['grid']:
                    meta.append(f'lưới {a["grid"][0]} x {a["grid"][1]} = {a["frames"]} khung')
                if a['refs']:
                    meta.append('đính kèm: ' + ', '.join(f'`{os.path.relpath(r, ROOT)}`' for r in a['refs']))
            lines += [' · '.join(meta), '', '```', (REF_NOTE if a.get('refs') else '') + a['prompt'], '```', '']
    os.makedirs(os.path.dirname(PROMPTS_MD), exist_ok=True)
    with open(PROMPTS_MD, 'w', encoding='utf-8') as f:
        f.write('\n'.join(lines))
    print(f'wrote {os.path.relpath(PROMPTS_MD, ROOT)} ({len(items())} assets)')


def cmd_status(args):
    args.force = True
    for tier in (1, 2):
        rows = [a for a in items() if a['tier'] == tier]
        have = [a for a in rows if os.path.exists(src_path(a))]
        print(f'tier {tier}: {len(have)}/{len(rows)} made')
        if args.verbose:
            for a in rows:
                if a not in have:
                    print('  missing', a['id'])


# ------------------------------------------------------------------ APIs

def multipart(fields, files):
    boundary = uuid.uuid4().hex
    body = bytearray()
    for k, v in fields.items():
        body += f'--{boundary}\r\nContent-Disposition: form-data; name="{k}"\r\n\r\n{v}\r\n'.encode()
    for k, path in files:
        with open(path, 'rb') as fh:
            data = fh.read()
        body += f'--{boundary}\r\nContent-Disposition: form-data; name="{k}"; filename="{os.path.basename(path)}"\r\nContent-Type: image/png\r\n\r\n'.encode()
        body += data + b'\r\n'
    body += f'--{boundary}--\r\n'.encode()
    return bytes(body), f'multipart/form-data; boundary={boundary}'


def post(url, headers, data, timeout=300):
    req = urllib.request.Request(url, data=data, headers=headers, method='POST')
    try:
        with urllib.request.urlopen(req, timeout=timeout) as res:
            return res.read()
    except urllib.error.HTTPError as e:
        raise RuntimeError(f'HTTP {e.code}: {e.read()[:400].decode(errors="replace")}')


def gen_image(a, quality):
    key = os.environ['OPENAI_API_KEY']
    base = os.environ.get('OPENAI_BASE_URL', 'https://api.openai.com/v1')
    model = os.environ.get('OPENAI_IMAGE_MODEL', 'gpt-image-1')
    refs = [r for r in a['refs'] if os.path.exists(r)]
    prompt = (REF_NOTE if refs else '') + a['prompt']
    fields = {'model': model, 'prompt': prompt, 'size': a['size'], 'quality': quality, 'n': '1',
              'background': 'transparent' if a['transparent'] else 'opaque', 'output_format': 'png'}
    if refs:
        fields['input_fidelity'] = 'high'
        data, ctype = multipart(fields, [('image[]', r) for r in refs])
        raw = post(f'{base}/images/edits', {'Authorization': f'Bearer {key}', 'Content-Type': ctype}, data)
    else:
        payload = dict(fields, n=1)
        raw = post(f'{base}/images/generations', {'Authorization': f'Bearer {key}', 'Content-Type': 'application/json'}, json.dumps(payload).encode())
    b64 = json.loads(raw)['data'][0]['b64_json']
    path = src_path(a)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'wb') as fh:
        fh.write(base64.b64decode(b64))


def seconds(text):
    m = re.search(r'([\d.]+)\s*seconds?', text)
    return float(m.group(1)) if m else None


def gen_audio(a):
    key = os.environ['ELEVENLABS_API_KEY']
    base = os.environ.get('ELEVENLABS_BASE_URL', 'https://api.elevenlabs.io/v1')
    headers = {'xi-api-key': key, 'Content-Type': 'application/json'}
    if a['kind'] == 'voice':
        voice = os.environ['ELEVENLABS_VOICE_ID']
        model = os.environ.get('ELEVENLABS_MODEL', 'eleven_multilingual_v2')
        body = {'text': a['prompt'], 'model_id': model,
                'voice_settings': {'stability': 0.35, 'similarity_boost': 0.75, 'style': 0.6, 'speed': 1.0}}
        if 'multilingual_v2' not in model:
            body['language_code'] = 'vi'
        raw = post(f'{base}/text-to-speech/{voice}?output_format=mp3_44100_128', headers, json.dumps(body).encode())
    elif a['kind'] == 'music':
        s = seconds(a['prompt']) or 60
        raw = post(f'{base}/music?output_format=mp3_44100_128', headers,
                   json.dumps({'prompt': a['prompt'], 'music_length_ms': int(s * 1000), 'force_instrumental': True}).encode(), timeout=600)
    else:
        s = seconds(a['prompt'])
        body = {'text': a['prompt'], 'prompt_influence': 0.5}
        if s:
            body['duration_seconds'] = min(30, max(0.5, s))
        raw = post(f'{base}/sound-generation?output_format=mp3_44100_128', headers, json.dumps(body).encode())
    path = src_path(a)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, 'wb') as fh:
        fh.write(raw)


PRICE = {'low': (0.011, 0.016), 'medium': (0.042, 0.063), 'high': (0.167, 0.25)}


def cmd_gen(args):
    todo = pick(args)
    imgs = [a for a in todo if a['kind'] == 'image']
    snd = [a for a in todo if a['kind'] != 'image']
    cost = sum(PRICE[args.quality][0 if a['size'] == '1024x1024' else 1] + 0.01 * len(a['refs']) for a in imgs)
    print(f'images: {len(imgs)} (~${cost:.2f} at {args.quality}), sounds: {len(snd)} (ElevenLabs credits, ~{sum(len(a["prompt"]) for a in snd)} characters)')
    if args.dry_run:
        for a in todo:
            print('  ', a['id'])
        return
    if imgs and not os.environ.get('OPENAI_API_KEY'):
        sys.exit('OPENAI_API_KEY is missing (or use --audio / the helper)')
    if snd and not os.environ.get('ELEVENLABS_API_KEY'):
        sys.exit('ELEVENLABS_API_KEY is missing (or use --images)')
    failed = []
    for i, a in enumerate(todo, 1):
        t = time.time()
        try:
            if a['kind'] == 'image':
                gen_image(a, args.quality)
            else:
                gen_audio(a)
            print(f'[{i}/{len(todo)}] {a["id"]} ok ({time.time() - t:.0f}s)')
        except Exception as e:  # noqa: BLE001 keep going, list the failures at the end
            failed.append(a['id'])
            print(f'[{i}/{len(todo)}] {a["id"]} FAILED: {e}')
    if failed:
        print('failed:', ' '.join(failed))
    print('next: python3 scripts/battle_assets.py build')


def copy_clipboard(text):
    for cmd in (['pbcopy'], ['wl-copy'], ['xclip', '-selection', 'clipboard']):
        if shutil.which(cmd[0]):
            subprocess.run(cmd, input=text.encode(), check=False)
            return True
    return False


def cmd_helper(args):
    """The ChatGPT flow: one prompt at a time, waits for the next file in ~/Downloads and files it under the right name."""
    args.images = True
    todo = pick(args)
    downloads = os.path.expanduser(args.downloads)
    print(f'{len(todo)} pictures to draw. Ctrl+C to stop; run again to continue where you left off.')
    for i, a in enumerate(todo, 1):
        prompt = (REF_NOTE if a['refs'] else '') + a['prompt']
        print(f'\n[{i}/{len(todo)}] {a["id"]}  ({a["size"]})')
        for r in a['refs']:
            print('   attach:', os.path.relpath(r, ROOT), '' if os.path.exists(r) else '(not made yet: draw it first)')
        print('   prompt copied to the clipboard' if copy_clipboard(prompt) else prompt)
        before = set(glob.glob(os.path.join(downloads, '*')))
        print(f'   waiting for a new picture in {downloads} ... (press Enter to skip)')
        found = None
        while not found:
            time.sleep(1)
            new = [p for p in set(glob.glob(os.path.join(downloads, '*'))) - before
                   if p.lower().endswith(('.png', '.webp', '.jpg', '.jpeg')) and not p.endswith('.crdownload')]
            if new:
                time.sleep(1)
                found = max(new, key=os.path.getmtime)
        dest = src_path(a)
        os.makedirs(os.path.dirname(dest), exist_ok=True)
        if found.lower().endswith('.png'):
            shutil.move(found, dest)
        else:
            from PIL import Image
            Image.open(found).save(dest)
            os.remove(found)
        print('   saved', os.path.relpath(dest, ROOT))


# ------------------------------------------------------------------ build

def cmd_build(args):
    from PIL import Image
    sys.path.insert(0, os.path.dirname(__file__))
    from farm_assets import clear_background  # same background remover as the farm

    def alpha_box(img):
        return img.getchannel('A').point(lambda v: 255 if v > 8 else 0).getbbox()

    made = 0
    for a in items():
        src = src_path(a)
        if not os.path.exists(src):
            continue
        if a['kind'] != 'image':
            dest = os.path.join(OUT, a['id'] + '.mp3')
            if args.force or not os.path.exists(dest) or os.path.getmtime(dest) < os.path.getmtime(src):
                os.makedirs(os.path.dirname(dest), exist_ok=True)
                shutil.copyfile(src, dest)
                made += 1
            continue
        dest = os.path.join(OUT, a['id'] + '.webp')
        if not args.force and os.path.exists(dest) and os.path.getmtime(dest) >= os.path.getmtime(src):
            continue
        os.makedirs(os.path.dirname(dest), exist_ok=True)
        img = Image.open(src)
        if not a['transparent']:
            img = img.convert('RGB')
            img.thumbnail((1080, 1620), Image.LANCZOS)
            img.save(dest, 'WEBP', quality=78, method=6)
            made += 1
            continue
        img = clear_background(img)
        if a['grid']:
            cols, rows = a['grid']
            cw, ch = img.width // cols, img.height // rows
            cells = [img.crop((c * cw, r * ch, (c + 1) * cw, (r + 1) * ch)) for r in range(rows) for c in range(cols)][: a['frames']]
            boxes = [b for b in (alpha_box(c) for c in cells) if b]
            if not boxes:
                print('  empty sheet', a['id'])
                continue
            box = (min(b[0] for b in boxes), min(b[1] for b in boxes), max(b[2] for b in boxes), max(b[3] for b in boxes))
            frames = [c.crop(box) for c in cells]
            side = max(frames[0].width, frames[0].height)
            size = 256 if a['id'].startswith(('fighters', 'monsters')) else 320
            strip = Image.new('RGBA', (size * len(frames), size), (0, 0, 0, 0))
            for i, f in enumerate(frames):
                square = Image.new('RGBA', (side, side), (0, 0, 0, 0))
                # feet on the bottom line, centred across
                square.paste(f, ((side - f.width) // 2, side - f.height))
                strip.paste(square.resize((size, size), Image.LANCZOS), (i * size, 0))
            strip.save(dest, 'WEBP', quality=82, method=6)
        else:
            box = alpha_box(img)
            if box:
                img = img.crop(box)
            side = max(img.width, img.height)
            square = Image.new('RGBA', (side, side), (0, 0, 0, 0))
            square.paste(img, ((side - img.width) // 2, side - img.height))
            square.resize((384, 384), Image.LANCZOS).save(dest, 'WEBP', quality=82, method=6)
        made += 1
    write_manifest()
    print(f'built {made} files into {os.path.relpath(OUT, ROOT)}')


def write_manifest():
    frames = {a['id']: a['frames'] for a in items() if a['kind'] == 'image'}
    found = {}
    for path in sorted(glob.glob(os.path.join(OUT, '**', '*.*'), recursive=True)):
        rel = os.path.relpath(path, OUT).replace(os.sep, '/')
        key, ext = os.path.splitext(rel)
        if ext in ('.webp', '.mp3'):
            found[key] = frames.get(key, 1)
    body = ',\n'.join(f"  '{k}': {v}" for k, v in found.items())
    with open(MANIFEST_TS, 'w', encoding='utf-8') as f:
        f.write('// Generated by scripts/battle_assets.py build: the battle pictures and sounds that exist in public/battle.\n'
                '// Do not edit by hand; run `python3 scripts/battle_assets.py build` after adding files to assets/battle.\n'
                '// key = path under /battle without the extension, value = frames of a sprite sheet (1 = a still picture or a sound).\n'
                'export const BATTLE_ASSETS: Record<string, number> = {' + (f'\n{body},\n' if found else '') + '}\n')


def main():
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument('command', choices=['prompts', 'status', 'gen', 'helper', 'build'])
    p.add_argument('--tier', type=int, default=2, help='1 = essentials only, 2 = everything (default)')
    p.add_argument('--only', help='only ids containing this text (e.g. fighters, leo_lua, sfx/)')
    p.add_argument('--force', action='store_true', help='remake / rebuild files that already exist')
    p.add_argument('--dry-run', action='store_true')
    p.add_argument('--images', action='store_true')
    p.add_argument('--audio', action='store_true')
    p.add_argument('--limit', type=int)
    p.add_argument('--quality', default='medium', choices=['low', 'medium', 'high'])
    p.add_argument('--downloads', default='~/Downloads')
    p.add_argument('-v', '--verbose', action='store_true')
    args = p.parse_args()
    {'prompts': cmd_prompts, 'status': cmd_status, 'gen': cmd_gen, 'helper': cmd_helper, 'build': cmd_build}[args.command](args)


if __name__ == '__main__':
    main()
