package corpora.modid.util.dataTypes;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

public record ServerComponent (
     BlockPos pos,
     ResourceKey<Level> dimension
){
    public ServerComponent {
        if (pos == null)
            throw new IllegalArgumentException("pos is null");

        if (dimension == null)
            throw new IllegalArgumentException("dimension is null");
    }


    public static final Codec<ServerComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    // Up to 16 fields can be declared here
                    BlockPos.CODEC.fieldOf("pos").forGetter(ServerComponent::pos),
                    ResourceKey.codec(Registries.DIMENSION).fieldOf("dimension").forGetter(ServerComponent::dimension)
            )
            .apply(instance, ServerComponent::new));
}
