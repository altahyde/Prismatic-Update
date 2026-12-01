package com.mateus.prismaticupdate;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

public class RefractorAutomationHandler implements IItemHandler {

    private final ItemStackHandler inventory;

    public RefractorAutomationHandler(ItemStackHandler inventory) {
        this.inventory = inventory;
    }

    @Override
    public int getSlots() {
        return inventory.getSlots();
    }

    @Override
    public ItemStack getStackInSlot(int slot) {
        return inventory.getStackInSlot(slot);
    }

    // Entrada: só nos espaços de entrada, e só se a regra permitir
    @Override
    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
        if (!canAccept(slot, stack)) {
            return stack;
        }
        return inventory.insertItem(slot, stack, simulate);
    }

    // Saída: só o espaço de saída pode ser retirado
    @Override
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (slot != PrismaticRefractorBlockEntity.SLOT_OUTPUT) {
            return ItemStack.EMPTY;
        }
        return inventory.extractItem(slot, amount, simulate);
    }

    @Override
    public int getSlotLimit(int slot) {
        return inventory.getSlotLimit(slot);
    }

    @Override
    public boolean isItemValid(int slot, ItemStack stack) {
        return canAccept(slot, stack);
    }

    // Regra de entrada
    private boolean canAccept(int slot, ItemStack stack) {
        if (slot == PrismaticRefractorBlockEntity.SLOT_OUTPUT
                || !RefractorRecipes.isIngredient(stack)) {
            return false;
        }

        // Espaço já ocupado: só aceita o mesmo item
        ItemStack current = inventory.getStackInSlot(slot);
        if (!current.isEmpty()) {
            return ItemStack.isSameItemSameComponents(current, stack);
        }

        // Espaço vazio: o outro espaço está vazio ou forma uma receita com este item
        int otherSlot = slot == PrismaticRefractorBlockEntity.SLOT_INPUT_A
                ? PrismaticRefractorBlockEntity.SLOT_INPUT_B
                : PrismaticRefractorBlockEntity.SLOT_INPUT_A;
        ItemStack other = inventory.getStackInSlot(otherSlot);
        return other.isEmpty() || RefractorRecipes.find(other, stack) != null;
    }
}