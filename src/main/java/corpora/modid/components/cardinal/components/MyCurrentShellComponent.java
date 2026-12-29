package corpora.modid.components.cardinal.components;


import corpora.modid.components.cardinal.interfaces.CurrentShellComponent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/*
* Component keeps the name of the body you are
* Piloting so it stays consistent when dismounting
*/
public class MyCurrentShellComponent implements CurrentShellComponent {
    private String name = null;
    private Boolean HasShell = false;

    @Override
    public String get() {
        return name;
    }

    @Override
    public Boolean getStatus() {
        return this.HasShell;
    }

    @Override
    public void set(String name) {
        this.name = name;
        HasShell = true;
    }

    @Override
    public void clear() {
        this.name = null;
        this.HasShell = false;
    }

    @Override
    public void readData(ValueInput input) {
        this.name = input.getString("name").orElse(null);
        this.HasShell = input.getBooleanOr("HasShell", false);
    }

    @Override
    public void writeData(ValueOutput output) {
        if (this.name != null) {
            output.putString("name", this.name);
        }

        output.putBoolean("HasShell", this.HasShell);
    }
}