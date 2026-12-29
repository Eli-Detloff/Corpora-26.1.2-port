package corpora.modid.command;

import corpora.modid.components.cardinal.ModCardinalComponents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;

/*
 * This is a command used by the datapack to drop the inventory.
 * Origins already has a function like this, but I needed to use
 * a more complex if statement then origins syntax while being faster
 * than the "action over time".
 *
 * Used to fix an edge case where a player would get inside a body,
 * but have all their items from that body dropped because the origins
 * check could not change the var fast enough.
 */


public class DropInventoryCommand {
    public static int execute(CommandSourceStack ctx) {
        ServerPlayer player = ctx.getPlayer();
        assert player != null;

        // Only drop inventory if the player does not have a body.
        if (ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).get() == null) {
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
