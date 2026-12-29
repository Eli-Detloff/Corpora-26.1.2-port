package corpora.modid;

import corpora.modid.entity.ModEntities;
import corpora.modid.entity.client.model.ModEntityModelLayers;
import corpora.modid.entity.client.render.ShellRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;


/*
* The guest house. Please wipe
* off your shoes before entering.
* */
public class CorporaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //registry
        ModEntityModelLayers.registerModelLayers();
        EntityRenderers.register(ModEntities.SHELL, ShellRenderer::new);
    }
}
