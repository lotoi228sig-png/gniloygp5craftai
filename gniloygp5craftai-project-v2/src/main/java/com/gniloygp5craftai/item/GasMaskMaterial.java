package com.gniloygp5craftai.item;

import com.gniloygp5craftai.Gniloygp5craftai;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

/** Материал «брони» для противогаза: без защиты и без прочности, нужен только чтобы надевать на голову. */
public enum GasMaskMaterial implements ArmorMaterial {
    GP5;

    @Override public int getDurabilityForType(ArmorItem.Type type) { return 0; }
    @Override public int getDefenseForType(ArmorItem.Type type) { return 0; }
    @Override public int getEnchantmentValue() { return 0; }
    @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_GENERIC; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
    // текстура на голове: assets/gniloygp5craftai/textures/models/armor/gp5_layer_1.png
    @Override public String getName() { return Gniloygp5craftai.MOD_ID + ":gp5"; }
    @Override public float getToughness() { return 0.0f; }
    @Override public float getKnockbackResistance() { return 0.0f; }
}
