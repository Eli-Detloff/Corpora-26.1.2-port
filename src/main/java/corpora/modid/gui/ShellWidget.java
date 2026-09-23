package corpora.modid.gui;

import corpora.modid.util.XpCostCalculator;
import corpora.modid.util.config.ConfigManager;
import corpora.modid.util.dataTypes.ShellDataComponent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public class ShellWidget extends AbstractWidget {
    private static final Identifier ShellMarker = Identifier.parse("corpora:textures/screens/marker.png");
    private static final Identifier markerRange = Identifier.parse("corpora:textures/screens/outofrange.png");
    private ShellDataComponent shell = null;
    private Player player = null;
    private ShellGuiNew gui = null;
    private int distance = 0;
    private int cost = 0;
    private boolean valid = true;



    public ShellWidget(int x, int y, int width, int height, ShellDataComponent shell, Player player, ShellGuiNew gui) {
        super(x, y, width, height, Component.empty());
        this.shell = shell;
        this.player = player;
        this.gui = gui;
        this.distance = (int) Math.sqrt(shell.pos().distSqr(new Vec3i((int) player.position().x, (int)player.position().y, (int)player.position().z)));
        if (distance > ConfigManager.getConfig().serverBlockMaxRange){
            this.valid = false;
        }
        this.cost = XpCostCalculator.FindCost(distance);
        if (cost > player.totalExperience){
            valid = false;
        }
    }





    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        // We'll just draw a simple rectangle for now.
        // x1, y1, x2, y2, startColor, endColor

        int hightIncrease = 0;
        int widthIncrease = 0;
        int boxWidth = 100;
        int boxColor = 0xFF666666;
        int boxBorderColor = 0xFF000000;
        int textColor = 0;


        if (isHovered()) {

            hightIncrease = 1;
            widthIncrease = 1;



            graphics.fill(getX() + 8, getY(), getX() + 8 + boxWidth, getY() + 60, boxColor);

            //outline
            graphics.fill(getX() + 8, getY(), getX() + 8 + boxWidth, getY() + 2, boxBorderColor);
            graphics.fill(getX() + 8, getY() + 57, getX() + 8 + boxWidth, getY() + 60, boxBorderColor);

            graphics.fill(getX() + 8, getY(), getX() + 11, getY() + 60, boxBorderColor);
            graphics.fill(getX() + 5 + boxWidth, getY(), getX() + 8 + boxWidth, getY() + 60, boxBorderColor);





            String dimension = shell.dimension().identifier().toString()
                    .replace("minecraft:", "");



            String pos =
                    shell.pos().getX() + "," +
                            shell.pos().getY() + "," +
                            shell.pos().getZ();
            graphics.text(
                    Minecraft.getInstance().font,
                    shell.name(),
                    getX() + 16,
                    getY() + 6,
                    0xFFAA00FF,
                    true
            );

            graphics.text(
                    Minecraft.getInstance().font,
                    "Pos: " + pos,
                    getX() + 16,
                    getY() + 26,
                    0xFF55FFFF,
                    true
            );

            graphics.text(
                    Minecraft.getInstance().font,
                    "Cost: " + cost + "/" + player.totalExperience,
                    getX() + 16,
                    getY() + 46,
                    0xFF008000,
                    true
            );
        }



        if (valid){
            graphics.blit(RenderPipelines.GUI_TEXTURED, ShellMarker, getX(), getY(), 0, 0, getWidth(), getHeight(), 8 + widthIncrease, 8 + hightIncrease);
        }else {
            graphics.blit(RenderPipelines.GUI_TEXTURED, markerRange, getX(), getY(), 0, 0, getWidth(), getHeight(), 8 + widthIncrease, 8 + hightIncrease);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (valid){
            gui.confirmSelection(shell, cost);
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput builder) {
        // For brevity, we'll just skip this for now - if you want to add narration to your widget, you can do so here.
        return;
    }
}
