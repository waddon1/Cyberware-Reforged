package com.waddon1.cyberware.common.item.cyberware.skin;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;

public class SyntheticSkinItem extends CyberwareItem {
    public SyntheticSkinItem(Properties p) {
        super(new Builder(p, 0, RobosurgeonBlockEntity.SLOT_SKIN).maxInstall(1));
    }
}
