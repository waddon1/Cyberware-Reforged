package com.waddon1.cyberware.common.item.cyberware.eye;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import com.waddon1.cyberware.init.ModItems;
import net.minecraft.world.item.ItemStack;

public class HudjackItem extends CyberwareItem {
    public HudjackItem(Properties p) {
        super(new Builder(p, 1, RobosurgeonBlockEntity.SLOT_EYES)
                .maxInstall(1)
                .requires(ModItems.CYBER_EYE)
        );

    }

    @Override
    public boolean canToggle(ItemStack stack) {
        return true;
    }
}
