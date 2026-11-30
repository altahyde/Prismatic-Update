package com.mateus.prismaticupdate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class PrismaticRefractorBlockEntity extends BlockEntity {

    // 6000 ticks = 5 minutos de sol. Para testar rápido, troque temporariamente por 200
    public static final int PROCESS_TICKS = 6000;
    public static final int SHARDS_PER_BATCH = 2;

    private boolean hasIngot;
    private boolean hasAmethyst;
    private int progress;
    private int shards;

    public PrismaticRefractorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PRISMATIC_REFRACTOR.get(), pos, state);
    }

    // ---- Entradas ----

    public boolean insertIngot() {
        if (hasIngot) {
            return false;
        }
        hasIngot = true;
        setChanged();
        return true;
    }

    public boolean insertAmethyst() {
        if (hasAmethyst) {
            return false;
        }
        hasAmethyst = true;
        setChanged();
        return true;
    }

    // ---- Clique de mão vazia: coleta os fragmentos ou mostra o estado ----

    public void interact(Player player) {
        if (shards > 0) {
            player.getInventory().placeItemBackInInventory(
                    new ItemStack(ModItems.PRISMATIC_SHARD.get(), shards));
            player.displayClientMessage(
                    Component.translatable("message.prismatic_update.refractor.collected", shards), true);
            shards = 0;
            setChanged();
            return;
        }

        String key;
        if (hasIngot && hasAmethyst) {
            key = isSunny(level, worldPosition) ? "working" : "waiting_sun";
            int percent = progress * 100 / PROCESS_TICKS;
            player.displayClientMessage(
                    Component.translatable("message.prismatic_update.refractor." + key, percent), true);
            return;
        }
        if (!hasIngot && !hasAmethyst) {
            key = "needs_both";
        } else if (!hasIngot) {
            key = "needs_ingot";
        } else {
            key = "needs_amethyst";
        }
        player.displayClientMessage(
                Component.translatable("message.prismatic_update.refractor." + key), true);
    }

    // ---- Roda a cada tick no servidor ----

    public static void serverTick(Level level, BlockPos pos, BlockState state,
                                  PrismaticRefractorBlockEntity be) {
        boolean working = be.hasIngot && be.hasAmethyst && isSunny(level, pos);

        // Acende ou apaga o bloco (muda textura e luz)
        if (state.getValue(PrismaticRefractorBlock.WORKING) != working) {
            level.setBlock(pos, state.setValue(PrismaticRefractorBlock.WORKING, working), Block.UPDATE_ALL);
        }
        if (!working) {
            return;
        }

        be.progress++;
        if (be.progress % 20 == 0) {
            be.setChanged();
        }

        // Terminou: consome as entradas e guarda os fragmentos
        if (be.progress >= PROCESS_TICKS) {
            be.hasIngot = false;
            be.hasAmethyst = false;
            be.progress = 0;
            be.shards += SHARDS_PER_BATCH;
            be.setChanged();
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.5F, 1.0F);
        }
    }

    // Dia, sem chuva, e o topo do bloco enxergando o céu
    public static boolean isSunny(Level level, BlockPos pos) {
        return level.dimensionType().hasSkyLight()
                && level.isDay()
                && !level.isRaining()
                && level.canSeeSky(pos.above());
    }

    // Quando o bloco é quebrado, devolve tudo o que estava dentro
    public void dropContents(Level level, BlockPos pos) {
        if (hasIngot) {
            Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(),
                    new ItemStack(ModItems.PRISMATIC_INGOT.get()));
        }
        if (hasAmethyst) {
            Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(),
                    new ItemStack(Items.AMETHYST_SHARD));
        }
        if (shards > 0) {
            Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(),
                    new ItemStack(ModItems.PRISMATIC_SHARD.get(), shards));
        }
    }

    // ---- Salvar e carregar com o mundo ----

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putBoolean("HasIngot", hasIngot);
        tag.putBoolean("HasAmethyst", hasAmethyst);
        tag.putInt("Progress", progress);
        tag.putInt("Shards", shards);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        hasIngot = tag.getBoolean("HasIngot");
        hasAmethyst = tag.getBoolean("HasAmethyst");
        progress = tag.getInt("Progress");
        shards = tag.getInt("Shards");
    }
}