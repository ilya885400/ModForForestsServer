package com.example;

import eu.pb4.polymer.core.api.item.PolymerItem;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.UseRemainder;
import net.minecraft.world.level.Level;

import java.util.List;

public class Smetana extends Item implements PolymerItem {

    public Smetana(Properties properties) {
        super(properties);
    }

    // ✅ Правильная сигнатура согласно актуальной документации
    @Override
    public Item getPolymerItem(ItemStack itemStack, PacketContext context) {
        return Items.MILK_BUCKET;
    }
    @Override
    public void modifyBasePolymerItemStack(ItemStack out, ItemStack stack, PacketContext context, HolderLookup.Provider lookup) {
        PolymerItem.super.modifyBasePolymerItemStack(out, stack, context, lookup);
        out.set(DataComponents.CUSTOM_NAME, Component.literal("§fСметана"));
        out.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("nottooexpensive2611", "smetana"));
        out.set(DataComponents.CONSUMABLE,
                new Consumable(1.6f, ItemUseAnimation.DRINK, SoundEvents.GENERIC_EAT, true, List.of())
        );
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.DRINK;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 32;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof ServerPlayer serverPlayer) {
            serverPlayer.removeAllEffects();
        }
        if (entity instanceof Player player && !player.getAbilities().instabuild) {
            stack.shrink(1);
            if (stack.isEmpty()) {
                return new ItemStack(Items.BUCKET);
            }
            player.getInventory().add(new ItemStack(Items.BUCKET));
        }
        return stack;
    }
}