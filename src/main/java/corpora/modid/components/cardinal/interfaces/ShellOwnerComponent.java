package corpora.modid.components.cardinal.interfaces;


import org.ladysnake.cca.api.v3.component.Component;
import org.ladysnake.cca.api.v8.component.CardinalComponent;

import java.util.UUID;

public interface ShellOwnerComponent extends CardinalComponent {
    void set(UUID owner);

    UUID get();
}
