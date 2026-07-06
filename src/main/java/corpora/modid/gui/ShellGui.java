package corpora.modid.gui;

import corpora.modid.networking.custom.SelectShellC2SPayload;
import corpora.modid.util.XpCostCalculator;
import corpora.modid.util.dataTypes.ShellDataComponent;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.social.PlayerEntry;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

import java.util.List;



/*
 * The gui used to select which shell.
 * just good enough to stay :)
 * */

public class ShellGui extends Screen {

    private final List<ShellDataComponent> shells;
    private final Player player;

    private int scrollOffset = 0;

    private static final int ENTRY_HEIGHT = 24;
    private static final int VISIBLE_ENTRIES = 8;

    public ShellGui(List<ShellDataComponent> shells, Player player) {
        super(Component.literal("Shells"));
        this.shells = shells;
        this.player = player;
    }

    @Override
    protected void init() {
    }


    //generates a list of buttons, one for each shell. Has info on name, dimension, and pos

    public void extractRenderState(GuiGraphicsExtractor graphics,
                                   int mouseX,
                                   int mouseY,
                                   float delta) {

        int centerX = width / 2;
        int startY = 40;
        int boxWidth = 220;

        graphics.fill(0, 0, width, height, 0xAA000000);

        String title = "Available Shells";
        int titleWidth = font.width(title);

        graphics.text(
                font,
                title,
                centerX - titleWidth / 2,
                20,
                0xFFFFFFFF,
                false
        );

        for (int i = 0; i < VISIBLE_ENTRIES; i++) {

            int shellIndex = i + scrollOffset;
            if (shellIndex >= shells.size()) break;

            ShellDataComponent shell = shells.get(shellIndex);

            int x = centerX - boxWidth / 2;
            int y = startY + (i * ENTRY_HEIGHT);

            boolean hovered =
                    mouseX >= x && mouseX <= x + boxWidth &&
                            mouseY >= y && mouseY <= y + 20;

            int color = hovered ? 0xFF666666 : 0xFF333333;

            graphics.fill(x, y, x + boxWidth, y + 20, color);

            String dimension = shell.dimension().identifier().toString()
                    .replace("minecraft:", "");

            int distance = (int) Math.sqrt(shell.pos().distSqr(new Vec3i((int) player.position().x, (int)player.position().y, (int)player.position().z)));
            int cost = XpCostCalculator.FindCost(distance);


            //color based on dimension
            int textColor = 0xFFFFFFFF;
            if (dimension.equals("overworld")) {
                textColor = 0xFF227219;
            } else if (dimension.equals("the_nether")) {
                textColor = 0xFF8D0A0A;
            } else if (dimension.equals("the_end")) {
                textColor = 0xFF710A8D;
            }

            if (cost > player.totalExperience){
                textColor =0xFF0000;
            }


            String pos =
                    shell.pos().getX() + "," +
                            shell.pos().getY() + "," +
                            shell.pos().getZ();

            graphics.text(
                    font,
                    shell.name() + " Pos: " + pos + " Cost: " + cost,
                    x + 8,
                    y + 6,
                    textColor,
                    false
            );
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY,
                                 double horizontal, double vertical) {

        if (vertical > 0) scrollOffset--;
        if (vertical < 0) scrollOffset++;

        int maxScroll = Math.max(0, shells.size() - VISIBLE_ENTRIES);

        scrollOffset = Math.max(0, Math.min(scrollOffset, maxScroll));

        return true;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {

        double mouseX = event.x();
        double mouseY = event.y();
        int button = event.button();

        if (button != 0) {
            return super.mouseClicked(event, doubleClick);
        }

        int centerX = width / 2;
        int startY = 40;
        int boxWidth = 220;

        for (int i = 0; i < VISIBLE_ENTRIES; i++) {

            int shellIndex = i + scrollOffset;
            if (shellIndex >= shells.size()) break;

            int x = centerX - boxWidth / 2;
            int y = startY + (i * ENTRY_HEIGHT);

            boolean hovered =
                    mouseX >= x && mouseX <= x + boxWidth &&
                            mouseY >= y && mouseY <= y + 20;

            if (hovered) {

                confirmSelection(shells.get(shellIndex));
                return true;
            }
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