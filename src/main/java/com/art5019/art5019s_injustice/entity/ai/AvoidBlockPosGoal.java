package com.art5019.art5019s_injustice.entity.ai;//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public class AvoidBlockPosGoal extends Goal {
    protected final PathfinderMob mob;
    private final double walkSpeedModifier;
    private final double sprintSpeedModifier;
    protected BlockPos toAvoid;
    protected final float safeDist;
    protected @Nullable Path path;
    protected final PathNavigation pathNav;

    public AvoidBlockPosGoal(PathfinderMob mob, double sprintSpeedModifier, float safeDist, BlockPos toAvoid, double walkSpeedModifier) {
        this.mob = mob;
        this.sprintSpeedModifier = sprintSpeedModifier;
        this.safeDist = safeDist;
        this.pathNav = mob.getNavigation();
        this.walkSpeedModifier = walkSpeedModifier;
        this.toAvoid = toAvoid;
    }

    public boolean canUse() {
        if(this.toAvoid == null) {
            return false;
        }
        if(Math.sqrt(this.mob.blockPosition().distSqr(toAvoid)) < safeDist) {
            Vec3 pos = DefaultRandomPos.getPosAway(this.mob, 30, 10, Vec3.atLowerCornerOf(this.toAvoid));
            if (pos == null) {
                System.out.println("bateu na trave");
                return false;
            } else {
                this.path = this.pathNav.createPath(pos.x, pos.y, pos.z, 0);
                return this.path != null;
            }
        }
        return false;
    }

    public boolean canContinueToUse() {
        return !this.pathNav.isDone();
    }

    public void start() {
        this.pathNav.moveTo(this.path, this.walkSpeedModifier);
    }

    public void stop() {
        this.toAvoid = null;
    }

    public void tick() {
        if (this.mob.distanceToSqr(Vec3.atLowerCornerOf(this.toAvoid)) < (double)safeDist/2) {
            this.mob.getNavigation().setSpeedModifier(this.sprintSpeedModifier);
        } else {
            this.mob.getNavigation().setSpeedModifier(this.walkSpeedModifier);
        }

    }
}
