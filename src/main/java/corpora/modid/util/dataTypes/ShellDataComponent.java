package corpora.modid.util.dataTypes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.*;

public record ShellDataComponent(
        UUID uuid,
        UUID owner,
        BlockPos pos,
        float yaw,
        float pitch,
        float headYaw,
        float bodyYaw,
        ResourceKey<Level> dimension,
        String name,
        float health
) {

    // ---------------------------
    // SAFETY: prevent null fields
    // ---------------------------
    public ShellDataComponent {
            if (uuid == null) throw new IllegalStateException("uuid cannot be null");

            if (owner == null) {
                owner = uuid;
            }

            if (pos == null) throw new IllegalStateException("pos cannot be null");
            if (dimension == null) throw new IllegalStateException("dimension cannot be null");

            if (name == null) name = "";

    }

    // ---------------------------
    // NETWORK STREAM CODEC
    // ---------------------------
    public static final StreamCodec<RegistryFriendlyByteBuf, ShellDataComponent> STREAM_CODEC =
            StreamCodec.ofMember(
                    (value, buf) -> {
                        UUIDUtil.STREAM_CODEC.encode(buf, value.uuid());
                        UUIDUtil.STREAM_CODEC.encode(buf, value.owner());
                        BlockPos.STREAM_CODEC.encode(buf, value.pos());

                        ByteBufCodecs.FLOAT.encode(buf, value.yaw());
                        ByteBufCodecs.FLOAT.encode(buf, value.pitch());
                        ByteBufCodecs.FLOAT.encode(buf, value.headYaw());
                        ByteBufCodecs.FLOAT.encode(buf, value.bodyYaw());

                        ResourceKey.streamCodec(Registries.DIMENSION)
                                .encode(buf, value.dimension());

                        ByteBufCodecs.STRING_UTF8.encode(buf, value.name());
                        ByteBufCodecs.FLOAT.encode(buf, value.health());
                    },
                    buf -> new ShellDataComponent(
                            UUIDUtil.STREAM_CODEC.decode(buf),
                            UUIDUtil.STREAM_CODEC.decode(buf),
                            BlockPos.STREAM_CODEC.decode(buf),
                            ByteBufCodecs.FLOAT.decode(buf),
                            ByteBufCodecs.FLOAT.decode(buf),
                            ByteBufCodecs.FLOAT.decode(buf),
                            ByteBufCodecs.FLOAT.decode(buf),
                            ResourceKey.streamCodec(Registries.DIMENSION).decode(buf),
                            ByteBufCodecs.STRING_UTF8.decode(buf),
                            ByteBufCodecs.FLOAT.decode(buf)
                    )
            );

    public static final StreamCodec<RegistryFriendlyByteBuf, List<ShellDataComponent>> LIST_CODEC =
            ByteBufCodecs.collection(ArrayList::new, STREAM_CODEC);

    // ---------------------------
    // SAVE/LOAD CODEC (SAFE)
    // ---------------------------
    public static final Codec<ShellDataComponent> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    UUIDUtil.STRING_CODEC.fieldOf("uuid").forGetter(ShellDataComponent::uuid),
                    UUIDUtil.STRING_CODEC.fieldOf("owner").forGetter(ShellDataComponent::owner),
                    BlockPos.CODEC.fieldOf("pos").forGetter(ShellDataComponent::pos),

                    Codec.FLOAT.fieldOf("yaw").forGetter(ShellDataComponent::yaw),
                    Codec.FLOAT.fieldOf("pitch").forGetter(ShellDataComponent::pitch),
                    Codec.FLOAT.fieldOf("headYaw").forGetter(ShellDataComponent::headYaw),
                    Codec.FLOAT.fieldOf("bodyYaw").forGetter(ShellDataComponent::bodyYaw),

                    ResourceKey.codec(Registries.DIMENSION)
                            .fieldOf("dimension")
                            .forGetter(ShellDataComponent::dimension),

                    Codec.STRING.optionalFieldOf("name", "").forGetter(ShellDataComponent::name),
                    Codec.FLOAT.fieldOf("health").forGetter(ShellDataComponent::health)
            ).apply(instance, ShellDataComponent::new));

    // ---------------------------
    // MAP CODEC (SAFE FOR SAVEDDATA)
    // ---------------------------
    public static final Codec<Map<UUID, ShellDataComponent>> MAP_CODEC =
            Codec.unboundedMap(
                    UUIDUtil.STRING_CODEC,
                    CODEC
            ).xmap(
                    HashMap::new,
                    map -> map
            );
}