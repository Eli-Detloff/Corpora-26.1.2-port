package corpora.modid.components.cardinal.components;

import corpora.modid.components.cardinal.interfaces.ShellOwnerComponent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.UUID;

/*
* Used by the ShellEntity to make sure
* it only allows its creator to
* control it.
*/
public class MyShellOwnerComponent implements ShellOwnerComponent {
    private UUID owner;

    @Override
    public void set(UUID owner) {
        this.owner = owner;
    }

    @Override
    public UUID get() {
        return owner;
    }

    @Override
    public void readData(ValueInput input) {
        this.owner = input.getString("owner")
                .map(UUID::fromString)
                .orElse(null);
    }

    @Override
    public void writeData(ValueOutput output) {
        if (this.owner != null) {
            output.putString("owner", this.owner.toString());
        }
    }
}
