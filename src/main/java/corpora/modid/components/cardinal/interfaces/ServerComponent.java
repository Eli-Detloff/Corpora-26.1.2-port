package corpora.modid.components.cardinal.interfaces;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.ladysnake.cca.api.v3.component.Component;
import org.ladysnake.cca.api.v8.component.CardinalComponent;

public interface ServerComponent extends CardinalComponent {


    void setPos(BlockPos pos);

    void setDimension(ResourceKey<Level> dimension);

    BlockPos getPos();

    ResourceKey<Level> getDimension();
}
