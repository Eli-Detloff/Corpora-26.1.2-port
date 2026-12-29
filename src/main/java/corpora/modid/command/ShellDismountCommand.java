package corpora.modid.command;

import corpora.modid.components.cardinal.ModCardinalComponents;
import corpora.modid.entity.ModEntities;
import corpora.modid.entity.custom.ShellEntity;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;

/*
 * Part of the CORE system.
 * Used for leaving a body at any point, and is
 * responsible for creating the new body and
 * syncing player stats.
 */
public class ShellDismountCommand {
    public static int execute(CommandSourceStack ctx) {
        ServerPlayer player = ctx.getPlayer();
        assert player != null;

        if (ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).get() != null) {
            ShellEntity entity =
                    new ShellEntity(ModEntities.SHELL, player.level());

            //Set position and rotations
            entity.setPosRaw(player.getX(), player.getY(), player.getZ());
            entity.setYRot(player.getYRot());
            entity.setXRot(player.getXRot());
            entity.setYBodyRot(player.getVisualRotationYInDegrees());
            entity.setYHeadRot(player.getYHeadRot());


            entity.setHealth(player.getHealth());

            //Transfer effects
            for (MobEffectInstance effect : player.getActiveEffects()) {
                entity.addEffect(new MobEffectInstance(effect));
            }
            player.removeAllEffects(); //clear effects from player for consistency

            //Transfer fire if player is on fire
            if (player.isOnFire()) {
                entity.setRemainingFireTicks(player.getRemainingFireTicks());
                player.clearFire();
            }

            //Set body owner to player and set its name to the saved player component
            entity.setCustomName(Component.nullToEmpty(ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).get()));
            ModCardinalComponents.SHELL_OWNER_COMPONENT.get(entity).set(player.getUUID());

            //Store player inventory and clear player current shell only if the entity spawns correctly
            if (player.level().addFreshEntity(entity)) {
                entity.storePlayerInventory(player);
                ModCardinalComponents.CURRENT_SHELL_COMPONENT.get(player).clear();
            }

            //Sound :)
            player.level().playSound(
                    null,
                    BlockPos.containing(player.position()),
                    SoundEvents.WARDEN_ATTACK_IMPACT,
                    SoundSource.BLOCKS,
                    0.5f,
                    1.0f
            );
        }

        return 0;
    }


    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> dispatcher.register(
                Commands.literal("corpora_dismount")
                        .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                        .executes(ctx -> execute(ctx.getSource()))
        ));
    }
}
