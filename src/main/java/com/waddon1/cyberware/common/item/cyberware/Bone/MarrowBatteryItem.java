package com.waddon1.cyberware.common.item.cyberware.bone;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;

public class MarrowBatteryItem extends CyberwareItem {
    public MarrowBatteryItem(Properties p) {
        super(new Builder(p, 2, RobosurgeonBlockEntity.SLOT_BONES)
                .maxInstall(1)
                .energy(0, 0, 1000, StackingRule.STATIC));

    }
}
