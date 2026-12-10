from PIL import Image, ImageDraw, ImageFont

W, H = 1024, 500
BG = (13, 13, 13)
WHITE = (255, 255, 255)
GREY = (184, 184, 184)
DIM = (142, 142, 142)
YELLOW = (243, 208, 139)

img = Image.new("RGB", (W, H), BG)
d = ImageDraw.Draw(img)

icon = Image.open("/home/user/Doubao/chats/38456277170402306/store-myapp/icon-512.png").convert("RGBA")
isize = 200
icon = icon.resize((isize, isize), Image.LANCZOS)
ix, iy = 96, (H - isize) // 2
d.rounded_rectangle([ix - 10, iy - 10, ix + isize + 10, iy + isize + 10], radius=54, fill=(23, 23, 23))
img.paste(icon, (ix, iy), icon)

f_title = ImageFont.truetype("/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc", 92)
f_sub = ImageFont.truetype("/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc", 31)
f_small = ImageFont.truetype("/usr/share/fonts/opentype/noto/NotoSansCJK-Light.ttc", 25)

tx = ix + isize + 68
d.text((tx, 150), "PEW", font=f_title, fill=WHITE)
d.rectangle([tx + 4, 262, tx + 108, 268], fill=YELLOW)
d.text((tx, 292), "簡潔記事 · 支付 / 執行 / 工作", font=f_sub, fill=GREY)
d.text((tx, 344), "突出首要 · 資料留存本機 · 離線可用", font=f_small, fill=DIM)

img.save("/home/user/Doubao/chats/38456277170402306/store-myapp/apkpure/banner-1024x500.png", "PNG")
print("saved", img.size)
