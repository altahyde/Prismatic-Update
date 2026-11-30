package com.mateus.prismaticupdate;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class PrismaticRefractorMenu extends AbstractContainerMenu {

    private static final int MACHINE_SLOTS = 3;
    private static final int PLAYER_SLOTS = 36;

    public final PrismaticRefractorBlockEntity blockEntity;
    private final ContainerLevelAccess access;
    private final ContainerData data;

    // Lado do cliente: a posição do bloco vem num pacote do servidor
    public PrismaticRefractorMenu(int containerId, Inventory inventory, FriendlyByteBuf buf) {
        this(containerId, inventory,
                inventory.player.level().getBlockEntity(buf.readBlockPos()),
                new SimpleContainerData(3));
    }

    // Lado do servidor
    public PrismaticRefractorMenu(int containerId, Inventory inventory, BlockEntity blockEntity,
                                  ContainerData data) {
        super(ModMenus.PRISMATIC_REFRACTOR.get(), containerId);
        this.blockEntity = (PrismaticRefractorBlockEntity) blockEntity;
        this.access = ContainerLevelAccess.create(blockEntity.getLevel(), blockEntity.getBlockPos());
        this.data = data;

        // Espaços da máquina: duas entradas e uma saída
        ItemStackHandler handler = this.blockEntity.getInventory();
        addSlot(new SlotItemHandler(handler, PrismaticRefractorBlockEntity.SLOT_INPUT_A, 45, 25));
        addSlot(new SlotItemHandler(handler, PrismaticRefractorBlockEntity.SLOT_INPUT_B, 45, 47));
        addSlot(new SlotItemHandler(handler, PrismaticRefractorBlockEntity.SLOT_OUTPUT, 102, 36));

        // Inventário do jogador (3 linhas) e barra de atalhos
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            addSlot(new Slot(inventory, col, 8 + col * 18, 142));
        }

        addDataSlots(data);
    }

    // ---- Dados para a tela ----

    public int getProgress() {
        return data.get(0);
    }

    public int getMaxProgress() {
        return data.get(1);
    }

    public boolean isSunny() {
        return data.get(2) != 0;
    }

    // Largura da seta preenchida (de 0 a 24 pixels)
    public int getScaledProgress() {
        int progress = getProgress();
        int max = getMaxProgress();
        return max != 0 && progress != 0 ? progress * 24 / max : 0;
    }

    // ---- Shift + clique ----

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack copy = ItemStack.EMPTY;
        Slot slot = slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            copy = stack.copy();

            if (index < MACHINE_SLOTS) {
                // Da máquina para o inventário do jogador
                if (!moveItemStackTo(stack, MACHINE_SLOTS, MACHINE_SLOTS + PLAYER_SLOTS, true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!moveItemStackTo(stack, 0, 2, false)) {
                // Do jogador para as entradas; se não couber, troca entre inventário e atalhos
                if (index < MACHINE_SLOTS + 27) {
                    if (!moveItemStackTo(stack, MACHINE_SLOTS + 27, MACHINE_SLOTS + PLAYER_SLOTS, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (!moveItemStackTo(stack, MACHINE_SLOTS, MACHINE_SLOTS + 27, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return copy;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.PRISMATIC_REFRACTOR.get());
    }
}