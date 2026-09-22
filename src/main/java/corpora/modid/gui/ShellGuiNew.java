package corpora.modid.gui;

import corpora.modid.Corpora;
import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.networking.custom.SelectShellC2SPayload;
import corpora.modid.util.XpCostCalculator;
import corpora.modid.util.config.ConfigManager;
import corpora.modid.util.dataTypes.ShellDataComponent;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.Arrays;
import java.util.List;



/*
 * The gui used to select which shell.
 * just good enough to stay :)
 * */

public class ShellGuiNew extends Screen {

    private final List<ShellDataComponent> shells;
    private final Player player;
    private final BlockPos serverPos;

    public ShellGuiNew(List<ShellDataComponent> shells, Player player, BlockPos serverPos) {
        super(Component.literal("Shells"));
        this.shells = shells;
        this.player = player;
        this.serverPos = serverPos;
    }


    private static final Identifier IMAGE_0 = Identifier.parse("corpora:textures/screens/radarx2.png");
    private static final Identifier IMAGE_1 = Identifier.parse("corpora:textures/screens/marker.png");

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        int w = graphics.guiWidth();
        int h = graphics.guiHeight();
        Level world = null;
        double x = 0;
        double y = 0;
        double z = 0;
        Player entity = Minecraft.getInstance().player;
        if (entity != null) {
            world = entity.level();
            x = entity.getX();
            y = entity.getY();
            z = entity.getZ();
        }
        graphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_0, w / 2 + -100, h / 2 + -101, 0, 0, 200, 200, 200, 200);

        for (int i = 0; i < shells.size(); i++) {
            ShellDataComponent shell = shells.get(i);
            BlockPos relative = new BlockPos(shell.pos().getX() - serverPos.getX(),0, shell.pos().getZ() - serverPos.getZ());
            int[] scaledPos = new int[]{relative.getX() / ConfigManager.getConfig().serverBlockMaxRange, relative.getZ() /ConfigManager.getConfig().serverBlockMaxRange};

            Corpora.LOGGER.info(Arrays.toString(scaledPos)); //debugging log
            graphics.blit(RenderPipelines.GUI_TEXTURED, IMAGE_1, (w / 2) + (100 * scaledPos[0]), (h / 2) + (100 * scaledPos[1]), 0, 0, 8, 8, 8, 8);

        }




        super.extractRenderState(graphics, mouseX, mouseY, a);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {

        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();

        if (button != 0) {
            return super.mouseClicked(event, doubleClick);
        }


        return super.mouseClicked(event, doubleClick);
    }

    private void confirmSelection(ShellDataComponent selected) {
        int distance = (int) Math.sqrt(selected.pos().distSqr(new Vec3i((int) player.position().x, (int)player.position().y, (int)player.position().z)));
        int cost = XpCostCalculator.FindCost(distance);

        ClientPlayNetworking.send(
                new SelectShellC2SPayload(selected.uuid(),cost)
        );

        onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}