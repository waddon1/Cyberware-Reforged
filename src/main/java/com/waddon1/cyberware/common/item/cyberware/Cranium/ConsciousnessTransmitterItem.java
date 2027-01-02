package com.waddon1.cyberware.common.item.cyberware.cranium;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import com.waddon1.cyberware.init.ModItems;

public class ConsciousnessTransmitterItem extends CyberwareItem {
    public ConsciousnessTransmitterItem(Properties p) {
        super(new Builder(p, 5, RobosurgeonBlockEntity.SLOT_BRAIN).maxInstall(1).incompatible(ModItems.CORTICAL_STACK));
    }
}
