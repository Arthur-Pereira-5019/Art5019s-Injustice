package com.art5019.art5019s_injustice.helper;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Random;

import static net.minecraft.core.particles.ParticleTypes.CLOUD;

public class GeoHelper {
    private static final Random random = new Random();

    public static boolean findBlockInRadius(BlockPos center, ServerLevel serverLevel, int radius, Block block) {
        BlockPos startingPoint = center.offset(-radius, -radius, -radius);
        if(serverLevel.getBlockState(center).is(block)) {
            return true;
        }

        for(int i = 0; i < 2*radius+1; i++) {
            startingPoint.offset(i,0,0);

            for(int j = 0; j < 2*radius+1; j++) {
                startingPoint.offset(0,j,0);
                for(int k = 0; k < 2*radius+1; k++) {
                    startingPoint.offset(0,0,k);
                    if(serverLevel.getBlockState(center).is(block)) {
                        return true;
                    }
                }
                startingPoint.offset(0,0,-(2*radius+1));
            }
            startingPoint.offset(0,-(2*radius+1),0);
        }
        return false;
    }

    public static Vec2 getComponentsDeg(double rotationDegrees) {
        double rad = Math.toRadians(rotationDegrees);
        double xComponent = -Math.sin(rad);
        double zComponent = Math.cos(rad);
        return new Vec2((float) xComponent, (float) zComponent);
    }


    public static List<Entity> getEntitiesAt(BlockPos at, double radius, ServerLevel serverLevel) {
        return serverLevel.getEntitiesOfClass(Entity.class, generateAABB(at, radius), x -> true);
    }

    public static List<Entity> getEntitiesAt(BlockPos at, double hradius, double yradius, ServerLevel serverLevel) {
        return serverLevel.getEntitiesOfClass(Entity.class, generateAABB(at, hradius, yradius), x -> true);
    }

    public static AABB generateAABB(BlockPos blockPos, double hr, double yr) {
        int x = blockPos.getX();
        int y = blockPos.getY();
        int z = blockPos.getZ();
        return new AABB(x-hr, y-yr, z-hr, x+hr, y+yr, z+hr);
    }

    public static AABB generateAABB(BlockPos blockPos, double r) {
        int x = blockPos.getX();
        int y = blockPos.getY();
        int z = blockPos.getZ();
        return new AABB(x-r, y-r, z-r, x+r, y+r, z+r);
    }

    public static double distanceBetweenPos(BlockPos a, BlockPos b) {
        double ax = a.getX();
        double bx = b.getX();

        double ay = a.getY();
        double by = b.getY();

        double az = a.getZ();
        double bz = b.getZ();

        double podx = Math.pow(bx-ax,2);
        double pody = Math.pow(by-ay,2);
        double podz = Math.pow(bz-az,2);

        return Math.sqrt(podx+pody+podz);
    }

    public static double distanceBetweenPos(Vec3 a, Vec3 b) {
        double ax = a.x();
        double bx = b.x();

        double ay = a.y();
        double by = b.y();

        double az = a.z();
        double bz = b.z();

        double podx = Math.pow(bx-ax,2);
        double pody = Math.pow(by-ay,2);
        double podz = Math.pow(bz-az,2);

        return Math.sqrt(podx+pody+podz);
    }

    public static double horizontalDistance(BlockPos a, BlockPos b) {
        double ax = a.getX();
        double bx = b.getX();
        double az = a.getZ();
        double bz = b.getZ();

        double podx = Math.pow(bx-ax,2);
        double podz = Math.pow(bz-az,2);

        return Math.sqrt(podx+podz);
    }

    public static double horizontalDistance(Vec3 a, Vec3 b) {
        double ax = a.x();
        double bx = b.x();
        double az = a.z();
        double bz = b.z();

        double podx = Math.pow(bx-ax,2);
        double podz = Math.pow(bz-az,2);

        return Math.sqrt(podx+podz);
    }

    public static double dx(BlockPos a, BlockPos b) {
        double ax = a.getX();
        double bx = b.getX();

        return ax-bx;
    }

    public static double dx(Vec3 a, Vec3 b) {
        double ax = a.x();
        double bx = b.x();

        return ax-bx;
    }

    public static double dz(BlockPos a, BlockPos b) {
        double az = a.getZ();
        double bz = b.getZ();

        return az-bz;
    }

    public static double dz(Vec3 a, Vec3 b) {
        double ax = a.z();
        double bx = b.z();

        return ax-bx;
    }

    public static Vec3 rayCastTillHit(int distance, float precision, Entity entity, ServerLevel serverLevel) {
        return rayCastTillHit(distance, precision, entity, serverLevel, ClipContext.Fluid.NONE);
    }

    public static Vec3 rayCastTillHit(int distance, float precision, Entity entity, ServerLevel serverLevel, ClipContext.Fluid fluid) {
        double scaling = 0;
        int iterations = (int) Math.ceil(distance/precision);
        int repeating = 0;
        BlockPos lastPos = null;
        for(int i = 0; i < iterations; i++) {
            BlockHitResult result = serverLevel.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(scaling)), ClipContext.Block.OUTLINE, fluid, entity));
            BlockPos resultPos = result.getBlockPos();
            if(resultPos.equals(lastPos)) {
                repeating += 1;
            } else {
                repeating = 0;
            }
            /*Due to a less than one precision resulting on multiple double values being shortened to the
            same integer value, for it to be a real repetition, the number of iterations on the same
            block position must be greater than the reciprocal of the precision, added an extra safety
            iteration.*/
            if(repeating >= (1/precision) + 1) {
                double x = resultPos.getX();
                double y = resultPos.getY();
                double z = resultPos.getZ();
                return new Vec3(x, y, z);
            }
            scaling+=precision;
            lastPos = resultPos;
        }
        return null;
    }

    public static Vec3 randomCoordinates(float cap, Vec3 origin) {
        return new Vec3(origin.x + random.nextFloat(-cap,cap),
                origin.y + random.nextFloat(-cap,cap), origin.z + random.nextFloat(-cap,cap));
    }

    public static BlockPos randomCoordinates(int cap, BlockPos origin) {
        return origin.offset(random.nextInt(-cap,cap), random.nextInt(-cap,cap), random.nextInt(-cap,cap));
    }

    public static BlockPos randomCoordinates(int cap, int hcap, BlockPos origin) {
        return origin.offset(random.nextInt(-cap,cap), random.nextInt(-hcap,hcap), random.nextInt(-cap,cap));
    }

    public static Vec3 randomHCoordinates(float cap, Vec3 origin) {
        return new Vec3(origin.x + random.nextFloat(-cap,cap),
                origin.y, origin.z + random.nextFloat(-cap,cap));
    }


    public static BlockPos Vec3ToBlockPos(Vec3 vec3) {
        return new BlockPos((int) vec3.x, (int) vec3.y, (int) vec3.z);
    }
}
