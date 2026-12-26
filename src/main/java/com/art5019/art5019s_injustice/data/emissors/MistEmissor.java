package com.art5019.art5019s_injustice.data.emissors;

import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;
import java.util.UUID;

import static com.art5019.art5019s_injustice.effects.Effects.MIST_EFFECT;
import static net.minecraft.core.particles.ParticleTypes.CLOUD;

public class MistEmissor extends WeatherEmissor {
    private int mistRange;
    private final boolean visualEmissor;
    public static final MapCodec<MistEmissor> MIST = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.LONG.fieldOf("expiryTick").forGetter(MistEmissor::getExpiryTick),
                    Codec.DOUBLE.fieldOf("posX").forGetter(MistEmissor::getPosX),
                    Codec.DOUBLE.fieldOf("posY").forGetter(MistEmissor::getPosY),
                    Codec.DOUBLE.fieldOf("posZ").forGetter(MistEmissor::getPosZ),
                    Codec.STRING.fieldOf("uuid").forGetter(MistEmissor::getUuid),
                    Codec.INT.fieldOf("mistRange").forGetter(MistEmissor::getMistRange),
                    Codec.BOOL.fieldOf("visualEmissor").forGetter(MistEmissor::isVisualEmissor)
            ).apply(instance, MistEmissor::new)
    );

    public static final StreamCodec<FriendlyByteBuf, MistEmissor> MIST_STREAM = StreamCodec.composite(
            ByteBufCodecs.LONG,
            MistEmissor::getExpiryTick,
            ByteBufCodecs.DOUBLE,
            MistEmissor::getPosX,
            ByteBufCodecs.DOUBLE,
            MistEmissor::getPosY,
            ByteBufCodecs.DOUBLE,
            MistEmissor::getPosZ,
            ByteBufCodecs.STRING_UTF8,
            MistEmissor::getUuid,
            ByteBufCodecs.INT,
            MistEmissor::getMistRange,
            ByteBufCodecs.BOOL,
            MistEmissor::isVisualEmissor,
            MistEmissor::new
    );

    public MistEmissor(long expiryTick, double posX, double posY, double posZ, int mistRange, boolean visualEmissor) {
        super(expiryTick, posX, posY, posZ, UUID.randomUUID().toString());
        this.mistRange = mistRange;
        this.visualEmissor = visualEmissor;
    }

    public MistEmissor(long expiryTick, double posX, double posY, double posZ, String uuid, int mistRange, boolean visualEmissor) {
        super(expiryTick, posX, posY, posZ, uuid);
        this.mistRange = mistRange;
        this.visualEmissor = visualEmissor;
    }


    @Override
    public void handle(ServerLevel serverLevel) {
        if(visualEmissor) {
        serverLevel.sendParticles(CLOUD, false, true, getPosX(), getPosY(), getPosZ(), 16, 4, 4, 4, 0.1);
        }
        if(serverLevel.getRandom().nextFloat() < 0.03) {
            List<Entity> entities = GeoHelper.getEntitiesAt(this.getBlockPos(), mistRange, serverLevel);
            for (Entity entity : entities) {
                if(entity instanceof LivingEntity livingEntity) {
                    livingEntity.addEffect(new MobEffectInstance(MIST_EFFECT, 200, 0, false, false));
                }
            }
        }
    }

    public boolean isVisualEmissor() {
        return visualEmissor;
    }

    @Override
    public MapCodec<? extends Emissor> type() {
        return MIST;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, ? extends Emissor> streamCodec() {
        return MIST_STREAM;
    }

    @Override
    public void evolve(int factor, ServerLevel serverLevel) {
        mistRange += (mistRange/4)*factor;
        this.setExpiryTick(getExpiryTick() + 500L *factor);
    }

    @Override
    public void devolve(int factor, ServerLevel serverLevel) {
        mistRange -= (mistRange/4)*factor;
    }

    public int getMistRange() {
        return mistRange;
    }

    @Override
    public Component getEventDialog() {
        return getEventDialog("mist", ChatFormatting.GRAY,new Integer[]{(int) getPosX(),(int)getPosY(),(int)getPosZ()});
    }
}
