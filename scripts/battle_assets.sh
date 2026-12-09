#!/usr/bin/env bash
# Võ đài Leo: one command makes every picture (OpenAI) and every sound (ElevenLabs),
# then cuts the sprite sheets and writes anylearn_v2/public/battle + assetManifest.ts.
#
#   ./scripts/battle_assets.sh              # tier 1 (essentials), images + sounds, then build
#   ./scripts/battle_assets.sh --tier 2     # everything
#   ./scripts/battle_assets.sh --audio      # sounds only (or --images)
#   ./scripts/battle_assets.sh --only sfx/  # one group; --force remakes existing files
#   ./scripts/battle_assets.sh --dry-run    # list what would be made and the cost
#
# Keys: put them in assets/battle/.env or .env at the repo root (both are git-ignored):
#   OPENAI_API_KEY=sk-...
#   ELEVENLABS_API_KEY=...
#   ELEVENLABS_VOICE_ID=...        # voice for Leo's lines
# A missing key skips that half instead of stopping. Files already made are skipped,
# so running it again only fills the gaps (e.g. after a failure or a new item).
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$ROOT"

for f in .env assets/battle/.env; do
  if [[ -f "$f" ]]; then
    set -a
    # shellcheck disable=SC1090
    source "$f"
    set +a
  fi
done

PY="${PYTHON:-python3}"
if ! "$PY" -c 'import PIL, numpy' 2>/dev/null; then
  echo "Installing pillow + numpy for the sprite cutter..."
  "$PY" -m pip install --quiet --user pillow numpy
fi

args=("$@")
has() { local x; for x in "${args[@]+"${args[@]}"}"; do [[ "$x" == "$1" ]] && return 0; done; return 1; }

has --tier || args+=(--tier 1)

want_img=1; want_snd=1
has --audio && ! has --images && want_img=0
has --images && ! has --audio && want_snd=0

if [[ $want_img == 1 && -z "${OPENAI_API_KEY:-}" ]]; then
  echo "! OPENAI_API_KEY missing: skipping pictures (or use: python3 scripts/battle_assets.py helper)"
  want_img=0
fi
if [[ $want_snd == 1 && -z "${ELEVENLABS_API_KEY:-}" ]]; then
  echo "! ELEVENLABS_API_KEY missing: skipping sounds"
  want_snd=0
fi
if [[ $want_snd == 1 && -z "${ELEVENLABS_VOICE_ID:-}" ]]; then
  echo "! ELEVENLABS_VOICE_ID missing: Leo's voice lines will fail, sound effects and music still run"
fi

# Drop --images/--audio from the pass-through; the wrapper decides from the keys.
pass=()
for x in "${args[@]}"; do [[ "$x" == --images || "$x" == --audio ]] || pass+=("$x"); done

if has --dry-run; then
  "$PY" scripts/battle_assets.py gen "${pass[@]}"
  exit 0
fi

if [[ $want_img == 1 && $want_snd == 1 ]]; then
  "$PY" scripts/battle_assets.py gen "${pass[@]}"
elif [[ $want_img == 1 ]]; then
  "$PY" scripts/battle_assets.py gen --images "${pass[@]}"
elif [[ $want_snd == 1 ]]; then
  "$PY" scripts/battle_assets.py gen --audio "${pass[@]}"
else
  echo "No key set, nothing to generate. Building whatever is already in assets/battle."
fi

build=()
has --force && build+=(--force)
"$PY" scripts/battle_assets.py build "${build[@]+"${build[@]}"}"
"$PY" scripts/battle_assets.py status
echo
echo "Done. Check the pictures in anylearn_v2/public/battle, then commit assets/battle + public/battle + assetManifest.ts."
