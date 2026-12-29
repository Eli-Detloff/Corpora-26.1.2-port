package corpora.modid.entity.client.model;

import corpora.modid.Corpora;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

/*
* Fun requirment for models. Pretty by the books.
* */
public class ModEntityModelLayers {
    public static final ModelLayerLocation SHELL_LAYER = createMain("shell_layer");

    private static ModelLayerLocation createMain(String name) {
        return new ModelLayerLocation(Identifier.fromNamespaceAndPath(Corpora.MOD_ID, name), "main");
    }

    public static void registerModelLayers() {
        ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.SHELL_LAYER, ShellModel::createBodyLayer);
    }
}
