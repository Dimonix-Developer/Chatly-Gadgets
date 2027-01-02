package dev.dimonix.chatlygadgets;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class GadgetRegistry {
    private GadgetRegistry() {}

    public static final Block SMART_SPEAKER = registerBlock("smart_speaker");
    public static final Block SMARTPHONE = registerBlock("smartphone");
    public static final Block TABLET = registerBlock("tablet");
    public static final Block DESKTOP_PC = registerBlock("desktop_pc");
    public static final Block LAPTOP = registerBlock("laptop");
    public static final Block SMART_TV = registerBlock("smart_tv");
    public static final Block SECURITY_CAMERA = registerBlock("security_camera");
    public static final Block SMART_LAMP = registerBlock("smart_lamp");

    private static final ResourceKey<CreativeModeTab> TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), id("gadgets"));

    private static final CreativeModeTab ITEM_GROUP = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(SMART_SPEAKER))
            .title(Component.translatable("creativeTab.chatly_gadgets"))
            .displayItems((parameters, entries) -> {
                // Gadgets remain available in creative inventory regardless of interaction settings.
                entries.accept(SMART_SPEAKER);
                entries.accept(SMARTPHONE);
                entries.accept(TABLET);
                entries.accept(DESKTOP_PC);
                entries.accept(LAPTOP);
                entries.accept(SMART_TV);
                entries.accept(SECURITY_CAMERA);
                entries.accept(SMART_LAMP);
            })
            .build();

    private static Block registerBlock(String name) {
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id(name));
        Block block = new GadgetBlock(BlockBehaviour.Properties.of().strength(2.0f).setId(blockKey));
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id(name));
        if (name.equals("smartphone") || name.equals("tablet")) {
            // Handheld devices are usable items, not placeable blocks.
            Registry.register(BuiltInRegistries.ITEM, itemKey, new Item(new Item.Properties().setId(itemKey)));
        } else {
            Registry.register(BuiltInRegistries.ITEM, itemKey, new net.minecraft.world.item.BlockItem(
                    block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));
        }
        return block;
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ChatlyGadgets.MOD_ID, path);
    }

    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_KEY, ITEM_GROUP);
        ChatlyGadgets.LOGGER.info("Registered Chatly Gadgets creative tab and eight items.");
    }
}
