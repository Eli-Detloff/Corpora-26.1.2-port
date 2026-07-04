package corpora.modid.components.cardinal.interfaces;


import org.ladysnake.cca.api.v3.component.Component;
import org.ladysnake.cca.api.v8.component.CardinalComponent;

public interface CurrentShellComponent extends CardinalComponent {
    String get();

    void set(String name);

    void clear();
}
