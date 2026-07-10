package corpora.modid.components.cardinal.components;

import corpora.modid.components.cardinal.interfaces.UiToggleComponent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class MyUiToggleComponent implements UiToggleComponent {
    private boolean active = false;
    @Override
    public void set(Boolean value) {
        this.active = value;
    }

    @Override
    public Boolean get() {
        return this.active;
    }

    @Override
    public void readData(ValueInput readView) {
        this.active = readView.getBooleanOr("active", false);
    }

    @Override
    public void writeData(ValueOutput writeView) {
        writeView.putBoolean("active", this.active);
    }
}
