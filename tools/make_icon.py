"""Draws the 504x504 mod icon: EnderNoch's Minecraft skin face the way Chat Heads draws a head in chat,
on a flat colour. Chat Heads (dzwdz/chat_heads, renderChatHead) draws:
  1. the shadow: the face and then the hat layer again, one head pixel right and down, at 25% brightness;
  2. the face (head front, 8x8 at 8,8 of the skin);
  3. the hat layer (40,8) scaled up around the face's centre by 1 + 3Dness / 4 (3Dness 30% here), so it
     stands out over the face like the 3D hat in the game.

Run with PIL: python3 tools/make_icon.py [path to skin.png]
"""
import sys
from pathlib import Path

from PIL import Image

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "src/main/resources/assets/endernoch-mods/icon.png"
SKIN = Path.home() / "Prywatne Projekty/MC/Skin AI Builders/skin slim.png"

SIZE = 504
# The background of the official Minecraft Launcher icon on Windows (Microsoft Store), #52A535,
# read from minecraft.wiki/images/Minecraft_Launcher_MS_Icon.svg.
BACKGROUND = (82, 165, 53, 255)
PIXEL = 40  # one skin pixel of the face, in icon pixels
HAT_PIXEL = 43  # 40 * (1 + 0.30 / 4) = 43: the hat layer, a whole number so every pixel is the same size


def darker(image):
    """Chat Heads' shadow: the texture at 25% brightness, alpha kept."""
    r, g, b, a = image.split()
    return Image.merge("RGBA", [c.point(lambda v: v // 4) for c in (r, g, b)] + [a])


def main():
    skin = Image.open(sys.argv[1] if len(sys.argv) > 1 else SKIN).convert("RGBA")
    face = skin.crop((8, 8, 16, 16)).resize((8 * PIXEL, 8 * PIXEL), Image.NEAREST)
    hat = skin.crop((40, 8, 48, 16)).resize((8 * HAT_PIXEL, 8 * HAT_PIXEL), Image.NEAREST)

    # Hat overhang 12 on each side, shadow 40 to the bottom right: 12 + 320 + 12 + 40 = 384, centred.
    overhang = (hat.width - face.width) // 2
    extent = face.width + 2 * overhang + PIXEL
    x = y = (SIZE - extent) // 2 + overhang

    head = Image.new("RGBA", (SIZE, SIZE), (0, 0, 0, 0))
    for offset, darken in ((PIXEL, True), (0, False)):
        f, h = (darker(face), darker(hat)) if darken else (face, hat)
        head.alpha_composite(f, (x + offset, y + offset))
        head.alpha_composite(h, (x + offset - overhang, y + offset - overhang))
    # Centre what is drawn (head, hat and shadow together, like the game centres text with its shadow):
    # the hat sticks out at the top and sides only, so the box is not the same on every side.
    head = head.crop(head.getbbox())
    im = Image.new("RGBA", (SIZE, SIZE), BACKGROUND)
    im.alpha_composite(head, ((SIZE - head.width) // 2, (SIZE - head.height) // 2))
    OUT.parent.mkdir(parents=True, exist_ok=True)
    im.save(OUT)


main()
