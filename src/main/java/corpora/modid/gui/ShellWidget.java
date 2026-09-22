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
    private boolean range = true;



    public ShellWidget(int x, int y, int width, int height, ShellDataComponent shell, Player player, ShellGuiNew gui) {
        super(x, y, width, height, Component.empty());
        this.shell = shell;
        this.player = player;
        this.gui = gui;
        this.distance = (int) Math.sqrt(shell.pos().distSqr(new Vec3i((int) player.position().x, (int)player.position().y, (int)player.position().z)));
        if (distance > ConfigManager.getConfig().serverBlockMaxRange){
            this.range = false;
        }
        this.cost = XpCostCalculator.FindCost(distance);
    }





    @Override
    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        // We'll just draw a simple rectangle for now.
        // x1, y1, x2, y2, startColor, endColor

        int hightIncrease = 0;
        int widthIncrease = 0;
        int boxWidth = 100;
        int color = 0xFF666666;


        if (isHovered()) {



            hightIncrease = 1;
            widthIncrease = 1;

            graphics.fill(getX() + 10, getY(), getX() + 10 + boxWidth, getY() + 60, color);

            String dimension = shell.dimension().identifier().toString()
                    .replace("minecraft:", "");

            //color based on cost
            int textColor = 0xFFFFFFFF;




            String pos =
                    shell.pos().getX() + "," +
                            shell.pos().getY() + "," +
                            shell.pos().getZ();
            textColor =0xFFA500;
            graphics.text(
                    Minecraft.getInstance().font,
                    shell.name(),
                    getX() + 16,
                    getY() + 6,
                    textColor,
                    false
            );
            textColor =0x069494;
            graphics.text(
                    Minecraft.getInstance().font,
                    "Pos: " + pos,
                    getX() + 16,
                    getY() + 26,
                    textColor,
                    false
            );

            if (cost > player.totalExperience){
                textColor =0xFF8D0A0A;
            }else {
                textColor =0x008000;
            }

            graphics.text(
                    Minecraft.getInstance().font,
                    "Cost: " + cost + "/" + player.totalExperience,
                    getX() + 16,
                    getY() + 46,
                    textColor,
                    false
            );

        }

        if (range){
            graphics.blit(RenderPipelines.GUI_TEXTURED, ShellMarker, getX(), getY(), 0, 0, getWidth(), getHeight(), 8 + widthIncrease, 8 + hightIncrease);
        }else {
            graphics.blit(RenderPipelines.GUI_TEXTURED, markerRange, getX(), getY(), 0, 0, getWidth(), getHeight(), 8 + widthIncrease, 8 + hightIncrease);
        }




    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        gui.confirmSelection(shell, cost);
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput builder) {
        // For brevity, we'll just skip this for now - if you want to add narration to your widget, you can do so here.
        return;
    }
}
