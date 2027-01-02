package com.waddon1.cyberware.common.item.cyberware.cranium;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class CranialBroadcasterItem extends CyberwareItem {
    public CranialBroadcasterItem(Properties p) {
        super(new Builder(p, 5, RobosurgeonBlockEntity.SLOT_BRAIN)
                .maxInstall(1)
                .energy(2, 0, 0, StackingRule.STATIC));
    }

    @Override
    public boolean canToggle(ItemStack stack) {
        return true;
    }

    @Override
    public void onSystemTick(LivingEntity wearer, ItemStack stack) {
    }
}
