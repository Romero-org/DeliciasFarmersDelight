package org.romero.delicias.common.item;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class EffectCuringItem extends ConsumableItem {

    private final Holder<MobEffect>[] curedEffects;

    @SafeVarargs
    public EffectCuringItem(Properties properties, Holder<MobEffect>... curedEffects) {
        super(properties, true, false);
        this.curedEffects = curedEffects;
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        for (Holder<MobEffect> effect : curedEffects) {
            consumer.removeEffect(effect);
        }
    }
}
