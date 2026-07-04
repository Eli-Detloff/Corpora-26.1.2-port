package corpora.modid.block.custom;

import com.mojang.serialization.MapCodec;
import corpora.modid.Corpora;
import corpora.modid.components.cardinal.ModCardinalComponents;
import io.github.apace100.origins.component.OriginComponent;
import io.github.apace100.origins.origin.Origin;
import io.github.apace100.origins.registry.ModComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RedstoneTorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;

public class ServerBlock extends Block {
    public static final MapCodec<ServerBlock> CODEC = simpleCodec(ServerBlock::new);
    public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;

    public MapCodec<ServerBlock> codec() {
        return CODEC;
    }

    public ServerBlock(final BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)this.defaultBlockState().setValue(LIT, false));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(final BlockPlaceContext context) {
        return this.defaultBlockState().setValue(LIT, context.getLevel().hasNeighborSignal(context.getClickedPos()));
    }

    @Override
    protected void neighborChanged(
            final BlockState state, final Level level, final BlockPos pos, final Block block, final @Nullable Orientation orientation, final boolean movedByPiston
    ) {
        if (!level.isClientSide()) {
            boolean isLit = state.getValue(LIT);
            if (isLit != level.hasNeighborSignal(pos)) {
                if (isLit) {
                    level.scheduleTick(pos, this, 4);
                } else {
                    level.setBlock(pos, state.cycle(LIT), 2);
                }
            }
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(LIT)) {
            if (world.hasNeighborSignal(pos)) {
                world.playSound(null, pos,
                        SoundEvents.BEACON_AMBIENT,
                        SoundSource.BLOCKS,
                        0.5f, 1.0f);

                world.scheduleTick(pos, this, 40);
            } else {
                world.setBlock(pos, state.setValue(LIT, false), 2);
            }
        }
    }

    @Override
    protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    public static boolean isMyOrigin(Player player) {
        OriginComponent component = ModComponents.ORIGIN.get(player);

        for (Origin origin : component.getOrigins().values()) {
            Corpora.LOGGER.info("Origin found: {}", origin.getIdentifier());
        }

        Identifier myOriginId = Identifier.fromNamespaceAndPath("uiorigin", "ui_origin");

        boolean result = component.getOrigins()
                .values()
                .stream()
                .anyMatch(origin -> origin.getIdentifier().equals(myOriginId));

        Corpora.LOGGER.info("isMyOrigin = {}", result);

        return result;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player, BlockHitResult hit) {
        if (!world.isClientSide()) {
            if (!isMyOrigin(player)) {
                Corpora.LOGGER.info("Denied access");
                return InteractionResult.FAIL;
            }

            Corpora.LOGGER.info("Allowed access");


            ServerLevel serverWorld = (ServerLevel) world;

            if (ModCardinalComponents.SERVERCOMP.get(player).getPos() != null) {
                if (ModCardinalComponents.SERVERCOMP.get(player).getPos().equals(pos)) {
                    ModCardinalComponents.SERVERCOMP.get(player).setPos(null);
                    ModCardinalComponents.SERVERCOMP.get(player).setDimension(null);
                    world.playSound(
                            null,
                            pos,
                            SoundEvents.RESPAWN_ANCHOR_SET_SPAWN,
                            SoundSource.BLOCKS,
                            0.5f,
                            1.0f
                    );
                    serverWorld.sendParticles(
                            new DustParticleOptions(
                                    0xFF0000, // red RGB
                                    1.0f                            // size
                            ),
                            pos.getX() + 0.5,
                            pos.getY() + 0.5,
                            pos.getZ() + 0.5,
                            8,      // particle count
                            0.25,   // spread X
                            0.25,   // spread Y
                            0.25,   // spread Z
                            0.0     // speed
                    );

                } else {
                    ModCardinalComponents.SERVERCOMP.get(player).setPos(pos);
                    ModCardinalComponents.SERVERCOMP.get(player).setDimension(world.dimension());
                    world.playSound(
                            null,
                            pos,
                            SoundEvents.RESPAWN_ANCHOR_CHARGE,
                            SoundSource.BLOCKS,
                            0.5f,
                            1.0f
                    );
                    serverWorld.sendParticles(
                            new DustParticleOptions(
                                    0x00FF00, // red RGB
                                    1.0f                            // size
                            ),
                            pos.getX() + 0.5,
                            pos.getY() + 0.5,
                            pos.getZ() + 0.5,
                            8,      // particle count
                            0.25,   // spread X
                            0.25,   // spread Y
                            0.25,   // spread Z
                            0.0     // speed
                    );
                }
            } else {
                ModCardinalComponents.SERVERCOMP.get(player).setPos(pos);
                ModCardinalComponents.SERVERCOMP.get(player).setDimension(world.dimension());
                world.playSound(
                        null,
                        pos,
                        SoundEvents.RESPAWN_ANCHOR_CHARGE,
                        SoundSource.BLOCKS,
                        0.5f,
                        1.0f
                );
                serverWorld.sendParticles(
                        new DustParticleOptions(
                                0x00FF00, // red RGB
                                1.0f                            // size
                        ),
                        pos.getX() + 0.75,
                        pos.getY() + 0.75,
                        pos.getZ() + 0.75,
                        8,      // particle count
                        0.25,   // spread X
                        0.25,   // spread Y
                        0.25,   // spread Z
                        0.0     // speed
                );
            }
        }
        return super.useWithoutItem(state, world, pos, player, hit);
    }



}
