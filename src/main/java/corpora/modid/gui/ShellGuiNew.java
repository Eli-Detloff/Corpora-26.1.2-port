package corpora.modid.gui;

import corpora.modid.networking.custom.SelectShellC2SPayload;
import corpora.modid.util.config.ConfigManager;
import corpora.modid.util.dataTypes.ShellDataComponent;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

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


    private static final Identifier Radarx2 = Identifier.parse("corpora:textures/screens/radarx2.png");
    private static final Identifier PlayerMarker = Identifier.parse("corpora:textures/screens/player.png");


    @Override
    protected void init() {
        super.init();


    }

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
        graphics.blit(RenderPipelines.GUI_TEXTURED, Radarx2, w / 2 + -100, h / 2 + -101, 0, 0, 200, 200, 200, 200);

        //player marker
        BlockPos relativeP = new BlockPos((int) (player.position().x - serverPos.getX()), 0, (int) (player.position().z - serverPos.getZ()));
        float[] scaledPosP = new float[]{(float) relativeP.getX() / ConfigManager.getConfig().serverBlockMaxRange, (float) relativeP.getZ() / ConfigManager.getConfig().serverBlockMaxRange};

        int[] PosPixelP = new int[]{
                (int) ((w / 2) + (100 * scaledPosP[0])),
                (int) ((h / 2) + (100 * scaledPosP[1]))
        };
        graphics.blit(RenderPipelines.GUI_TEXTURED, PlayerMarker, PosPixelP[0], PosPixelP[1], 0, 0, 8, 8, 8, 8);



        //make marker for players
        for (ShellDataComponent shell : shells) {
            BlockPos relative = new BlockPos(shell.pos().getX() - serverPos.getX(), 0, shell.pos().getZ() - serverPos.getZ());
            float[] scaledPos = new float[]{(float) relative.getX() / ConfigManager.getConfig().serverBlockMaxRange, (float) relative.getZ() / ConfigManager.getConfig().serverBlockMaxRange};

            int[] PosPixel = new int[]{
                    (int) ((w / 2) + (100 * scaledPos[0])),
                    (int) ((h / 2) + (100 * scaledPos[1]))
            };

            ShellWidget shellWidget = new ShellWidget(PosPixel[0], PosPixel[1], 8, 8, shell, player, this);
            this.addRenderableWidget(shellWidget);
        }




        super.extractRenderState(graphics, mouseX, mouseY, a);
    }


    public void confirmSelection(ShellDataComponent selected, int cost) {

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