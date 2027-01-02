package com.waddon1.cyberware.common.item.cyberware.arm;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;

public class FineManipulatorsItem extends CyberwareItem {
    public FineManipulatorsItem(Properties properties) {
        super(new Builder(properties, 2, RobosurgeonBlockEntity.SLOT_HANDS)
                .maxInstall(1)
        );

    }
}
