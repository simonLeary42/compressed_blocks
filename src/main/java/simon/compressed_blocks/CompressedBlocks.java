package simon.compressed_blocks;

import java.util.function.Function;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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
      Identifier.fromNamespaceAndPath(CompressedBlocks.MOD_ID, name)
    );
    GenericItem item = itemFactory.apply(settings.setId(itemKey));
    Registry.register(BuiltInRegistries.ITEM, itemKey, item);
    return item;
  }

  public static final Item SUSPICIOUS_SUBSTANCE = register(
    "compressed_dirt",
    Item::new,
    new Item.Properties()
  );

  public static void initialize() {}

  @Override
  public void onInitialize() {
    CompressedBlocks.initialize();
    LOGGER.info("Loaded compressed dirt block.");
  }
}
