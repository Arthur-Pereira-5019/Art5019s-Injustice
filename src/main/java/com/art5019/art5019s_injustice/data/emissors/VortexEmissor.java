package com.art5019.art5019s_injustice.data.emissors;

import com.art5019.art5019s_injustice.data.damage.ModDamageTypes;
import com.art5019.art5019s_injustice.data.emissors.event.EmissorSelfRemovedEvent;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.art5019.art5019s_injustice.helper.MathHelper;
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
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.breeze.Breeze;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;

import java.util.List;
import java.util.UUID;

import static net.minecraft.core.particles.ParticleTypes.*;
import static net.minecraft.sounds.SoundEvents.BAT_TAKEOFF;
import static net.minecraft.sounds.SoundEvents.BREEZE_IDLE_AIR;
import static net.minecraft.world.level.block.Blocks.WATER;

public class VortexEmissor extends WeatherEmissor implements Mergeable {
    private float vortexStrength;
    private double basicForce;

    public static final MapCodec<VortexEmissor> VORTEX = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.LONG.fieldOf("expiryTick").forGetter(VortexEmissor::getExpiryTick),
                    Codec.DOUBLE.fieldOf("posX").forGetter(VortexEmissor::getPosX),
                    Codec.DOUBLE.fieldOf("posY").forGetter(VortexEmissor::getPosY),
                    Codec.DOUBLE.fieldOf("posZ").forGetter(VortexEmissor::getPosZ),
                    Codec.STRING.fieldOf("uuid").forGetter(VortexEmissor::getUuid),
                    Codec.FLOAT.fieldOf("strength").forGetter(VortexEmissor::getVortexStrength)
            ).apply(instance, VortexEmissor::new)
    );

    public static final StreamCodec<FriendlyByteBuf, VortexEmissor> VORTEX_STREAM = StreamCodec.composite(
            ByteBufCodecs.LONG,
            VortexEmissor::getExpiryTick,
            ByteBufCodecs.DOUBLE,
            VortexEmissor::getPosX,
            ByteBufCodecs.DOUBLE,
            VortexEmissor::getPosY,
            ByteBufCodecs.DOUBLE,
            VortexEmissor::getPosZ,
            ByteBufCodecs.STRING_UTF8,
            VortexEmissor::getUuid,
            ByteBufCodecs.FLOAT,
            VortexEmissor::getVortexStrength,
            VortexEmissor::new
    );


    public VortexEmissor(long expiryTick, double posX, double posY, double posZ, float vortexStrength) {
        super(expiryTick, posX, posY, posZ, UUID.randomUUID().toString());
        setVortexStrength(vortexStrength);
    }

    public VortexEmissor(long expiryTick, double posX, double posY, double posZ, String uuid, float vortexStrength) {
        super(expiryTick, posX, posY, posZ, uuid);
        setVortexStrength(vortexStrength);
    }


    @Override
    public void handle(ServerLevel serverLevel) {
        double x = this.getPosX();
        double y = this.getPosY();
        double z = this.getPosZ();
        int si = 0;
        int vRadius = (int) (4*(vortexStrength -1))/2;
        BlockPos middle = this.getBlockPos().offset(0,vRadius,0);
        BlockPos top = this.getBlockPos().offset(0,vRadius*2,0);
        List<Entity> entities = GeoHelper.getEntitiesAt(top, basicForce * 2, (vRadius+3)*2, serverLevel);

        //Look-and-Feel and block breaking
        for (int i = 0; i < vortexStrength; i++) {
            if(!serverLevel.getBlockState(new BlockPos((int) x, (int) (y + 3 * i + si), (int) z)).is(WATER)) {
                break;
            }
            serverLevel.sendParticles(BUBBLE, true, true, x, y + 3 * i + si, z, 8 + i * 6, 0.1 + i * 0.8, 0.1 + i, 0.1 + i * 0.8, (double) i / 20);
            serverLevel.sendParticles(UNDERWATER, true, true, x, y + 3 * i + si, z, 2 + i, 0.1 + i * 0.8, 0.1 + i, 0.1 + i * 0.8, (double) i / 20);
            /*BlockPos tryToBreak = GeoHelper.randomCoordinates((int) vortexStrength, (int) (vRadius+ vortexStrength), middle);
            if (serverLevel.getBlockState(tryToBreak).getDestroySpeed(serverLevel, tryToBreak) < vortexStrength) {
                serverLevel.sendParticles(new BlockParticleOption(BLOCK,serverLevel.getBlockState(tryToBreak)), true, true, x, y + 0 + 3 * i + si, z, 8 + i * 6, 0.1 + i * 0.8, 0.1 + i, 0.1 + i * 0.8, (double) i / 20);
                serverLevel.destroyBlock(tryToBreak, true);
            }*/
            si += i;
        }
        if(serverLevel.getGameTime() % 16 == 0) {
            if(serverLevel.getGameTime() % 32 == 0) {
                serverLevel.playSound(null, x, y, z, BREEZE_IDLE_AIR, SoundSource.WEATHER, 3 + 2 * vortexStrength, 0);
            }
            serverLevel.playSound(null, x,y,z, BAT_TAKEOFF, SoundSource.WEATHER, 3+2* vortexStrength,0);
        }

        //Entity-handling
        for (Entity e : entities) {
            if(e.isInWater()) {
                applyMovement(e, serverLevel);
                if (e instanceof ServerPlayer serverPlayer) {
                    serverPlayer.hurtMarked = true;
                }
            }
        }
    }


    public float getVortexStrength() {
        return vortexStrength;
    }

    public void setVortexStrength(float vortexStrength) {
        basicForce = vortexStrength *3;
        this.vortexStrength = vortexStrength;
    }

    /**
     * @return true if it shouldn't be further affected by the tornado.
     */
    private boolean specialInteraction(Entity livingEntity, double relativeForce) {
        if(livingEntity instanceof Breeze) {
            return true;
        }
        if(livingEntity instanceof Blaze blaze) {
            blaze.hurtServer((ServerLevel) livingEntity.level(), ModDamageTypes.getTornadoDamage(), (float) (relativeForce*2));
            return true;
        }
        //if(livingEntity)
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
        Vec3 vecna = new Vec3(deltaMovementX, -relativeForce, deltaMovementZ);
        e.addDeltaMovement(vecna);
        if(serverLevel.getRandom().nextFloat() < 0.1) {
            e.hurtServer(serverLevel, ModDamageTypes.getTornadoDamage(), (float) (relativeForce*20));
        }
    }

    @Override
    public MapCodec<? extends Emissor> type() {
        return VORTEX;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, ? extends Emissor> streamCodec() {
        return VORTEX_STREAM;
    }

    @Override
    public void evolve(int factor, ServerLevel serverLevel) {
        this.setVortexStrength(vortexStrength + factor);
        this.setExpiryTick(getExpiryTick() + 200L *factor);
    }

    @Override
    public void devolve(int factor, ServerLevel serverLevel) {
        this.setVortexStrength(vortexStrength - factor);
        if(vortexStrength == 0) {
            NeoForge.EVENT_BUS.post(new EmissorSelfRemovedEvent(this, serverLevel));
        }
    }

    @Override
    public Pair<MergeResult, ? extends Emissor> mergeWith(Mergeable b, ServerLevel serverLevel) {
        if(b instanceof VortexEmissor other) {
            if(serverLevel.getRandom().nextFloat() < 0.5) {
                setVortexStrength(Math.max(this.vortexStrength, other.vortexStrength) + 1);
                this.setExpiryTick(Math.max(this.getExpiryTick(), other.getExpiryTick()) + 400);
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
    public boolean optimizedQuery() {
        return true;
    }

    @Override
    public Component getEventDialog() {
        return getEventDialog("vortex", ChatFormatting.DARK_BLUE,new Integer[]{(int) getPosX(),(int)getPosY(),(int)getPosZ()});
    }
}
