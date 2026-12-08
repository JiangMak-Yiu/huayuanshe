#!/usr/bin/env bash
# 复现本仓库的复原产物：需要一个 apk 样本、jadx、apktool 2.11+
# 用法: ./tools/decompile.sh /path/to/app.apk
set -euo pipefail

APK="${1:?用法: $0 /path/to/app.apk}"
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
WORK="${WORK:-$ROOT/.work}"

command -v jadx >/dev/null 2>&1 || { echo "缺少 jadx（需在 PATH 里）"; exit 1; }
APKTOOL="${APKTOOL_JAR:-$ROOT/tools/apktool.jar}"
[ -f "$APKTOOL" ] || { echo "缺少 apktool jar，设 APKTOOL_JAR 或放到 tools/apktool.jar"; exit 1; }

rm -rf "$WORK" && mkdir -p "$WORK"/{java,apktool,unzip}

echo "==> 解包"
unzip -q "$APK" -d "$WORK/unzip"

echo "==> jadx 反编译 dex"
for d in "$WORK"/unzip/classes*.dex; do
  jadx -d "$WORK/java" --show-bad-code --no-res "$d"
done

echo "==> apktool 解码资源与清单（跳过 smali）"
java -jar "$APKTOOL" d -s -f -o "$WORK/apktool" "$APK"

echo "==> 覆盖 app/src/main"
rm -rf "$ROOT/app/src/main/java/com/huayuanshe/app"
mkdir -p "$ROOT/app/src/main/java/com/huayuanshe"
cp -r "$WORK"/java/sources/com/huayuanshe/app "$ROOT/app/src/main/java/com/huayuanshe/"
cp "$WORK/apktool/AndroidManifest.xml" "$ROOT/app/src/main/"
rm -rf "$ROOT/app/src/main/res" "$ROOT/app/src/main/assets"
cp -r "$WORK/apktool/res" "$ROOT/app/src/main/res"
cp -r "$WORK/unzip/assets" "$ROOT/app/src/main/assets"
cp "$WORK/apktool/apktool.yml" "$ROOT/tools/apktool.yml"

echo "==> 完成。产物在 $ROOT/app/src/main"
