package com.art5019.art5019s_injustice.helper;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class EntityHelper {
    /**
     * Checks if the direct path of a block above an entity is unobstructed until it reaches the entity head. Used to simulate falling stuff on entities.
     */
    public static boolean canReachHead(BlockPos origin, ServerLevel serverLevel, Entity entity, int length) {
        if(entity.getBlockX() != origin.getX() || entity.getBlockZ() != origin.getZ()) {
            return false;
        }
        for (int i = 0;i < length; i++) {
            BlockPos pos = origin.offset(0,-i,0);
            BlockState blockState = serverLevel.getBlockState(pos);
            if (blockState.isSolidRender() || !blockState.getFluidState().isEmpty()) {
                return false;
            }
            if(entity.getBlockY()+(int) entity.getEyeHeight() == pos.getY()) {
                return true;
            }
        }
        return false;
    }

    public static void damageArmor(int damage, LivingEntity livingEntity) {
        ItemStack head = livingEntity.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chest = livingEntity.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack legs = livingEntity.getItemBySlot(EquipmentSlot.LEGS);
        ItemStack feet = livingEntity.getItemBySlot(EquipmentSlot.FEET);

        ItemHelper.attemptToDamageItem(head, damage);
        ItemHelper.attemptToDamageItem(chest, damage);
        ItemHelper.attemptToDamageItem(legs, damage);
        ItemHelper.attemptToDamageItem(feet, damage);
    }
}
