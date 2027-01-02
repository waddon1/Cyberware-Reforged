package com.waddon1.cyberware.common.item.cyberware.lower_organs;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import net.minecraft.world.item.Rarity;

public class DenseBatteryItem extends CyberwareItem {
    public DenseBatteryItem(Properties p) {
        super(new Builder(p, 5, RobosurgeonBlockEntity.SLOT_STOMACH)
                .maxInstall(1)
                .energy(0, 0, 60000, StackingRule.STATIC)
                .rarity(Rarity.RARE));

    }
}
