package com.gniloygp5craftai.item;

import com.gniloygp5craftai.inventory.GasMaskData;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GasMaskItem extends ArmorItem {
    public GasMaskItem(Item.Properties properties) {
        super(GasMaskMaterial.GP5, ArmorItem.Type.HELMET, properties);
    }

    // Вызывается каждый тик, пока противогаз надет на голову.
    @Override
    public void onArmorTick(ItemStack stack, Level level, Player player) {
        if (!level.isClientSide) {
            GasMaskData.serverTick(stack, player);
        }
    }
}
