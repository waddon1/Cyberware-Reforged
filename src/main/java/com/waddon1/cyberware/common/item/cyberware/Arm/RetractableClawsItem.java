package com.waddon1.cyberware.common.item.cyberware.arm;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import com.waddon1.cyberware.init.ModItems;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

public class RetractableClawsItem extends CyberwareItem {
    public RetractableClawsItem(Properties p) {
        super(new Builder(p, 10, RobosurgeonBlockEntity.SLOT_HANDS)
                .maxInstall(4)
                .requires(ModItems.CYBER_ARM_LEFT, ModItems.CYBER_ARM_RIGHT));
    }

    @Override
    public void onLivingDamagePre(LivingDamageEvent.Pre event, ItemStack stack, LivingEntity wearer) {
        if (event != null && event.getSource() != null && event.getSource().getEntity() == wearer && wearer.getMainHandItem().isEmpty()) {
            float bonusDamage = 1.0f * stack.getCount();
            event.setNewDamage(event.getNewDamage() + bonusDamage);
        }
    }
}