package corpora.modid;

import corpora.modid.entity.ModEntities;
import corpora.modid.entity.client.model.ModEntityModelLayers;
import corpora.modid.entity.client.render.ShellRenderer;
import corpora.modid.gui.ShellGui;
import corpora.modid.gui.ShellGuiNew;
import corpora.modid.networking.custom.ShellScreenS2CPacket;
import corpora.modid.util.dataTypes.ShellDataComponent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;

import java.util.List;

public class CorporaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        //registry
        ModEntityModelLayers.registerModelLayers();
        EntityRenderers.register(ModEntities.SHELL, ShellRenderer::new);


        //packets
        ClientPlayNetworking.registerGlobalReceiver(ShellScreenS2CPacket.ID,
                (payload, context) -> {


                    List<ShellDataComponent> shells = payload.shells();

                    BlockPos serverPos = payload.serverPos();

                    if (shells.isEmpty()) {
                        Component message = Component.literal("Shell list empty").withStyle(ChatFormatting.DARK_RED);
                        context.player().sendSystemMessage(message);
                        return;
                    }
                    context.client().setScreen(new ShellGuiNew(shells, context.player(), serverPos));

                });
    }
}
