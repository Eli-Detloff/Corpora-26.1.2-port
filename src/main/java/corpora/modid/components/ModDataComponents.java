package corpora.modid.components;

import com.mojang.serialization.Codec;
import corpora.modid.Corpora;
import corpora.modid.util.dataTypes.ServerComponent;
import net.minecraft.core.Registry;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import java.util.UUID;

public class ModDataComponents {

    public static final DataComponentType<String> CURRENT_SHELL_COMPONENT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "current_shell_component"),
            DataComponentType.<String>builder().persistent(Codec.STRING).build()
    );

    public static final DataComponentType<ServerComponent> SERVER_BLOCK_COMPONENT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "server_block_component"),
            DataComponentType.<ServerComponent>builder().persistent(ServerComponent.CODEC).build()
    );

    public static final DataComponentType<UUID> SHELL_OWNER_COMPONENT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "shell_owner_component"),
            DataComponentType.<UUID>builder().persistent(UUIDUtil.CODEC).build()
    );








    public static void registerModComponents(){
        Corpora.LOGGER.info("Registering Mod Components for " + Corpora.MOD_ID);
    }
}
