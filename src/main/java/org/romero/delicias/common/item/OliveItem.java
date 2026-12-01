package org.romero.delicias.common.item;

import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import vectorwing.farmersdelight.common.item.ConsumableItem;

public class OliveItem extends ConsumableItem {

    public OliveItem(Properties properties) {
        super(properties, true, false);
    }

    @Override
    public void affectConsumer(ItemStack stack, Level level, LivingEntity consumer) {
        consumer.removeEffect(MobEffects.WEAKNESS);
        consumer.removeEffect(MobEffects.UNLUCK);
    }
}
