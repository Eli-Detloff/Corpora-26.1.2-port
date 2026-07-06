package corpora.modid.block;

import corpora.modid.Corpora;
import corpora.modid.block.custom.ServerBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

/*
 * Credit to https://www.youtube.com/@ModdingByKaupenjoe
 * */


public class ModBlocks {

    public static final Block SERVER_BLOCK = registerBlock("server_block",
            properties -> new ServerBlock(properties
                    .strength(4f)
                    .lightLevel(state -> state.getValue(ServerBlock.LIT) ? 10 : 0)
            ));

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Corpora.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Corpora.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Corpora.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Corpora.MOD_ID, name)))));
    }


    public static void registerModBlocks() {
        Corpora.LOGGER.info("Registering Mod Blocks for " + Corpora.MOD_ID);
    }
}
