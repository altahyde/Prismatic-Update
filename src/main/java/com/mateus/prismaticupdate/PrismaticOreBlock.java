package com.mateus.prismaticupdate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class PrismaticOreBlock extends Block {

    // "aceso" ou "apagado", igual à redstone ore
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty AURORA = BooleanProperty.create("aurora");

    public PrismaticOreBlock(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(LIT, false).setValue(AURORA, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT, AURORA);
    }

    // Verdadeiro se for dia e alguma face do bloco enxergar o céu aberto
    private static boolean receivesSunlight(Level level, BlockPos pos) {
        if (!level.isDay()) {
            return false;
        }
        for (Direction direction : Direction.values()) {
            if (level.canSeeSky(pos.relative(direction))) {
                return true;
            }
        }
        return false;
    }

    // Quando o bloco é colocado, começa a se checar a cada 20 ticks (1 segundo)
    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide) {
            level.scheduleTick(pos, this, 20);
        }
    }

    // Acende ou apaga conforme o sol e agenda a próxima checagem
    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        boolean sunlit = receivesSunlight(level, pos);
        boolean aurora = PrismaticAuroraEvent.isActive(level);
        if (state.getValue(LIT) != sunlit || state.getValue(AURORA) != aurora) {
            level.setBlock(pos, state.setValue(LIT, sunlit).setValue(AURORA, aurora), Block.UPDATE_ALL);
        }
        level.scheduleTick(pos, this, 20);
    }

    // Garante que blocos gerados com o mundo também comecem a se checar
    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        tick(state, level, pos, random);
    }
}