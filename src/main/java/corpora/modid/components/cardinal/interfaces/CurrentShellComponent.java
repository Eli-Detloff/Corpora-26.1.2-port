package corpora.modid.components.cardinal.interfaces;


import org.ladysnake.cca.api.v8.component.CardinalComponent;

public interface CurrentShellComponent extends CardinalComponent {
    String get();

    Boolean getStatus();

    void set(String name);

    void clear();
}
