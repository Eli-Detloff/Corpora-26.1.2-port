package corpora.modid.networking.custom;

import corpora.modid.Corpora;
import corpora.modid.util.ShellTeleportHandler;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

import java.util.UUID;

public record SelectShellC2SPayload(UUID shellId, int cost) implements CustomPacketPayload {

    public static final Type<SelectShellC2SPayload> ID =
            new Type<>(Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "select_shell"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SelectShellC2SPayload> CODEC =
            StreamCodec.composite(
                    UUIDUtil.STREAM_CODEC,
                    SelectShellC2SPayload::shellId,
                    ByteBufCodecs.INT,
                    SelectShellC2SPayload::cost,
                    SelectShellC2SPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }

    public static void handle(SelectShellC2SPayload payload, ServerPlayNetworking.Context context) {
        ServerPlayer player = context.player();

        context.server().execute(() -> {
            new ShellTeleportHandler().ShellTeleport(player, context.server(), payload.shellId(), payload.cost());
        });
    }
}