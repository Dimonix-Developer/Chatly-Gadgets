package dev.dimonix.chatlygadgets;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class GadgetRegistry {
    private GadgetRegistry() {}

    public static final Block SMART_SPEAKER = block("smart_speaker", "block.note_block");
    public static final Block SMARTPHONE = block("smartphone", "block.iron_block");
    public static final Block DESKTOP_PC = block("desktop_pc", "block.observer");
    public static final Block SMART_TV = block("smart_tv", "block.black_concrete");
    public static final Block SECURITY_CAMERA = block("security_camera", "block.dispenser");
    public static final Block SMART_LAMP = block("smart_lamp", "block.redstone_lamp");

    public static final ItemGroup ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(SMART_SPEAKER))
            .displayName(Text.translatable("itemGroup.chatly_gadgets"))
            .entries((context, entries) -> {
                entries.add(SMART_SPEAKER);
                entries.add(SMARTPHONE);
                entries.add(DESKTOP_PC);
                entries.add(SMART_TV);
                entries.add(SECURITY_CAMERA);
                entries.add(SMART_LAMP);
            })
            .build();

    private static Block block(String name, String texture) {
        Block block = new Block(AbstractBlock.Settings.create().strength(2.0f));
        Registry.register(Registries.BLOCK, id(name), block);
        Registry.register(Registries.ITEM, id(name), new BlockItem(block, new Item.Settings()));
        return block;
    }

    private static Identifier id(String path) {
        return new Identifier(ChatlyGadgets.MOD_ID, path);
    }

    public static void register() {
        Registry.register(Registries.ITEM_GROUP, id("gadgets"), ITEM_GROUP);
        ChatlyGadgets.LOGGER.info("Registered Chatly Gadgets creative tab and six gadget blocks.");
    }
}
