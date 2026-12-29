package corpora.modid;

import corpora.modid.command.DropInventoryCommand;
import corpora.modid.command.RemoveXPCommand;
import corpora.modid.command.ShellDismountCommand;
import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.creativemodetab.ModCreativeModeTabs;
import corpora.modid.entity.ModEntities;
import corpora.modid.item.ModItems;
import corpora.modid.util.ModSounds;
import corpora.modid.util.ShellDropEvent;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/*
* Welcome to mi casa.
* Make yourself at home.
*/

public class Corpora implements ModInitializer {
    public static final String MOD_ID = "corpora";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        ModCreativeModeTabs.registerModCreativeModeTabs();
        ModEntities.registerModEntityTypes();
        ModEntities.registerAttributes();
        ModCardinalComponents.register();
        ModSounds.registerSounds();
        ShellDropEvent.init();


        ShellDismountCommand.register();
        RemoveXPCommand.register();
        DropInventoryCommand.register();


    }
}
