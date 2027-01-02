package com.waddon1.cyberware.common.item.cyberware.lower_organs;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;

public class InternalBatteryItem extends CyberwareItem {
    public InternalBatteryItem(Properties p) {
        super(new Builder(p, 2, RobosurgeonBlockEntity.SLOT_STOMACH)
                .maxInstall(4)
                .energy(0, 0, 3000, StackingRule.LINEAR));

    }
}
