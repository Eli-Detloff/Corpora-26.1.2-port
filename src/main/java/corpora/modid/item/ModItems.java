package corpora.modid.item;

import corpora.modid.Corpora;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

/*
 * Credit to https://www.youtube.com/@ModdingByKaupenjoe
 * Really good tutorials and got me into modding.
 * */
public class ModItems {

    public static final Item RIPPED_DOLL = registerItem("ripped_doll", Item::new);
    public static final Item DOLL_ITEM = registerItem("doll_item", ShellItem::new);


    public static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Corpora.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Corpora.MOD_ID, name)))));
    }


    public static void registerModItems() {
        Corpora.LOGGER.info("registering mod items for + " + Corpora.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(RIPPED_DOLL);
        });

    }
}
