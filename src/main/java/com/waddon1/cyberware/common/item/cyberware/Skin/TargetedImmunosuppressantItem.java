package com.waddon1.cyberware.common.item.cyberware.skin;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;

public class TargetedImmunosuppressantItem extends CyberwareItem {
    public TargetedImmunosuppressantItem(Properties p) {
        super(new Builder(p, -25, RobosurgeonBlockEntity.SLOT_SKIN)
                .maxInstall(8)
                .energy(3, 0, 0, StackingRule.LINEAR));

    }
}
