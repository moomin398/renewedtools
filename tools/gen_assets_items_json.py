from pathlib import Path
import json
import sys

MODID = "renewed_tools"

# 今回追加したアイテムID一覧（必要に応じて増減OK）
NEW_IDS = [
    # ores (block model)
    "garnite_ore",
    "endhite_ore",

    # materials (item model)
    "garnite_shard",
    "endhite_shard",
    "endhite_crystal",

    # garnite tools
    "garnite_sword",
    "garnite_pickaxe",
    "garnite_axe",
    "garnite_shovel",
    "garnite_hoe",

    # endhite tools
    "endhite_sword",
    "endhite_pickaxe",
    "endhite_axe",
    "endhite_shovel",
    "endhite_hoe",

    # garnite armor
    "garnite_helmet",
    "garnite_chestplate",
    "garnite_leggings",
    "garnite_boots",

    # endhite armor
    "endhite_helmet",
    "endhite_chestplate",
    "endhite_leggings",
    "endhite_boots",
]


def find_project_root(start: Path) -> Path:
    """
    tools/ 配下から実行する前提で、プロジェクトルートを自動検出する。
    (build.gradle / settings.gradle / gradlew のどれかがある階層を root とみなす)
    """
    cur = start.resolve()
    for _ in range(8):  # 深すぎる探索防止
        if (cur / "build.gradle").exists() or (cur / "build.gradle.kts").exists() or (cur / "settings.gradle").exists() or (cur / "settings.gradle.kts").exists() or (cur / "gradlew").exists():
            return cur
        cur = cur.parent
    # 見つからなければ tools の1つ上を root 扱い
    return start.resolve().parent


def write_json(path: Path, data: dict, overwrite: bool):
    path.parent.mkdir(parents=True, exist_ok=True)
    if path.exists() and not overwrite:
        print("skip (exists):", path.as_posix())
        return
    path.write_text(json.dumps(data, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print("wrote:", path.as_posix())


def make_item_def(item_id: str) -> dict:
    kind = "block" if item_id.endswith("_ore") else "item"
    return {
        "model": {
            "type": "minecraft:model",
            "model": f"{MODID}:{kind}/{item_id}"
        }
    }


def main(overwrite: bool = False):
    # このファイルが tools/ に置かれている前提
    script_dir = Path(__file__).resolve().parent
    root = find_project_root(script_dir)

    out_dir = root / "src" / "main" / "resources" / "assets" / MODID / "items"
    for item_id in NEW_IDS:
        write_json(out_dir / f"{item_id}.json", make_item_def(item_id), overwrite=overwrite)

    print("\nDone. Output:", out_dir.as_posix())


if __name__ == "__main__":
    ow = "--overwrite" in sys.argv[1:]
    main(overwrite=ow)
