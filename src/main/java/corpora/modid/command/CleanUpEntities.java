package corpora.modid.command;

import corpora.modid.util.EntityRegistryState;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.permissions.Permissions;
/*
 * Used to remove clean up any shells that are not tied to an entity.
 * Basicly removes all non-loaded shells from the registry, so you have to add them back by loading them in again after use
 * */


public class CleanUpEntities {
    private static int execute(CommandSourceStack source) {

        ServerLevel world = source.getLevel();

        EntityRegistryState state = EntityRegistryState.get(world);

        int before = state.size();

        state.cleanupNullEntries(world);

        int after = state.size();

        int removed = before - after;

        source.sendSuccess(
                () -> Component.literal("Cleaned registry. Removed " + removed + " dead entries."),
                true
        );

        return 1;
    }


    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
                Commands.literal("cleanupentities")
                        .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                        .executes(ctx -> execute(ctx.getSource()))
        ));
    }


}
