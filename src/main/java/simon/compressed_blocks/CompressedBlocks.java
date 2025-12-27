package simon.compressed_blocks;

import net.fabricmc.api.ModInitializer;
// import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
// import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
// import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
// import net.minecraft.block.Block;
// import net.minecraft.block.Blocks;
// import net.minecraft.item.BlockItem;
// import net.minecraft.item.Item;
// import net.minecraft.item.ItemGroups;
// import net.minecraft.registry.Registries;
// import net.minecraft.registry.Registry;
// import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CompressedBlocks implements ModInitializer {
	public static final String MOD_ID = "compressed_blocks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	// public static final Identifier COMPRESSED_DIRT_ID = new Identifier(MOD_ID,
	// "compressed_dirt");
	// public static final Block COMPRESSED_DIRT = new
	// Block(FabricBlockSettings.copyOf(Blocks.DIRT).strength(2.0f));
	// public static final Item COMPRESSED_DIRT_ITEM = new
	// BlockItem(COMPRESSED_DIRT, new FabricItemSettings());

	// @Override
	// public void onInitialize() {
	// registerBlocksAndItems();
	// addToItemGroups();
	// LOGGER.info("Loaded compressed dirt block.");
	// }

	// private void registerBlocksAndItems() {
	// Registry.register(Registries.BLOCK, COMPRESSED_DIRT_ID, COMPRESSED_DIRT);
	// Registry.register(Registries.ITEM, COMPRESSED_DIRT_ID, COMPRESSED_DIRT_ITEM);
	// }

	// private void addToItemGroups() {
	// ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries ->
	// entries.add(COMPRESSED_DIRT));
	// ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS)
	// .register(entries -> entries.add(COMPRESSED_DIRT));
	// }

	@Override
	public void onInitialize() {
		LOGGER.info("Loaded compressed dirt block.");
	}
}
