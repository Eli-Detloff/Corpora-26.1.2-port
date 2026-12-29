package corpora.modid.command;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;


/*
 * Because the Origins mod only lets you subtract levels instead of points,
 * I did it myself.
 */
public class RemoveXPCommand {
    public static int execute(CommandSourceStack ctx) {
        ServerPlayer player = ctx.getPlayer();
        assert player != null;

        player.giveExperiencePoints(-1);

        return 0;
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
                Commands.literal("corpora_removexp")
                        .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                        .executes(ctx -> execute(ctx.getSource()))
        ));
    }
}
