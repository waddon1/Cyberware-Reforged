package com.waddon1.cyberware.common.item.cyberware.skin;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

public class SubdermalSpikesItem extends CyberwareItem {
    public SubdermalSpikesItem(Properties p) {
        super(new Builder(p, 5, RobosurgeonBlockEntity.SLOT_SKIN).maxInstall(1));
    }

    @Override
    public void onLivingDamagePre(LivingDamageEvent.Pre event, ItemStack stack, LivingEntity wearer) {
        if (event == null) return;
        if (event.getSource().getEntity() instanceof LivingEntity attacker) {
            if (event.getSource().getDirectEntity() != attacker) return;
            if (attacker != wearer) {
                float damageAmount = 2.0F;
                attacker.hurt(wearer.damageSources().thorns(wearer), damageAmount);
            }
        }
    }
}
