package simon.compressed_blocks;

import java.util.function.Function;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CompressedBlocks implements ModInitializer {

  public static final String MOD_ID = "compressed_blocks";
  public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

  public static <GenericItem extends Item> GenericItem register(
    String name,
    Function<Item.Properties, GenericItem> itemFactory,
    Item.Properties settings
  ) {
    ResourceKey<Item> itemKey = ResourceKey.create(
      Registries.ITEM,
      Identifier.fromNamespaceAndPath(MOD_ID, name)
    );
    GenericItem item = itemFactory.apply(settings.setId(itemKey));
    Registry.register(BuiltInRegistries.ITEM, itemKey, item);
    return item;
  }

  private static String[] ITEMS = {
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
  };

  public static void initialize() {
    for (String item_name : ITEMS) {
      Item item = register(
        String.format("compressed_%s", item_name),
        Item::new,
        new Item.Properties()
      );
      // add to creative inventory
      CreativeModeTabEvents.modifyOutputEvent(
        CreativeModeTabs.SPAWN_EGGS
      ).register(itemGroup -> itemGroup.accept(item));
    }
  }

  @Override
  public void onInitialize() {
    initialize();
    LOGGER.info("registered compressed block items.");
  }
}
