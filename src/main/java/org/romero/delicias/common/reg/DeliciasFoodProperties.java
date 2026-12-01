package org.romero.delicias.common.reg;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.FoodValues;

public final class DeliciasFoodProperties {

    public static final FoodProperties GRAPES = new FoodProperties.Builder().nutrition(3).saturationModifier(0.1F).fast().build();
    public static final FoodProperties GARLIC = new FoodProperties.Builder().nutrition(1).saturationModifier(0.3F).build();
    // Similar to sweet berries in saturation and eat speed; the twist (removing negative
    // effects) is handled by OliveItem.
    public static final FoodProperties OLIVES = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).fast().build();
    public static final FoodProperties OIL_BOTTLE = new FoodProperties.Builder().alwaysEdible().nutrition(6).saturationModifier(0.1F).build();
    public static final FoodProperties BLOOD_BOTTLE = new FoodProperties.Builder().alwaysEdible().nutrition(3).saturationModifier(0.1F).effect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20), 1.0F).build();
    public static final FoodProperties CALAMARI = new FoodProperties.Builder().nutrition(2).saturationModifier(0.1F).build();
    public static final FoodProperties RAISINS = new FoodProperties.Builder().nutrition(3).saturationModifier(0.1F).fast().build();
    public static final FoodProperties RAISIN_BREAD = new FoodProperties.Builder().nutrition(6).saturationModifier(0.2F).build();
    public static final FoodProperties GARLIC_BREAD = new FoodProperties.Builder().nutrition(7).saturationModifier(0.4F).build();
    // Absorption for a few minutes
    public static final FoodProperties ALIOLI = new FoodProperties.Builder().nutrition(5).saturationModifier(0.2F).effect(new MobEffectInstance(MobEffects.ABSORPTION, 3600), 1.0F).build();
    //unique effect
    public static final FoodProperties CHORIZO = new FoodProperties.Builder().nutrition(6).saturationModifier(0.4F).build();
    public static final FoodProperties MORCILLA = new FoodProperties.Builder().nutrition(7).saturationModifier(0.6F).build();
    public static final FoodProperties CROQUETTES = new FoodProperties.Builder().nutrition(3).saturationModifier(0.6F).fast().effect(FoodValues.nourishment(FoodValues.BRIEF_DURATION), 1.0F).build();
    public static final FoodProperties POTATO_TORTILLA_SLICE = new FoodProperties.Builder().nutrition(3).saturationModifier(0.2F).build();
    //unique chorizo effect
    public static final FoodProperties CHORIZO_TORTILLA_SLICE = new FoodProperties.Builder().nutrition(3).saturationModifier(0.2F).build();
    public static final FoodProperties CHIPIRONES = new FoodProperties.Builder().nutrition(12).saturationModifier(0.8F).effect(FoodValues.nourishment(FoodValues.MEDIUM_DURATION), 1.0F).build();
    public static final FoodProperties FIDEUA = new FoodProperties.Builder().nutrition(12).saturationModifier(0.8F).effect(FoodValues.nourishment(FoodValues.MEDIUM_DURATION), 1.0F).build();
    public static final FoodProperties BLACK_RICE = new FoodProperties.Builder().nutrition(12).saturationModifier(0.8F).effect(FoodValues.nourishment(FoodValues.MEDIUM_DURATION), 1.0F).build();
    public static final FoodProperties GAZPACHO = new FoodProperties.Builder().nutrition(12).saturationModifier(0.8F).effect(FoodValues.nourishment(FoodValues.MEDIUM_DURATION), 1.0F).build();
    public static final FoodProperties PAELLA = new FoodProperties.Builder().nutrition(14).saturationModifier(0.75F).effect(FoodValues.nourishment(FoodValues.LONG_DURATION), 1.0F).build();
    public static final FoodProperties BRAVA_POTATOES = new FoodProperties.Builder().nutrition(14).saturationModifier(0.75F).effect(FoodValues.nourishment(FoodValues.LONG_DURATION), 1.0F).build();
    //Sweet heart 1 min
    public static final FoodProperties GRAPE_JUICE = new FoodProperties.Builder().alwaysEdible().build();
    //Sweet heart, tipsy intoxication
    public static final FoodProperties SANGRIA = new FoodProperties.Builder().alwaysEdible().build();
    //Sweet heart 1 min
    public static final FoodProperties GRAPE_JAM = new FoodProperties.Builder().alwaysEdible().nutrition(3).saturationModifier(0.1F).build();

    // Jamón: nourishing for at least 30 seconds
    public static final FoodProperties HAM_SLICE = new FoodProperties.Builder().nutrition(3).saturationModifier(0.6F).effect(FoodValues.nourishment(FoodValues.BRIEF_DURATION), 1.0F).build();

    // Bocatas
    public static final FoodProperties TORTILLA_SANDWICH = new FoodProperties.Builder().nutrition(7).saturationModifier(0.6F).build();
    // 1 minute of Nourishment
    public static final FoodProperties HAM_SANDWICH = new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).effect(FoodValues.nourishment(FoodValues.SHORT_DURATION), 1.0F).build();
    // Same effects as Chipirones; also removes Mining Fatigue (handled by the item class)
    public static final FoodProperties CALAMARI_SANDWICH = new FoodProperties.Builder().nutrition(12).saturationModifier(0.8F).effect(FoodValues.nourishment(FoodValues.MEDIUM_DURATION), 1.0F).build();

    // Wines are drinkable at full hunger; their effects (Tipsy, Intoxication, plus
    // Regeneration or Absorption) are applied by WineItem at drink time, because the
    // Brewin' and Chewin' effect holders are not available during static init.
    public static final FoodProperties WINE = new FoodProperties.Builder().alwaysEdible().build();
    public static final FoodProperties CIDER = new FoodProperties.Builder().alwaysEdible().build();

    private DeliciasFoodProperties() {}
}
