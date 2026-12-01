package org.romero.delicias.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import umpaz.brewinandchewin.common.registry.BnCEffects;
import vectorwing.farmersdelight.common.item.DrinkableItem;

public class WineItem extends DrinkableItem {

    public static final String AGE_TAG = "Age";
    // Aging caps at 3 extra minutes of effect
    public static final int MAX_AGE_BONUS = 3600;

    private static final int TIPSY_DURATION = 3000;      // 2:30
    private static final int INTOXICATION_DURATION = 1200; // 1:00
    private static final int REGENERATION_DURATION = 1800; // 1:30
    private static final int ABSORPTION_DURATION = 3600;   // 3:00

    private final boolean ciderStyle;

    public WineItem(Properties properties, boolean ciderStyle) {
        super(properties, true, false);
        this.ciderStyle = ciderStyle;
    }

    public static int getAge(ItemStack stack) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        return tag.getInt(AGE_TAG);
    }

    public static ItemStack withAge(ItemStack stack, int age) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        tag.putInt(AGE_TAG, age);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        return stack;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        int bonus = Math.min(getAge(stack), MAX_AGE_BONUS);
        consumer.addEffect(new MobEffectInstance(BnCEffects.TIPSY, TIPSY_DURATION + bonus));
        consumer.addEffect(new MobEffectInstance(BnCEffects.INTOXICATION, INTOXICATION_DURATION + bonus));
        if (ciderStyle) {
            consumer.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, ABSORPTION_DURATION + bonus));
        } else {
            consumer.addEffect(new MobEffectInstance(MobEffects.REGENERATION, REGENERATION_DURATION + bonus));
        }
    }
}
