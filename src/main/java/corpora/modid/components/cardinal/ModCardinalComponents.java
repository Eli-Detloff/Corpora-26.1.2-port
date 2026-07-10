package corpora.modid.components.cardinal;


import corpora.modid.Corpora;
import corpora.modid.components.cardinal.components.MyCurrentShellComponent;
import corpora.modid.components.cardinal.components.MyServerComponent;
import corpora.modid.components.cardinal.components.MyShellOwnerComponent;
import corpora.modid.components.cardinal.components.MyUiToggleComponent;
import corpora.modid.components.cardinal.interfaces.CurrentShellComponent;
import corpora.modid.components.cardinal.interfaces.ServerComponent;
import corpora.modid.components.cardinal.interfaces.ShellOwnerComponent;
import corpora.modid.components.cardinal.interfaces.UiToggleComponent;
import corpora.modid.entity.ModEntities;
import corpora.modid.entity.custom.ShellEntity;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;
import org.ladysnake.cca.api.v3.entity.RespawnCopyStrategy;

public class ModCardinalComponents implements EntityComponentInitializer {
    public static final ComponentKey<CurrentShellComponent> CURRENT_SHELL_COMPONENT = ComponentRegistry
            .getOrCreate(Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "current_shell_component"), CurrentShellComponent.class); //order of these matters for datapack

    public static final ComponentKey<ServerComponent> SERVERCOMP = ComponentRegistry
            .getOrCreate(Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "server_comp"), ServerComponent.class);

    public static final ComponentKey<ShellOwnerComponent> SHELL_OWNER_COMPONENT = ComponentRegistry
            .getOrCreate(Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "shell_owner_component"), ShellOwnerComponent.class);

    public static final ComponentKey<UiToggleComponent> UI_TOGGLE_COMPONENT = ComponentRegistry
            .getOrCreate(Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "ui_toggle_component"), UiToggleComponent.class);


    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {

        //entity
        registry.registerFor(
                ShellEntity.class,
                SHELL_OWNER_COMPONENT,
                entity -> new MyShellOwnerComponent()
        );

        //player
        registry.registerForPlayers(CURRENT_SHELL_COMPONENT, player -> new MyCurrentShellComponent(), RespawnCopyStrategy.NEVER_COPY);
        registry.registerForPlayers(SERVERCOMP, player -> new MyServerComponent(), RespawnCopyStrategy.ALWAYS_COPY);
        registry.registerForPlayers(UI_TOGGLE_COMPONENT, player -> new MyUiToggleComponent(), RespawnCopyStrategy.ALWAYS_COPY);

    }

    public static void register() {
        Corpora.LOGGER.info("Registering ModCardinalComponents");
    }
}
