package corpora.modid.components;

import com.mojang.serialization.Codec;
import corpora.modid.Corpora;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModComponents {

    public static final DataComponentType<Integer> CLICK_COUNT_COMPONENT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "click_count"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).build()
    );



    public static void registerModComponents(){
        Corpora.LOGGER.info("Registering Mod Components for " + Corpora.MOD_ID);
    }
}
