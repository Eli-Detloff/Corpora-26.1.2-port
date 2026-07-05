package corpora.modid.block.custom;

import com.mojang.serialization.MapCodec;
import corpora.modid.Corpora;
import corpora.modid.components.cardinal.ModCardinalComponents;
import io.github.apace100.origins.component.OriginComponent;
import io.github.apace100.origins.origin.Origin;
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
import org.jspecify.annotations.Nullable;

public class ServerBlock extends Block {

    public static final MapCodec<ServerBlock> CODEC = simpleCodec(ServerBlock::new);
    public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;

    private static final int SOUND_LOOP_TICKS = 40;

    public ServerBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.defaultBlockState().setValue(LIT, false));
    }

    @Override
    public MapCodec<ServerBlock> codec() {
        return CODEC;
    }

    // ------------------------------------------------------------
    // Placement
    // ------------------------------------------------------------

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean powered = context.getLevel().hasNeighborSignal(context.getClickedPos());
        return this.defaultBlockState().setValue(LIT, powered);
    }

    // ------------------------------------------------------------
    // Redstone handling (FIXED)
    // ------------------------------------------------------------

    @Override
    protected void neighborChanged(
            BlockState state,
            Level level,
            BlockPos pos,
            Block block,
            @Nullable Orientation orientation,
            boolean movedByPiston
    ) {
        if (level.isClientSide()) return;

        boolean powered = level.hasNeighborSignal(pos);
        boolean lit = state.getValue(LIT);

        if (powered != lit) {
            level.setBlock(pos, state.setValue(LIT, powered), 2);

            if (powered) {
                // start loop immediately
                level.scheduleTick(pos, this, 1);
            }
        }
    }

    // ------------------------------------------------------------
    // Looping sound tick
    // ------------------------------------------------------------

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) return;

        if (!level.hasNeighborSignal(pos)) {
            level.setBlock(pos, state.setValue(LIT, false), 2);
            return;
        }

        level.playSound(
                null,
                pos,
                SoundEvents.BEACON_AMBIENT,
                SoundSource.BLOCKS,
                0.5f,
                1.0f
        );

        level.scheduleTick(pos, this, SOUND_LOOP_TICKS);
    }

    // ------------------------------------------------------------
    // Block state definition
    // ------------------------------------------------------------

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    // ------------------------------------------------------------
    // Origin check (unchanged logic)
    // ------------------------------------------------------------

    public static boolean isMyOrigin(Player player) {
        OriginComponent component = io.github.apace100.origins.registry.ModComponents.ORIGIN.get(player);

        Identifier myOriginId = Identifier.fromNamespaceAndPath("uiorigin", "ui_origin");

        return component.getOrigins()
                .values()
                .stream()
                .anyMatch(origin -> origin.getIdentifier().equals(myOriginId));
    }

    // ------------------------------------------------------------
    // Interaction logic (unchanged behavior, cleaned slightly)
    // ------------------------------------------------------------

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level world,
            BlockPos pos,
            Player player,
            BlockHitResult hit
    ) {
        if (world.isClientSide()) return InteractionResult.SUCCESS;

        if (!isMyOrigin(player)) {
            Corpora.LOGGER.info("Denied access");
            return InteractionResult.FAIL;
        }

        Corpora.LOGGER.info("Allowed access");

        ServerLevel serverWorld = (ServerLevel) world;

        var comp = ModCardinalComponents.SERVERCOMP.get(player);

        if (comp.getPos() != null && comp.getPos().equals(pos)) {
            comp.setPos(null);
            comp.setDimension(null);

            world.playSound(null, pos,
                    SoundEvents.RESPAWN_ANCHOR_SET_SPAWN,
                    SoundSource.BLOCKS,
                    0.5f, 1.0f);

            serverWorld.sendParticles(
                    new DustParticleOptions(0xFF0000, 1.0f),
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    8, 0.25, 0.25, 0.25, 0.0
            );

        } else {
            comp.setPos(pos);
            comp.setDimension(world.dimension());

            world.playSound(null, pos,
                    SoundEvents.RESPAWN_ANCHOR_CHARGE,
                    SoundSource.BLOCKS,
                    0.5f, 1.0f);

            serverWorld.sendParticles(
                    new DustParticleOptions(0x00FF00, 1.0f),
                    pos.getX() + 0.5,
                    pos.getY() + 0.5,
                    pos.getZ() + 0.5,
                    8, 0.25, 0.25, 0.25, 0.0
            );
        }

        return InteractionResult.SUCCESS;
    }
}