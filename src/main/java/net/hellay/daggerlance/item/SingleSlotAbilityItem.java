package net.hellay.daggerlance.item;

import net.hellay.daggerlance.init.DaggerlanceDataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;


// All rights reserved (C) InfinityFarzad


public class SingleSlotAbilityItem extends Item {

    public SingleSlotAbilityItem(Properties settings) {
        super(settings.component(DaggerlanceDataComponents.DAGGERLANCE_RUNE, ItemStack.EMPTY));
    }

    // remember to comment your code so you don't come back in December and get flash banged
    public boolean overrideOtherStackedOnMe(ItemStack stack, ItemStack otherStack, Slot slot, ClickAction clickType, Player player, SlotAccess cursorStack) {
        ItemStack stored = stack.getOrDefault(DaggerlanceDataComponents.DAGGERLANCE_RUNE, ItemStack.EMPTY);
        if (slot.getItem().get(DaggerlanceDataComponents.DAGGERLANCE_RUNE) == null || !slot.allowModification(player)) {
            return false;
        } else {
            if (!player.getCooldowns().isOnCooldown(stack)) {
                if (stored.isEmpty() && !cursorStack.get().isEmpty() && clickType.equals(ClickAction.PRIMARY) && canAcceptItem(cursorStack.get())) { // putting items into the stored item slot :
                    stack.set(DaggerlanceDataComponents.DAGGERLANCE_RUNE, cursorStack.get().copyWithCount(1));
                    ItemStack newStack = cursorStack.get();
                    cursorStack.set(newStack.copyWithCount(newStack.count() - 1));


                    onContentChanged(player);
                    playSlotEmptySound(player,stack);
                    player.getCooldowns().addCooldown(stack, 10);
                    return true;
                } else if (!stored.isEmpty() && cursorStack.get().isEmpty() && clickType == ClickAction.SECONDARY) { // taking items out of the stored item slot
                    cursorStack.set(stored);
                    stack.set(DaggerlanceDataComponents.DAGGERLANCE_RUNE, ItemStack.EMPTY);
                    onContentChanged(player);
                    playSlotingSound(player,stack);
                    player.getCooldowns().addCooldown(stack, 10);
                    return true;
                }
            }
            return false;
        }
    }

    public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction clickType, Player player) {
        ItemStack stored = stack.getOrDefault(DaggerlanceDataComponents.DAGGERLANCE_RUNE, ItemStack.EMPTY);
        if (slot.getItem().get(DaggerlanceDataComponents.DAGGERLANCE_RUNE) == null) {
            return false;
        } else {
            if (stored.isEmpty() && clickType.equals(ClickAction.SECONDARY)) {
                return true;
            } else if (!stored.isEmpty() && clickType.equals(ClickAction.PRIMARY)) {
                return true;
            } else {
                return super.overrideStackedOnOther(stack, slot, clickType, player);
            }
        }
    }

    @Override
    public boolean isFoil(ItemStack itemStack) {
        return super.isFoil(itemStack) || itemStack.getOrDefault(DaggerlanceDataComponents.DAGGERLANCE_RUNE,ItemStack.EMPTY) != ItemStack.EMPTY;
    }

    private static void playSlotEmptySound(Entity entity, ItemStack stack) {
        entity.playSound(SoundEvents.STONE_PLACE, 1.0F, 1.0F);
        entity.playSound(SoundEvents.ANCIENT_DEBRIS_BREAK, 1.0F, 1.0F);
        entity.playSound(SoundEvents.ENCHANTMENT_TABLE_USE);
    }

    private static void playSlotingSound(Entity entity, ItemStack stack) {
        entity.playSound(SoundEvents.ANCIENT_DEBRIS_BREAK, 1.0F, 1.0F);
        entity.playSound(SoundEvents.SCULK_BLOCK_PLACE, 1.0F, 1.0F);
        entity.playSound(SoundEvents.ENCHANTMENT_TABLE_USE);
    }

    private void onContentChanged(Player user) {
        AbstractContainerMenu screenHandler = user.containerMenu;
        screenHandler.slotsChanged(user.getInventory());

    }

    public static String getRune(ItemStack stack) {
        return stack.getOrDefault(DaggerlanceDataComponents.DAGGERLANCE_RUNE,ItemStack.EMPTY).getOrDefault(DaggerlanceDataComponents.DAGGERLANCE_RUNE_DATA, "empty");
    }

    public static boolean hasRune(String rune, ItemStack stack) {
        return getRune(stack).equals(rune);
    }

    public boolean canAcceptItem(ItemStack stack) {
        return stack.has(DaggerlanceDataComponents.DAGGERLANCE_RUNE_DATA);
    }
}