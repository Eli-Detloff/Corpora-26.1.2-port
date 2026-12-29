package corpora.modid.entity.client.render;

import corpora.modid.Corpora;
import corpora.modid.entity.client.model.ModEntityModelLayers;
import corpora.modid.entity.client.model.ShellModel;
import corpora.modid.entity.custom.ShellEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

/*
* Renders things.
* */
public class ShellRenderer extends MobRenderer<ShellEntity, ShellEntityRenderState, ShellModel> {

    private static final Identifier TEXTURE_LOCATION = Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "textures/entity/shell/doll.png");

    public ShellRenderer(EntityRendererProvider.Context context) {
        super(context, new ShellModel(context.bakeLayer(ModEntityModelLayers.SHELL_LAYER)), 0.6f);
    }

    @Override
    public ShellEntityRenderState createRenderState() {
        return new ShellEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(ShellEntityRenderState state) {
        return TEXTURE_LOCATION;
    }
}