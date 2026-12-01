package com.mateus.prismaticupdate;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = "prismatic_update")
public class OreMiningRules {

    // Identifica o nosso encantamento (o mesmo nome do arquivo .json)
    public static final ResourceKey<Enchantment> PRISMATIC_ATTUNEMENT = ResourceKey.create(
            Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath("prismatic_update", "prismatic_attunement"));

    // Roda toda vez que o jogo calcula a velocidade de quebra de um bloco
    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (!isProtectedBlock(event.getState())) {
            return; // só nos interessa o minério e o bloco prismático
        }

        Player player = event.getEntity();
        if (!canMinePrismatic(player)) {
            event.setNewSpeed(0.0F); // velocidade zero = não quebra

            // No cliente, mostra um aviso na tela (a cada 2 segundos)
            if (player.level().isClientSide() && player.tickCount % 40 == 0) {
                player.displayClientMessage(
                        Component.translatable("message.prismatic_update.need_attunement"), true);
            }
        }
    }

    // Blocos que só podem ser quebrados com a ferramenta certa
    private static boolean isProtectedBlock(BlockState state) {
        return state.is(ModBlocks.PRISMATIC_ORE.get())
                || state.is(ModBlocks.PRISMATIC_BLOCK.get());
    }

    // Pode minerar com a picareta prismática, ou com picareta de netherite sintonizada
    private static boolean canMinePrismatic(Player player) {
        ItemStack tool = player.getMainHandItem();

        // A picareta e a paxel prismáticas sempre podem
        if (tool.is(ModItems.PRISMATIC_PICKAXE.get()) || tool.is(ModItems.PRISMATIC_PAXEL.get())) {
            return true;
        }

        // A de netherite só pode se tiver a Sintonia Prismática
        if (!tool.is(Items.NETHERITE_PICKAXE)) {
            return false;
        }
        return player.level().registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .get(PRISMATIC_ATTUNEMENT)
                .map(holder -> EnchantmentHelper.getItemEnchantmentLevel(holder, tool) > 0)
                .orElse(false);
    }
}