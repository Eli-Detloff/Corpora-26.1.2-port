package corpora.modid;

import corpora.modid.block.ModBlocks;
import corpora.modid.command.CleanUpEntities;
import corpora.modid.command.ShellDismountCommand;
import corpora.modid.command.ShellScreenCommand;
import corpora.modid.command.ToggleHud;
import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.creativemodetab.ModCreativeModeTabs;
import corpora.modid.entity.ModEntities;
import corpora.modid.item.ModItems;
import corpora.modid.networking.ModNetworking;
import corpora.modid.networking.custom.SelectShellC2SPayload;
import corpora.modid.networking.custom.ShellScreenS2CPacket;
import corpora.modid.util.ModSounds;
import corpora.modid.util.ShellDropEvent;
import corpora.modid.util.ShellRemoval;
import corpora.modid.util.ShellTeleportHandler;
import corpora.modid.util.config.ConfigManager;
import corpora.modid.util.distanceTracker.DistanceManager;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.resources.Identifier;

import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

public class Corpora implements ModInitializer {
    public static final String MOD_ID = "corpora";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ConfigManager.load();

        ModItems.registerModItems();
        ModCreativeModeTabs.registerModCreativeModeTabs();
        ModBlocks.registerModBlocks();
        ModEntities.registerModEntityTypes();
        ModEntities.registerAttributes();
        ModCardinalComponents.register();
        ModSounds.registerSounds();
        ModNetworking.register();
        ShellRemoval.register();
        DistanceManager.initialize();
        ShellDropEvent.init();

        PayloadTypeRegistry.clientboundPlay().register(ShellScreenS2CPacket.ID, ShellScreenS2CPacket.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(SelectShellC2SPayload.ID, SelectShellC2SPayload.CODEC);

        ShellScreenCommand.register();
        CleanUpEntities.register();
        ToggleHud.register();
        ShellDismountCommand.register();


        //packets
        ServerPlayNetworking.registerGlobalReceiver(
                SelectShellC2SPayload.ID,
                (payload, context) -> {

                    ServerPlayer player = context.player();

                    context.server().execute(() -> {

                        UUID uuid = payload.shellId();

                        ShellTeleportHandler teleportHandler = new ShellTeleportHandler();
                        teleportHandler.ShellTeleport(player, context.server(), uuid, payload.cost());
                    });
                }
        );


    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
