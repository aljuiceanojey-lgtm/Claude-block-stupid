import os, random, struct, zlib

SIZE = 32
random.seed(7)

def grid(n):
    return [[random.random() for _ in range(n)] for _ in range(n)]

layers = [(grid(4), 4, 0.65), (grid(8), 8, 0.35)]

def noise(x, y):
    total = 0
    for g, n, weight in layers:
        fx, fy = x * n / SIZE, y * n / SIZE
        x0, y0 = int(fx), int(fy)
        tx, ty = fx - x0, fy - y0
        a = g[y0 % n][x0 % n] * (1 - tx) + g[y0 % n][(x0 + 1) % n] * tx
        b = g[(y0 + 1) % n][x0 % n] * (1 - tx) + g[(y0 + 1) % n][(x0 + 1) % n] * tx
        total += (a * (1 - ty) + b * ty) * weight
    return total

raw = b""
for y in range(SIZE):
    raw += b"\x00"
    for x in range(SIZE):
        v = noise(x, y)
        shade = int(225 + 30 * v)
        alpha = int(70 + 150 * v)
        raw += bytes((shade, shade, 255, alpha))

def chunk(kind, data):
    return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data))

folder = "src/main/resources/assets/cloudmod/textures/block"
os.makedirs(folder, exist_ok=True)
with open(folder + "/cloud.png", "wb") as f:
    f.write(b"\x89PNG\r\n\x1a\n"
            + chunk(b"IHDR", struct.pack(">IIBBBBB", SIZE, SIZE, 8, 6, 0, 0, 0))
            + chunk(b"IDAT", zlib.compress(raw))
            + chunk(b"IEND", b""))
