import json

lang = {}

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
    # write recipe (compress)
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
    # write recipe (decompress)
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
    # write model
    with open(
        f"src\\main\\resources\\assets\\compressed_blocks\\models\\item\\compressed_{item}.json",
        "w",
    ) as f:
        json.dump(
            {
                "parent": "minecraft:item/generated",
                "textures": {"layer0": f"compressed_blocks:item/compressed_{item}"},
            },
            f,
            indent=4,
        )
    # write client item
    with open(
        f"src\\main\\resources\\assets\\compressed_blocks\\items\\compressed_{item}.json",
        "w",
    ) as f:
        json.dump(
            {
                "model": {
                    "type": "minecraft:model",
                    "model": f"compressed_blocks:item/compressed_{item}",
                }
            },
            f,
            indent=4,
        )
    # add entry to lang dict
    readable_name = " ".join(x.capitalize() for x in item.split("_"))
    lang[f"item.compressed_blocks.compressed_{item}"] = f"Compressed {readable_name}"

# write lang dict
with open(
    "src\\main\\resources\\assets\\compressed_blocks\\lang\\en_us.json", "w"
) as f:
    json.dump(lang, f, indent=4)
