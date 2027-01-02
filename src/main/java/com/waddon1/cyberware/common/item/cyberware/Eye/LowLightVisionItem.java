package com.waddon1.cyberware.common.item.cyberware.eye;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import com.waddon1.cyberware.init.ModItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class LowLightVisionItem extends CyberwareItem {
    public LowLightVisionItem(Properties p) {
        super(new Builder(p, 2, RobosurgeonBlockEntity.SLOT_EYES)
                .maxInstall(1)
                .energy(2, 0, 0, StackingRule.STATIC)
                .requires(ModItems.CYBER_EYE)
        );
    }

    @Override
    public boolean canToggle(ItemStack stack) {
        return true;
    }

    @Override
    public int getEnergyConsumption(ItemStack stack) {
        return isActive(stack) ? super.getEnergyConsumption(stack) : 0;
    }

    @Override
    public void onSystemTick(LivingEntity wearer, ItemStack stack) {
        if (isActive(stack)) {
            wearer.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 2, 0, false, false));
        }
    }
}
