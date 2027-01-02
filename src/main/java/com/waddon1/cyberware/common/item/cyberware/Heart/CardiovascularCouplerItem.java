package com.waddon1.cyberware.common.item.cyberware.heart;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;

public class CardiovascularCouplerItem extends CyberwareItem {
    public CardiovascularCouplerItem(Properties p) {
        super(new Builder(p, 5, RobosurgeonBlockEntity.SLOT_HEART)
                .maxInstall(1)
                .energy(0, 95, 0, StackingRule.STATIC));

    }
}
