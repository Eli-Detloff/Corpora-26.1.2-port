package corpora.modid.command;

import corpora.modid.components.cardinal.ModCardinalComponents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;

public class DropInventoryCommand {
    public static int execute(CommandSourceStack ctx){
        ServerPlayer player = ctx.getPlayer();
        assert player != null;

        if(ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).get() == null){
            player.getInventory().dropAll();
        }

        return 0;
    }


    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
                Commands.literal("corpora_drop_inventory")
                        .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                        .executes(ctx -> execute(ctx.getSource()))
        ));
    }
}
