package corpora.modid.creativemodetab;

import corpora.modid.Corpora;
import corpora.modid.block.ModBlocks;
import corpora.modid.item.ModItems;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/*
 * Credit to https://www.youtube.com/@ModdingByKaupenjoe
 * */
public class ModCreativeModeTabs {

    public static final CreativeModeTab CORPORA_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "corpora_item_tab"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.BROKEN_SHELL))
                    .title(Component.translatable("creative.corpora.corpora_item_tab"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.BROKEN_SHELL);
                        output.accept(ModBlocks.SERVER_BLOCK);
                        output.accept(ModItems.SHELL_ITEM);
                    })


                    .build());


    public static void registerModCreativeModeTabs() {
        Corpora.LOGGER.info("Registering Creative Mode Tabs for " + Corpora.MOD_ID);
    }
}
