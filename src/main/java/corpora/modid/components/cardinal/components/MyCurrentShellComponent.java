package corpora.modid.components.cardinal.components;


import corpora.modid.components.cardinal.interfaces.CurrentShellComponent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class MyCurrentShellComponent implements CurrentShellComponent {
    private String name = null;

    @Override
    public String get() {
        return name;
    }

    @Override
    public void set(String name) {
        this.name = name;
    }

    @Override
    public void clear() {
        this.name = null;
    }

    @Override
    public void readData(ValueInput input) {
        this.name = input.getString("name").orElse(null);
    }

    @Override
    public void writeData(ValueOutput output) {
        if (this.name != null) {
            output.putString("name", this.name);
        }
    }
}