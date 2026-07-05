package corpora.modid.datagen;

import corpora.modid.block.ModBlocks;
import corpora.modid.block.custom.ServerBlock;
import corpora.modid.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.renderer.block.dispatch.Variant;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        net.minecraft.resources.Identifier offModel = ModelTemplates.CUBE.createWithSuffix(
                ModBlocks.SERVER_BLOCK,
                "_off",
                new TextureMapping()
                        .put(TextureSlot.NORTH, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_lights_off")))
                        .put(TextureSlot.SOUTH, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_lights_off")))
                        .put(TextureSlot.EAST, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_side")))
                        .put(TextureSlot.WEST, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_side")))
                        .put(TextureSlot.UP, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_top")))
                        .put(TextureSlot.DOWN, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_bottom")))
                        .put(TextureSlot.PARTICLE, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_side"))),
                blockStateModelGenerator.modelOutput
        );

        Identifier onModel = ModelTemplates.CUBE.createWithSuffix(
                ModBlocks.SERVER_BLOCK,
                "_on",
                new TextureMapping()
                        .put(TextureSlot.NORTH, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_lights_on")))
                        .put(TextureSlot.SOUTH, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_lights_on")))
                        .put(TextureSlot.EAST, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_side")))
                        .put(TextureSlot.WEST, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_side")))
                        .put(TextureSlot.UP, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_top")))
                        .put(TextureSlot.DOWN, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_bottom")))
                        .put(TextureSlot.PARTICLE, new Material(Identifier.fromNamespaceAndPath("corpora", "block/server_side"))),
                blockStateModelGenerator.modelOutput
        );

        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(ModBlocks.SERVER_BLOCK)
                        .with(
                                PropertyDispatch.initial(ServerBlock.LIT)
                                        .select(false, BlockModelGenerators.plainVariant(offModel))
                                        .select(true, BlockModelGenerators.plainVariant(onModel))
                        )
        );

        blockStateModelGenerator.registerSimpleItemModel(
                ModBlocks.SERVER_BLOCK,
                offModel
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ModItems.BROKEN_SHELL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHELL_ITEM, ModelTemplates.FLAT_ITEM);
    }
}
