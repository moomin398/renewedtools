from pathlib import Path
import json
import sys

MODID = "renewed_tools"

# 今回追加したID（items 側と同じ）
NEW_IDS = [
    # materials (generated)
    "garnite_shard",
    "endhite_shard",
    "endhite_crystal",

    # garnite tools (handheld)
    "garnite_sword",
    "garnite_pickaxe",
    "garnite_axe",
    "garnite_shovel",
    "garnite_hoe",

    # endhite tools (handheld)
    "endhite_sword",
    "endhite_pickaxe",
    "endhite_axe",
    "endhite_shovel",
    "endhite_hoe",

    # garnite armor icons (generated)
    "garnite_helmet",
    "garnite_chestplate",
    "garnite_leggings",
    "garnite_boots",

    # endhite armor icons (generated)
    "endhite_helmet",
    "endhite_chestplate",
    "endhite_leggings",
    "endhite_boots",
]

TOOL_SUFFIXES = ("_sword", "_pickaxe", "_axe", "_shovel", "_hoe")


def find_project_root(start: Path) -> Path:
    cur = start.resolve()
    for _ in range(8):
        if (cur / "build.gradle").exists() or (cur / "build.gradle.kts").exists() or \
           (cur / "settings.gradle").exists() or (cur / "settings.gradle.kts").exists() or \
           (cur / "gradlew").exists():
            return cur
        cur = cur.parent
    return start.resolve().parent


def write_json(path: Path, data: dict, overwrite: bool):
    path.parent.mkdir(parents=True, exist_ok=True)
    if path.exists() and not overwrite:
        print("skip (exists):", path.as_posix())
        return
    path.write_text(json.dumps(data, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print("wrote:", path.as_posix())


def is_tool(item_id: str) -> bool:
    return item_id.endswith(TOOL_SUFFIXES)


def make_model(item_id: str) -> dict:
    parent = "minecraft:item/handheld" if is_tool(item_id) else "minecraft:item/generated"
    return {
        "parent": parent,
        "textures": {
            "layer0": f"{MODID}:item/{item_id}"
        }
    }


def main(overwrite: bool = False):
    script_dir = Path(__file__).resolve().parent
    root = find_project_root(script_dir)

    out_dir = root / "src" / "main" / "resources" / "assets" / MODID / "models" / "item"

    for item_id in NEW_IDS:
        write_json(out_dir / f"{item_id}.json", make_model(item_id), overwrite=overwrite)

    print("\nDone. Output:", out_dir.as_posix())


if __name__ == "__main__":
    ow = "--overwrite" in sys.argv[1:]
    main(overwrite=ow)
