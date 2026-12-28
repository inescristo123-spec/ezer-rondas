from pathlib import Path
from PIL import Image, ImageChops, ImageStat

ROOT = Path("android/app/src/main/res")
for path in ROOT.glob("mipmap-*/ic_launcher_foreground.png"):
    image = Image.open(path).convert("RGBA")
    width, height = image.size
    alpha = image.getchannel("A")
    if alpha.getextrema()[0] == 0:
        bbox = alpha.getbbox()
    else:
        rgb = image.convert("RGB")
        corners = [rgb.getpixel((x, y)) for x, y in ((0, 0), (width-1, 0), (0, height-1), (width-1, height-1))]
        background = tuple(round(sum(c[i] for c in corners) / len(corners)) for i in range(3))
        bg = Image.new("RGB", rgb.size, background)
        diff = ImageChops.difference(rgb, bg).convert("L").point(lambda p: 255 if p > 24 else 0)
        bbox = diff.getbbox()
    if not bbox:
        continue
    logo = image.crop(bbox)
    max_side = int(min(width, height) * 0.66)
    scale = min(max_side / logo.width, max_side / logo.height)
    size = (max(1, round(logo.width * scale)), max(1, round(logo.height * scale)))
    logo = logo.resize(size, Image.Resampling.LANCZOS)
    canvas = Image.new("RGBA", (width, height), (0, 0, 0, 0))
    canvas.alpha_composite(logo, ((width-size[0]) // 2, (height-size[1]) // 2))
    canvas.save(path)
    print(f"Centered EZER launcher foreground: {path}")
