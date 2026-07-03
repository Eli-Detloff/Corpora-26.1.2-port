package corpora.modid.entity.client.render;

import corpora.modid.Corpora;
import corpora.modid.entity.client.model.ShellModel;
import corpora.modid.entity.custom.ShellEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class ShellRenderer extends MobRenderer<ShellEntity, LivingEntityRenderState, ShellModel> {

    private static final Identifier TEXTURE_LOCATION = Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "textures/entity/robot.png");

    public ShellRenderer(EntityRendererProvider.Context context) {
        super(context, new ShellModel(context.bakeLayer(ShellModel.LAYER_LOCATION)), 0.6f);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return null;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return null;
    }
}