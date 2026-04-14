package com.example;

import eu.pb4.polymer.core.api.item.PolymerItem;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.item.ItemUseAnimation;

public class Smetana extends Item implements PolymerItem {


    public Smetana(Properties properties) {
        super(properties);
    }

    // В новых версиях возвращается UseAnim (проверь импорт ниже)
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
        // В 26.1.1 метод может называться по-разному, это самый надежный способ:
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (entity instanceof ServerPlayer serverPlayer) {
            serverPlayer.removeAllEffects();
        }

        if (entity instanceof Player player && !player.getAbilities().instabuild) {
            // В 26.1.1 метод shrink заменили на consume в некоторых контекстах
            stack.shrink(1);
            if (stack.isEmpty()) {
                return new ItemStack(Items.BUCKET);
            }
            player.getInventory().add(new ItemStack(Items.BUCKET));
        }
        return stack;
    }

    @Override
    public Item getPolymerItem(ItemStack itemStack, PacketContext packetContext) {
        return Items.MILK_BUCKET;
    }
    @Override
    public ItemStack getPolymerItemStack(ItemStack itemStack, TooltipFlag tooltipType, PacketContext context, HolderLookup.Provider lookup) {
        ItemStack stack = PolymerItem.super.getPolymerItemStack(itemStack, tooltipType, context, lookup);
        // Устанавливаем название, которое увидят ВСЕ
        stack.set(DataComponents.CUSTOM_NAME, Component.literal("§fСметана"));
        return stack;
    }

//
//    @Override
//    public ItemStack getPolymerItemStack(ItemStack itemStack, TooltipFlag tooltipType, PacketContext context, HolderLookup.Provider lookup) {
//        ItemStack stack = PolymerItem.super.getPolymerItemStack(itemStack, tooltipType, context, lookup);
//
//        // Название
//        stack.set(DataComponents.CUSTOM_NAME, Component.literal("§fСметана"));
//
//        return stack;
//    }



}