package com.waddon1.cyberware.common.item.cyberware.lung;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.capability.CyberwareCapabilityProvider;
import com.waddon1.cyberware.common.capability.CyberwareUserData;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class HyperoxygenationBoostItem extends CyberwareItem {
    public HyperoxygenationBoostItem(Properties p) {
        super(new Builder(p, 4, RobosurgeonBlockEntity.SLOT_LUNGS)
                .maxInstall(3)
                .energy(2, 0, 0, StackingRule.LINEAR));
    }

    @Override
    public void onSystemTick(LivingEntity wearer, ItemStack stack) {
        if (wearer.isSprinting()) {
            CyberwareUserData data = wearer.getData(CyberwareCapabilityProvider.CYBERWARE_DATA.get());
            int count = stack.getCount();
            int cost = this.getEnergyConsumption(stack) * count;
            if (data.getEnergyStored() >= cost) {
                data.extractEnergy(cost, false);
                wearer.addEffect(new MobEffectInstance(MobEffects.SPEED, 25, count - 1, false, false, false));
            }
        }
    }

    @Override
    public boolean hasEnergyProperties(ItemStack stack) {
        return true;
    }
}