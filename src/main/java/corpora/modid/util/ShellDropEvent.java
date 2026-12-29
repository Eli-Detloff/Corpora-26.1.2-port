package corpora.modid.util;

import corpora.modid.Corpora;
import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.item.ModItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;


/*
* I need the shells to drop
* a broken shell when killed, and
* this is how you do it.
* */
public class ShellDropEvent {
    public static void init() {

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {

            if (!(entity instanceof ServerPlayer player)) {
                return;
            }

            String component = ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).get();

            if (component == null) {
                Corpora.LOGGER.info("no component found for death of {}", player.getTabListDisplayName());
                return;
            }

            // Create broken robot item
            ItemStack brokenShell = new ItemStack(ModItems.RIPPED_DOLL);


            // Drop at death location
            ItemEntity itemEntity = new ItemEntity(
                    player.level(),
                    player.getX(),
                    player.getY(),
                    player.getZ(),
                    brokenShell
            );

            player.level().addFreshEntity(itemEntity);
            ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).set(null);

        });
    }
}
