package com.waddon1.cyberware.common.item.cyberware.muscle;

import com.waddon1.cyberware.common.block.robosurgeon.RobosurgeonBlockEntity;
import com.waddon1.cyberware.common.item.base.BodyPartType;
import com.waddon1.cyberware.common.item.base.CyberwareItem;
import com.waddon1.cyberware.init.ModItems;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;

public class MyomerMuscleReplacementItem extends CyberwareItem {
    public MyomerMuscleReplacementItem(Properties p) {
        super(new Builder(p, 5, RobosurgeonBlockEntity.SLOT_MUSCLE)
                .maxInstall(10)
                .energy(6, 0, 0, StackingRule.LINEAR)
                .incompatible(ModItems.HUMAN_MUSCLE)
                .bodyPart(BodyPartType.MUSCLE)
                .addAttribute(Attributes.MOVEMENT_SPEED,
                        "a1b2c3d4-e5f6-7890-1234-56789abcdef0",
                        0.1,
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
                .addAttribute(Attributes.ATTACK_DAMAGE,
                        "0fedcba9-8765-4321-0987-654321fedcba",
                        0.1,
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    }

    @Override
    public boolean canToggle(ItemStack stack) {
        return true;

    }
}
