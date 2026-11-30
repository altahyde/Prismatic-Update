package com.mateus.prismaticupdate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.joml.Vector3f;

public class PrismaticRefractorBlock extends Block implements EntityBlock {

    // "funcionando" ou "parado": muda a textura, a luz e as partículas
    public static final BooleanProperty WORKING = BooleanProperty.create("working");

    public PrismaticRefractorBlock(BlockBehaviour.Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(WORKING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WORKING);
    }

    // Cria a "memória" do bloco
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PrismaticRefractorBlockEntity(pos, state);
    }

    // Liga o tick do bloco (só no servidor)
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state,
                                                                  BlockEntityType<T> type) {
        if (level.isClientSide() || type != ModBlockEntities.PRISMATIC_REFRACTOR.get()) {
            return null;
        }
        return (lvl, pos, st, blockEntity) -> PrismaticRefractorBlockEntity.serverTick(
                lvl, pos, st, (PrismaticRefractorBlockEntity) blockEntity);
    }

    // Clique com item na mão: lingote prismático ou fragmento de ametista
    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                              Player player, InteractionHand hand, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof PrismaticRefractorBlockEntity refractor)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        boolean isIngot = stack.is(ModItems.PRISMATIC_INGOT.get());
        boolean isAmethyst = stack.is(Items.AMETHYST_SHARD);
        if (!isIngot && !isAmethyst) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (!level.isClientSide()) {
            boolean inserted = isIngot ? refractor.insertIngot() : refractor.insertAmethyst();
            if (inserted) {
                stack.consume(1, player);
                level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_PLACE, SoundSource.BLOCKS, 1.0F, 1.0F);
            } else {
                player.displayClientMessage(
                        Component.translatable("message.prismatic_update.refractor.already_loaded"), true);
            }
        }
        return ItemInteractionResult.sidedSuccess(level.isClientSide());
    }

    // Clique sem item útil: coleta os fragmentos ou mostra o estado
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
                                               Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof PrismaticRefractorBlockEntity refractor) {
            refractor.interact(player);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }

    // Se o bloco for quebrado, devolve o que estava dentro
    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState,
                            boolean movedByPiston) {
        if (!state.is(newState.getBlock())
                && level.getBlockEntity(pos) instanceof PrismaticRefractorBlockEntity refractor) {
            refractor.dropContents(level, pos);
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    // Partículas coloridas subindo enquanto está funcionando
    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(WORKING)) {
            return;
        }
        for (int i = 0; i < 2; i++) {
            int rgb = Mth.hsvToRgb(random.nextFloat(), 0.8F, 1.0F);
            Vector3f color = new Vector3f(
                    ((rgb >> 16) & 255) / 255.0F,
                    ((rgb >> 8) & 255) / 255.0F,
                    (rgb & 255) / 255.0F);
            level.addParticle(new DustParticleOptions(color, 1.0F),
                    pos.getX() + 0.2 + random.nextDouble() * 0.6,
                    pos.getY() + 1.0 + random.nextDouble() * 0.3,
                    pos.getZ() + 0.2 + random.nextDouble() * 0.6,
                    0.0, 0.03, 0.0);
        }
    }
}