package com.mateus.prismaticupdate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;

public class PrismaticRefractorBlockEntity extends BlockEntity implements MenuProvider {

    public static final int SLOT_INPUT_A = 0;
    public static final int SLOT_INPUT_B = 1;
    public static final int SLOT_OUTPUT = 2;

    // Os 3 espaços da máquina
    private final ItemStackHandler inventory = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            // A saída só recebe itens da própria máquina; as entradas aceitam só ingredientes
            return slot != SLOT_OUTPUT && RefractorRecipes.isIngredient(stack);
        }
    };

    // O que funis e tubos enxergam (com as regras de automação)
    private final RefractorAutomationHandler automationHandler = new RefractorAutomationHandler(inventory);

    private int progress;     // ticks de sol acumulados
    private int maxProgress;  // ticks necessários para a receita atual
    private boolean sunny;    // está recebendo sol agora?

    // Dados enviados para a tela (progresso, total e sol)
    private final ContainerData dataAccess = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> progress;
                case 1 -> maxProgress;
                case 2 -> sunny ? 1 : 0;
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> maxProgress = value;
                case 2 -> sunny = value != 0;
                default -> { }
            }
        }

        @Override
        public int getCount() {
            return 3;
        }
    };

    public PrismaticRefractorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PRISMATIC_REFRACTOR.get(), pos, state);
    }

    public ItemStackHandler getInventory() {
        return inventory;
    }

    public RefractorAutomationHandler getAutomationHandler() {
        return automationHandler;
    }

    // ---- Roda a cada tick no servidor ----

    public static void serverTick(Level level, BlockPos pos, BlockState state,
                                  PrismaticRefractorBlockEntity be) {
        be.sunny = isSunny(level, pos);

        RefractorRecipes.Recipe recipe = RefractorRecipes.find(
                be.inventory.getStackInSlot(SLOT_INPUT_A),
                be.inventory.getStackInSlot(SLOT_INPUT_B));
        boolean canWork = recipe != null && be.canOutput(recipe);
        be.maxProgress = canWork ? recipe.ticks() : 0;

        // Acende ou apaga o bloco (muda textura, luz e partículas)
        boolean working = canWork && be.sunny;
        if (state.getValue(PrismaticRefractorBlock.WORKING) != working) {
            level.setBlock(pos, state.setValue(PrismaticRefractorBlock.WORKING, working), Block.UPDATE_ALL);
        }

        if (!canWork) {
            if (be.progress != 0) {
                be.progress = 0;
                be.setChanged();
            }
            return;
        }
        if (!working) {
            return; // sem sol: pausa e mantém o progresso
        }

        be.progress++;
        if (be.progress % 20 == 0) {
            be.setChanged();
        }

        // Terminou: gasta uma unidade de cada entrada e entrega o resultado
        if (be.progress >= recipe.ticks()) {
            be.craft(recipe);
            be.progress = 0;
            be.setChanged();
            level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.5F, 1.0F);
        }
    }

    // A saída aguenta mais esse resultado?
    private boolean canOutput(RefractorRecipes.Recipe recipe) {
        ItemStack output = inventory.getStackInSlot(SLOT_OUTPUT);
        if (output.isEmpty()) {
            return true;
        }
        return output.is(recipe.result().get())
                && output.getCount() + recipe.resultCount() <= output.getMaxStackSize();
    }

    private void craft(RefractorRecipes.Recipe recipe) {
        inventory.extractItem(SLOT_INPUT_A, 1, false);
        inventory.extractItem(SLOT_INPUT_B, 1, false);

        ItemStack output = inventory.getStackInSlot(SLOT_OUTPUT).copy();
        if (output.isEmpty()) {
            output = new ItemStack(recipe.result().get(), recipe.resultCount());
        } else {
            output.grow(recipe.resultCount());
        }
        inventory.setStackInSlot(SLOT_OUTPUT, output);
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
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (!stack.isEmpty()) {
                Containers.dropItemStack(level, pos.getX(), pos.getY(), pos.getZ(), stack);
            }
        }
    }

    // ---- Janela da máquina ----

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.prismatic_update.prismatic_refractor");
    }

    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new PrismaticRefractorMenu(containerId, playerInventory, this, dataAccess);
    }

    // ---- Salvar e carregar com o mundo ----

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", inventory.serializeNBT(registries));
        tag.putInt("Progress", progress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        progress = tag.getInt("Progress");
    }
}