package com.art5019.art5019s_injustice.data.emissors;

import com.art5019.art5019s_injustice.helper.EntityHelper;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.common.Tags;

import java.util.List;
import java.util.Random;
import java.util.UUID;

import static com.art5019.art5019s_injustice.data.damage.ModDamageTypes.*;
import static net.minecraft.core.particles.ParticleTypes.*;
import static net.minecraft.world.damagesource.DamageTypes.IN_FIRE;

public class AcidRainEmissor extends WeatherEmissor {
    private int strength;
    public AcidRainEmissor(long expiryTick, double posX, double posY, double posZ, int strength) {
        super(expiryTick, posX, posY, posZ, UUID.randomUUID().toString());
        this.strength = strength;
    }

    public AcidRainEmissor(long expiryTick, double posX, double posY, double posZ, String uuid, int strength) {
        super(expiryTick, posX, posY, posZ, uuid);
        this.strength = strength;
    }

    @Override
    public MapCodec<? extends Emissor> type() {
        return null;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, ? extends Emissor> streamCodec() {
        return ACID_RAIN_STREAM;
    }

    public static final MapCodec<AcidRainEmissor> ACID_RAIN = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.LONG.fieldOf("expiryTick").forGetter(AcidRainEmissor::getExpiryTick),
                    Codec.DOUBLE.fieldOf("posX").forGetter(AcidRainEmissor::getPosX),
                    Codec.DOUBLE.fieldOf("posY").forGetter(AcidRainEmissor::getPosY),
                    Codec.DOUBLE.fieldOf("posZ").forGetter(AcidRainEmissor::getPosZ),
                    Codec.STRING.fieldOf("uuid").forGetter(AcidRainEmissor::getUuid),
                    Codec.INT.fieldOf("radius").forGetter(AcidRainEmissor::getStrength)
            ).apply(instance, AcidRainEmissor::new)
    );

    public static final StreamCodec<FriendlyByteBuf, AcidRainEmissor> ACID_RAIN_STREAM = StreamCodec.composite(
        ByteBufCodecs.LONG,
        AcidRainEmissor::getExpiryTick,
        ByteBufCodecs.DOUBLE,
        AcidRainEmissor::getPosX,
        ByteBufCodecs.DOUBLE,
        AcidRainEmissor::getPosY,
        ByteBufCodecs.DOUBLE,
        AcidRainEmissor::getPosZ,
        ByteBufCodecs.STRING_UTF8,
        AcidRainEmissor::getUuid,
        ByteBufCodecs.INT,
        AcidRainEmissor::getStrength,
        AcidRainEmissor::new
    );

    @Override
    public void evolve(int factor, ServerLevel serverLevel) {
        if(strength < 8) {
            strength++;
            setExpiryTick(getExpiryTick() + 200);
        }
    }

    @Override
    public void devolve(int factor, ServerLevel serverLevel) {
        if(strength > 0) {
            strength--;
        }
    }

    @Override
    public void handle(ServerLevel serverLevel) {
        BlockPos pos = this.getBlockPos();
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();


        serverLevel.sendParticles(CLOUD, true, true, x, y, z, 10 + 12*strength, 1.25 + 2*strength , 0.7 + 0.1*strength, 1.25 + 2*strength, 0);
        serverLevel.sendParticles(RAIN, true, true, x, y+0.5, z, 10 + 12*strength , 1.25 + 2*strength, 0.7 + 0.1*strength, 1.25 + 2*strength, 0);
        List<Entity> entities = GeoHelper.getEntitiesAt(pos, 1.5 + 3*strength, 5*strength, serverLevel);
        RandomSource random = serverLevel.getRandom();
        if(random.nextFloat() < 0.1) {
            for (Entity entity : entities) {
                BlockPos fixedPos = new BlockPos(entity.getBlockX(), y, entity.getBlockZ());
                if(EntityHelper.canReachHead(fixedPos, serverLevel, entity, strength * 10)) {
                    entity.hurtServer(serverLevel, getAcidDamage(), 1F*strength);
                    if(entity instanceof LivingEntity livingEntity) {
                        EntityHelper.damageArmor((int) (strength*0.5F), livingEntity);
                    }
                }
            }
        }
    }

    public int getStrength() {
        return strength;
    }

    @Override
    public Component getEventDialog() {
        return getEventDialog("acid_rain", ChatFormatting.GREEN, new Integer[]{(int) getPosX(),(int)getPosY(),(int)getPosZ()});
    }
}
