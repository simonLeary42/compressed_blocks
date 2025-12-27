import json

for item in [
    "dirt",
    "sand",
    "stone",
    "cobblestone",
    "gravel",
    "andesite",
    "diorite",
    "granite",
    "deepslate",
    "cobbled_deepslate",
    "netherrack",
    "soul_sand",
]:
    with open(
        f"src\\main\\resources\\data\\compressed_blocks\\recipe\\compressed_{item}.json",
        "w",
    ) as f:
        json.dump(
            {
                "type": "minecraft:crafting_shaped",
                "pattern": [
                    "###",
                    "###",
                    "###",
                ],
                "key": {"#": f"minecraft:{item}"},
                "result": {"id": f"compressed_blocks:compressed_{item}", "count": 1},
            },
            f,
            indent=4,
        )
    with open(
        f"src\\main\\resources\\data\\compressed_blocks\\recipe\\compressed_{item}_unpack.json",
        "w",
    ) as f:
        json.dump(
            {
                "type": "minecraft:crafting_shapeless",
                "ingredients": [f"compressed_blocks:compressed_{item}"],
                "result": {"id": f"minecraft:{item}", "count": 9},
            },
            f,
            indent=4,
        )
