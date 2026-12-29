package corpora.modid.util;

import corpora.modid.Corpora;
import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.entity.ModEntities;
import corpora.modid.entity.custom.ShellEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.UUID;

/*
* The other script that is CORE to the mod.
* This handles transfering between one body and another.
* It has to handle the case of having and not
* having a body when you swap.
* */
public class ShellTransferHandler {
    public void ShellTeleport(
            ServerPlayer player,
            UUID target
    ) {


        //find selected shell and load data
        ShellEntity targetShell = (ShellEntity) player.level().getEntity(target);
        if (targetShell == null) {
            player.sendSystemMessage(Component.literal("can not find shell of uuid " + target));
            Corpora.LOGGER.info("can not find shell of uuid " + target);
            return;
        }


        if (ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).get() != null) {
            ShellEntity entity =
                    new ShellEntity(ModEntities.SHELL, player.level());

            entity.setPosRaw(player.getX(), player.getY(), player.getZ());
            entity.setYRot(player.getYRot());
            entity.setXRot(player.getXRot());
            entity.setYBodyRot(player.getVisualRotationYInDegrees());
            entity.setYHeadRot(player.getYHeadRot());
            entity.setCustomName(Component.nullToEmpty(ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).get()));
            entity.setHealth(player.getHealth());
            ModCardinalComponents.SHELL_OWNER_COMPONENT.get(entity).set(player.getUUID());
            entity.storePlayerInventory(player);

            player.level().addFreshEntity(entity);


            for (MobEffectInstance effect : player.getActiveEffects()) {
                entity.addEffect(new MobEffectInstance(effect));
            }
            player.removeAllEffects();
            if (player.isOnFire()) {
                // Transfer remaining fire duration
                entity.setRemainingFireTicks(player.getRemainingFireTicks());
                player.clearFire();
            }

        } else {
            player.getInventory().dropAll();
        }

        targetShell.loadPlayerInventory(player);


        player.teleportTo(
                targetShell.position().x,
                targetShell.position().y,
                targetShell.position().z
        );


        player.setHealth(targetShell.getHealth());

        player.level().playSound(
                null,
                BlockPos.containing(targetShell.position()),
                ModSounds.SHELL_POWER_UP,
                SoundSource.BLOCKS,
                0.5f,
                1.0f
        );


        for (MobEffectInstance effect : targetShell.getActiveEffects()) {
            player.addEffect(new MobEffectInstance(effect));
        }

        if (targetShell.isOnFire()) {
            // Transfer remaining fire duration
            player.setRemainingFireTicks(targetShell.getRemainingFireTicks());
        }

        ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).set(targetShell.getName().getString());
        targetShell.discard();
    }
}
