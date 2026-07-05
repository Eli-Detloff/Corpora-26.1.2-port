package corpora.modid.util.distanceTracker;

import corpora.modid.Corpora;
import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.util.config.ConfigManager;
import io.github.apace100.origins.component.OriginComponent;
import io.github.apace100.origins.origin.Origin;
import io.github.apace100.origins.registry.ModComponents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public class DistanceManager {

    private static final DistanceDisplay DISPLAY =
            new DistanceDisplay(ConfigManager.getConfig().serverBlockMaxRange);


    public static void initialize() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            if (server.getTickCount() % 20 != 0) {
                return;
            }

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {

                BlockPos target = ModCardinalComponents.SERVERCOMP.get(player).getPos();

                if (target == null) {
                    continue;
                }

                //return if origin is not ui
                OriginComponent component = ModComponents.ORIGIN.get(player);

                for (Origin origin : component.getOrigins().values()) {
                    Corpora.LOGGER.info("Origin found: {}", origin.getIdentifier());
                }

                Identifier myOriginId = Identifier.fromNamespaceAndPath("uiorigin", "ui_origin");

                boolean result = component.getOrigins()
                        .values()
                        .stream()
                        .anyMatch(origin -> origin.getIdentifier().equals(myOriginId));

                if (!result){
                    continue;
                }




                double distance = Math.sqrt(
                        target.distToCenterSqr(player.position())
                );

                DISPLAY.update(player, distance);
            }
        });
    }

    private static void updatePlayer(ServerPlayer player, BlockPos target) {

        double distance = Math.sqrt(
                target.distToCenterSqr(player.position())
        );

        player.sendSystemMessage(
                Component.literal("Distance: " + (int) distance),
                true
        );
    }
}