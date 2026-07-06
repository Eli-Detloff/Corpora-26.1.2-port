package corpora.modid.command;

import corpora.modid.Corpora;
import corpora.modid.block.custom.ServerBlock;
import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.networking.custom.ShellScreenS2CPacket;
import corpora.modid.util.EntityRegistryState;
import corpora.modid.util.config.ConfigManager;
import corpora.modid.util.dataTypes.ShellDataComponent;
import io.github.apace100.origins.component.OriginComponent;
import io.github.apace100.origins.origin.Origin;
import io.github.apace100.origins.registry.ModComponents;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;

/*
 * One of the largets checks.
 * Primarily in place to act as the medium between datapack and mod,
 * but also handles all the basic checks before even attempting to tp
 * */


public class ShellScreenCommand {

    private static int execute(CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();

        if (player == null) {
            return 0;
        }

        OriginComponent component = ModComponents.ORIGIN.get(player);


        //check player origin
        for (Origin origin : component.getOrigins().values()) {
            Corpora.LOGGER.info("Origin found: {}", origin.getIdentifier());
        }

        Identifier myOriginId = Identifier.fromNamespaceAndPath("uiorigin", "ui_origin");

        boolean result = component.getOrigins()
                .values()
                .stream()
                .anyMatch(origin -> origin.getIdentifier().equals(myOriginId));

        if (!result) {
            Corpora.LOGGER.info("wrong origin for tp");
            return 0;
        }

        EntityRegistryState state = EntityRegistryState.get(player.level());
        ArrayList<ShellDataComponent> allShells = new ArrayList<>(state.getAll());

        allShells.removeIf(shell ->
                !shell.owner().equals(player.getUUID())
        );

        BlockPos serverPos =
                ModCardinalComponents.SERVERCOMP.get(player).getPos();

        //check if server position is set
        if (serverPos == null) {
            player.sendSystemMessage(Component.literal("Server position is not set."));
            Corpora.LOGGER.info("SERVERPOSCOMP is null");
            return 0;
        }

        ResourceKey<Level> storedDimension =
                ModCardinalComponents.SERVERCOMP.get(player).getDimension();

        //check for server dimension
        if (storedDimension == null) {
            player.sendSystemMessage(Component.literal("Server dimension is not set."));
            Corpora.LOGGER.info("SERVERDIMCOMP is null");
            return 0;
        }

        //stop cross dimension tp
        if (!storedDimension.equals(player.level().dimension())) {
            player.sendSystemMessage(Component.literal(
                    "Your server block is located in another dimension."
            ));
            Corpora.LOGGER.info(
                    "Player attempted to access server block in different dimension. Stored: {}, Current: {}",
                    storedDimension,
                    player.level().dimension()
            );
            return 0;
        }

        BlockState serverBlock =
                player.level().getBlockState(serverPos);

        //make sure block at location is still serverblock
        if (!(serverBlock.getBlock() instanceof ServerBlock)) {
            player.sendSystemMessage(Component.literal(
                    "Server block was destroyed or does not exist."
            ));
            Corpora.LOGGER.info(
                    "No server block found at {}",
                    serverPos
            );
            return 0;
        }

        //make sure server is powered
        if (!serverBlock.getValue(ServerBlock.LIT)) {
            player.sendSystemMessage(Component.literal(
                    "Server block is not powered."
            ));
            Corpora.LOGGER.info(
                    "Server block is not powered at {}",
                    serverPos
            );
            return 0;
        }

        //make sure server is within range
        if (!serverPos.closerToCenterThan(player.position(), ConfigManager.getConfig().serverBlockMaxRange)) {
            player.sendSystemMessage(Component.literal(
                    "Active Server is out of range"
            ));
            Corpora.LOGGER.info(
                    "Server block is out of range, distance: {}, max distance: {}",
                    serverPos.closerToCenterThan(player.position(), ConfigManager.getConfig().serverBlockMaxRange),
                    ConfigManager.getConfig().serverBlockMaxRange
            );
            return 0;
        }

        allShells.removeIf(shell -> !shell.pos().closerThan(serverPos, ConfigManager.getConfig().serverBlockMaxRange));

        //make sure you have enough xp
        if (player.experienceLevel < ConfigManager.getConfig().tpExperienceLevelCost) {
            player.sendSystemMessage(Component.literal(
                    "Minimum cost of " + ConfigManager.getConfig().tpExperienceLevelCost + " levels to swap"
            ));
            Corpora.LOGGER.info(
                    "Player does not have enough xp to teleport. Has: {}, Needs: {}",
                    player.experienceLevel,
                    ConfigManager.getConfig().tpExperienceLevelCost
            );
            return 0;
        }

        ShellScreenS2CPacket packet =
                new ShellScreenS2CPacket(allShells);

        ServerPlayNetworking.send(player, packet);

        return 1;
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) ->
                        dispatcher.register(
                                Commands.literal("list_shells")
                                        .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                                        .executes(ctx -> execute(ctx.getSource()))
                        )
        );
    }
}