package com.art5019.art5019s_injustice.data.emissors;

import com.art5019.art5019s_injustice.data.damage.ModDamageTypes;
import com.art5019.art5019s_injustice.data.emissors.event.EmissorSelfRemovedEvent;
import com.art5019.art5019s_injustice.entity.ai.AvoidBlockPosGoal;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.art5019.art5019s_injustice.helper.MathHelper;
import com.art5019.art5019s_injustice.powers.SuperpowerService;
import com.art5019.art5019s_injustice.powers.power_types.resistances.WindWithstanding;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.breeze.Breeze;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static net.minecraft.core.particles.ParticleTypes.*;
import static net.minecraft.sounds.SoundEvents.*;

public class TornadoEmissor extends WeatherEmissor implements Mergeable {
    private float tornadoStrength;
    private double basicForce;
    private float xComponent;
    private float zComponent;

    public static final MapCodec<TornadoEmissor> TORNADO = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.LONG.fieldOf("expiryTick").forGetter(TornadoEmissor::getExpiryTick),
                    Codec.DOUBLE.fieldOf("posX").forGetter(TornadoEmissor::getPosX),
                    Codec.DOUBLE.fieldOf("posY").forGetter(TornadoEmissor::getPosY),
                    Codec.DOUBLE.fieldOf("posZ").forGetter(TornadoEmissor::getPosZ),
                    Codec.STRING.fieldOf("uuid").forGetter(TornadoEmissor::getUuid),
                    Codec.FLOAT.fieldOf("strength").forGetter(TornadoEmissor::getTornadoStrength),
                    Codec.FLOAT.fieldOf("xComponent").forGetter(TornadoEmissor::getxComponent),
                    Codec.FLOAT.fieldOf("zComponent").forGetter(TornadoEmissor::getzComponent)
            ).apply(instance, TornadoEmissor::new)
    );

    public static final StreamCodec<FriendlyByteBuf, TornadoEmissor> TORNADO_STREAM = StreamCodec.composite(
            ByteBufCodecs.LONG,
            TornadoEmissor::getExpiryTick,
            ByteBufCodecs.DOUBLE,
            TornadoEmissor::getPosX,
            ByteBufCodecs.DOUBLE,
            TornadoEmissor::getPosY,
            ByteBufCodecs.DOUBLE,
            TornadoEmissor::getPosZ,
            ByteBufCodecs.STRING_UTF8,
            TornadoEmissor::getUuid,
            ByteBufCodecs.FLOAT,
            TornadoEmissor::getTornadoStrength,
            ByteBufCodecs.FLOAT,
            TornadoEmissor::getxComponent,
            ByteBufCodecs.FLOAT,
            TornadoEmissor::getzComponent,
            TornadoEmissor::new
    );


    public TornadoEmissor(long expiryTick, double posX, double posY, double posZ, float tornadoStrength, float xComponent, float zComponent) {
        super(expiryTick, posX, posY, posZ, UUID.randomUUID().toString());
        this.xComponent = xComponent;
        this.zComponent = zComponent;
        setTornadoStrength(tornadoStrength);
    }

    public TornadoEmissor(long expiryTick, double posX, double posY, double posZ, String uuid, float tornadoStrength, float xComponent, float zComponent) {
        super(expiryTick, posX, posY, posZ, uuid);
        this.xComponent = xComponent;
        this.zComponent = zComponent;
        setTornadoStrength(tornadoStrength);
    }


    @Override
    public void handle(ServerLevel serverLevel) {
        double x = this.getPosX();
        double y = this.getPosY();
        double z = this.getPosZ();
        int si = 0;
        int vRadius = (int) (4*(tornadoStrength-1))/2;
        BlockPos middle = this.getBlockPos().offset(0,vRadius,0);
        BlockPos top = this.getBlockPos().offset(0,vRadius*2,0);
        List<Entity> entities = GeoHelper.getEntitiesAt(top, basicForce * 2, (vRadius+3)*2, serverLevel);

        List<BlockState> flavor = new ArrayList<>();
        for (int i = 0; i < Math.ceil(Math.pow(1.5,tornadoStrength)); i++) {
            BlockPos tryToBreak = GeoHelper.randomCoordinates((int) tornadoStrength, (int) (vRadius+tornadoStrength), middle);
            if (serverLevel.getBlockState(tryToBreak).getDestroySpeed(serverLevel, tryToBreak) < tornadoStrength) {
                serverLevel.sendParticles(new BlockParticleOption(BLOCK,serverLevel.getBlockState(tryToBreak)), true, true, x, y + 0 + 3 * i + si, z, 8 + i * 6, 0.1 + i * 0.8, 0.1 + i, 0.1 + i * 0.8, (double) i / 20);
                flavor.add(serverLevel.getBlockState(tryToBreak));
                serverLevel.destroyBlock(tryToBreak, true);
            }
        }
        for (int i = 0; i < tornadoStrength; i++) {
            serverLevel.sendParticles(CLOUD, true, true, x, y + 3 * i + si, z, 8 + i * 6, 0.1 + i * 0.8, 0.1 + i, 0.1 + i * 0.8, (double) i / 20);
            serverLevel.sendParticles(SMOKE, true, false, x, y + 3 * i + si, z, 2 + i, 0.1 + i * 0.8, 0.1 + i, 0.1 + i * 0.8, (double) i / 20);
            if(!flavor.isEmpty()) {
                serverLevel.sendParticles(new BlockParticleOption(BLOCK,flavor.get(Math.min(i,flavor.size()-1))), true, true, x, y + 0 + 3 * i + si, z, 8 + i * 6, 0.1 + i * 0.8, 0.1 + i, 0.1 + i * 0.8, (double) i / 20);
            }
            si += i;
        }

        if(serverLevel.getGameTime() % 16 == 0) {
            if(serverLevel.getGameTime() % 32 == 0) {
                serverLevel.playSound(null, x, y, z, BREEZE_IDLE_AIR, SoundSource.WEATHER, 3 + 2 * tornadoStrength, 0);
            }
            serverLevel.playSound(null, x,y,z, BAT_TAKEOFF, SoundSource.WEATHER, 1+2*tornadoStrength,0);
        }

        //Entity-handling
        for (Entity e : entities) {
            applyMovement(e, serverLevel);
        }

        //Self move
        Vec3 nextMove = GeoHelper.randomHCoordinates(0.1F, getVec3());
        nextMove = nextMove.add(xComponent / 20, 0, zComponent / 20);
        for (int i = (int) basicForce; i > -basicForce; i--) {
            Vec3 actualMoveCoords = nextMove.add(0, i, 0);
            BlockPos moveBlockPos = GeoHelper.Vec3ToBlockPos(actualMoveCoords);
            if (serverLevel.getBlockState(moveBlockPos).isSolid()) {
                if (!serverLevel.getBlockState(moveBlockPos.above()).isSolid()) {
                    this.moveTo(actualMoveCoords.add(0,1,0), serverLevel);
                    break;
                }
            }
        }
    }


    public float getTornadoStrength() {
        return tornadoStrength;
    }

    public void setTornadoStrength(float tornadoStrength) {
        basicForce = tornadoStrength*3;
        this.tornadoStrength = tornadoStrength;
    }

    /**
     * @return true if it shouldn't be further affected by the tornado.
     */
    private boolean specialInteraction(Entity livingEntity, double relativeForce) {
        if(livingEntity instanceof PathfinderMob mob) {
            mob.goalSelector.addGoal(1, new AvoidBlockPosGoal(mob, 1.1,50,getBlockPos(),1.05));
        }
        if(livingEntity instanceof Breeze) {
            return true;
        }
        if(livingEntity instanceof Blaze blaze) {
            blaze.hurtServer((ServerLevel) livingEntity.level(), ModDamageTypes.getAirPressureDamageSource(), (float) (relativeForce*2));
            return true;
        }
        if(livingEntity instanceof Arrow arrow) {
            arrow.setOnGround(false);
            return true;
        }
        if(livingEntity instanceof ServerPlayer sp) {
            if(SuperpowerService.hasUnlockedPower(sp, WindWithstanding.class)) {
                return true;
            } else {
                sp.hurtMarked = true;
                return false;
            }
        }
        return false;
    }

    public void applyMovement(Entity e, ServerLevel serverLevel) {
        Vec3 a = e.getPosition(0f);
        Vec3 b = this.getVec3();
        double distance = GeoHelper.horizontalDistance(a, b)+0.1;
        double relativeForce = Math.max((basicForce- distance/2)/40, 0.0);

        if(specialInteraction(e, relativeForce)) {
            return;
        }

        double rotationSpeed = relativeForce*0.4;
        double dx = GeoHelper.dx(a,b);
        double dz = GeoHelper.dz(a,b);
        double deltaMovementX = -relativeForce*(dx/ distance)+rotationSpeed*(dz/ distance);
        double deltaMovementZ = -relativeForce*(dz/ distance)-rotationSpeed*(dx/ distance);
        Vec3 vecna = new Vec3(deltaMovementX, relativeForce,deltaMovementZ);
        e.addDeltaMovement(vecna);
        if(serverLevel.getRandom().nextFloat() < 0.1) {
            e.hurtServer(serverLevel, ModDamageTypes.getAirPressureDamageSource(), (float) (relativeForce*20));
        }
    }

    @Override
    public MapCodec<? extends Emissor> type() {
        return TORNADO;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, ? extends Emissor> streamCodec() {
        return TORNADO_STREAM;
    }

    @Override
    public void evolve(int factor, ServerLevel serverLevel) {
        if(tornadoStrength + factor > 7) {
            this.setExpiryTick(getExpiryTick() + 400L * factor);
        } else {
            this.setTornadoStrength(tornadoStrength + factor);
            this.setExpiryTick(getExpiryTick() + 200L *factor);
        }
    }

    @Override
    public void devolve(int factor, ServerLevel serverLevel) {
        this.setTornadoStrength(tornadoStrength - factor);
        if(tornadoStrength == 0) {
            NeoForge.EVENT_BUS.post(new EmissorSelfRemovedEvent(this, serverLevel));
        }
    }

    public float getxComponent() {
        return xComponent;
    }

    public void setxComponent(float xComponent) {
        this.xComponent = xComponent;
    }

    public float getzComponent() {
        return zComponent;
    }

    public void setzComponent(float zComponent) {
        this.zComponent = zComponent;
    }

    public Vec2 getComponents() {
        return new Vec2(xComponent, zComponent);
    }

    @Override
    public Pair<MergeResult, ? extends Emissor> mergeWith(Mergeable b, ServerLevel serverLevel) {
        if(b instanceof TornadoEmissor other) {
            if(serverLevel.getRandom().nextFloat() < 0.5) {
                setTornadoStrength(Math.max(this.tornadoStrength, other.tornadoStrength) + 1);
                this.setExpiryTick(Math.max(this.getExpiryTick(), other.getExpiryTick()) + 400);
                Vec2 newComponents = MathHelper.normalizedVectorSum(getComponents(), other.getComponents());
                this.setxComponent(newComponents.x);
                this.setzComponent(newComponents.y);
                return new Pair<>(MergeResult.MERGED,this);
            }
            NeoForge.EVENT_BUS.post(new EmissorSelfRemovedEvent(this, serverLevel));
            return new Pair<>(MergeResult.NULLIFY,null);
        }
        return new Pair<>(MergeResult.INDEPENDENT,null);
    }

    @Override
    public double mergeDistance() {
        return basicForce*2;
    }

    @Override
    public Component getEventDialog() {
        return getEventDialog("tornado", ChatFormatting.DARK_GRAY,new Integer[]{(int) tornadoStrength, (int) getPosX(),(int)getPosY(),(int)getPosZ()});
    }
}
