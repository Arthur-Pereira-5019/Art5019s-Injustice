package com.art5019.art5019s_injustice.entity.projectile;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class HeavySnowball extends Snowball {
    private int damage = 0;

    public HeavySnowball(Level level, LivingEntity mob, ItemStack itemStack, int damage) {
        super(level, mob, itemStack);
        this.damage = damage;
    }

    public HeavySnowball(Level level, double x, double y, double z, ItemStack itemStack, int damage) {
        super(level, x, y, z, itemStack);
        this.damage = damage;
    }

    public HeavySnowball(EntityType<? extends Snowball> type, Level level, int damage) {
        super(type, level);
        this.damage = damage;
    }

    protected void onHitEntity(EntityHitResult hitResult) {
        Entity entity = hitResult.getEntity();
        int hitDamage = (entity instanceof Blaze ? 3 : 0)+damage;
        entity.hurt(this.damageSources().thrown(this, this.getOwner()), (float)hitDamage);
    }
}
