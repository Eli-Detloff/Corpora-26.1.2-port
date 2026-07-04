package corpora.modid.components.cardinal.components;


import corpora.modid.components.cardinal.interfaces.ServerComponent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;


public class MyServerComponent implements ServerComponent {

    private BlockPos serverPos;
    private ResourceKey<Level> serverDimension;


    @Override
    public void readData(ValueInput input) {

        this.serverPos = input.getIntArray("serverPos")
                .filter(arr -> arr.length == 3)
                .map(arr -> new BlockPos(arr[0], arr[1], arr[2]))
                .orElse(new BlockPos(0, 0, 0));

        this.serverDimension = input.getString("serverDimension")
                .map(Identifier::parse)
                .map(id -> ResourceKey.create(Registries.DIMENSION, id))
                .orElse(null);
    }

    @Override
    public void writeData(ValueOutput output) {

        if (this.serverPos != null) {
            output.putIntArray("serverPos", new int[] {
                    this.serverPos.getX(),
                    this.serverPos.getY(),
                    this.serverPos.getZ()
            });
        }

        if (this.serverDimension != null) {
            output.putString(
                    "serverDimension",
                    this.serverDimension.identifier().toString()
            );
        }
    }

    @Override
    public void setPos(BlockPos pos) {
        this.serverPos = pos;
    }

    @Override
    public void setDimension(ResourceKey<Level> dimension) {
        this.serverDimension = dimension;
    }

    @Override
    public BlockPos getPos() {
        return serverPos;
    }

    @Override
    public ResourceKey<Level> getDimension() {
        return serverDimension;
    }
}
