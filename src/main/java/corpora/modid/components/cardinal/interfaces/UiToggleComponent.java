package corpora.modid.components.cardinal.interfaces;

import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.ladysnake.cca.api.v8.component.CardinalComponent;

public interface UiToggleComponent extends CardinalComponent {
    void set(Boolean value);

    Boolean get();
}
