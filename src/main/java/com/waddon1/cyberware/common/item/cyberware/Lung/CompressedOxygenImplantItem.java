package com.waddon1.cyberware.common.item.cyberware.lung;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.capability.CyberwareCapabilityProvider;
import com.waddon1.cyberware.common.capability.CyberwareUserData;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import com.waddon1.cyberware.init.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class CompressedOxygenImplantItem extends CyberwareItem {
    public CompressedOxygenImplantItem(Properties p) {
        super(new Builder(p, 3, RobosurgeonBlockEntity.SLOT_LUNGS)
                .maxInstall(3)
                .requires(ModItems.HUMAN_LUNGS)
                .energy(5, 0, 0, StackingRule.LINEAR));
    }

    @Override
    public void onSystemTick(LivingEntity wearer, ItemStack stack) {
        if (wearer.getAirSupply() < wearer.getMaxAirSupply()) {
            if (wearer.tickCount % 20 == 0) {
                CyberwareUserData data = wearer.getData(CyberwareCapabilityProvider.CYBERWARE_DATA.get());
                int count = stack.getCount();
                int cost = this.getEnergyConsumption(stack) * count;
                if (data.getEnergyStored() >= cost) {
                    data.extractEnergy(cost, false);
                    int refillAmount = 15 * count;
                    int newAir = Math.min(wearer.getAirSupply() + refillAmount, wearer.getMaxAirSupply());
                    wearer.setAirSupply(newAir);
                }
            }
        }
    }
}