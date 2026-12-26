package com.art5019.art5019s_injustice.data.emissors;

import com.art5019.art5019s_injustice.helper.EmissorHelper;
import com.art5019.art5019s_injustice.helper.GeoHelper;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.arguments.blocks.BlockInput;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.phys.Vec3;

import java.util.UUID;

import static net.minecraft.world.level.block.Block.UPDATE_ALL;
import static net.minecraft.world.level.block.Blocks.LEVER;
import static net.minecraft.world.level.block.Blocks.WATER;
import static net.minecraft.world.level.block.LiquidBlock.LEVEL;
import static net.minecraft.world.level.material.Fluids.FLOWING_WATER;

public class WaveEmissor extends WeatherEmissor {
    private float strength;
    private double xComponent;
    private double orthXComp;
    private double zComponent;
    private double orthZComp;
    private float speed;
    private static int walter = 0;

    public WaveEmissor(long expiryTick, double posX, double posY, double posZ, String uuid, float strength, float speed, double xComponent, double zComponent, double orthXComp, double orthZComp) {
        super(expiryTick, posX, posY, posZ, uuid);
        this.speed = speed;
        this.strength = strength;
        this.xComponent = xComponent;
        this.zComponent = zComponent;
        this.orthXComp = orthXComp;
        this.orthZComp = orthZComp;
    }

    public WaveEmissor(long expiryTick, double posX, double posY, double posZ, float strength, float speed, double xComponent, double zComponent, double orthXComp, double orthZComp) {
        super(expiryTick, posX, posY, posZ, UUID.randomUUID().toString());
        this.speed = speed;
        this.strength = strength;
        this.xComponent = xComponent;
        this.zComponent = zComponent;
        this.orthXComp = orthXComp;
        this.orthZComp = orthZComp;
    }

    public static final StreamCodec<FriendlyByteBuf, WaveEmissor> WAVE_STREAM = StreamCodec.composite(
            ByteBufCodecs.LONG,
            WaveEmissor::getExpiryTick,
            ByteBufCodecs.DOUBLE,
            WaveEmissor::getPosX,
            ByteBufCodecs.DOUBLE,
            WaveEmissor::getPosY,
            ByteBufCodecs.DOUBLE,
            WaveEmissor::getPosZ,
            ByteBufCodecs.STRING_UTF8,
            WaveEmissor::getUuid,
            ByteBufCodecs.FLOAT,
            WaveEmissor::getSpeed,
            ByteBufCodecs.FLOAT,
            WaveEmissor::getStrength,
            ByteBufCodecs.DOUBLE,
            WaveEmissor::getxComponent,
            ByteBufCodecs.DOUBLE,
            WaveEmissor::getzComponent,
            ByteBufCodecs.DOUBLE,
            WaveEmissor::getOrthXComp,
            ByteBufCodecs.DOUBLE,
            WaveEmissor::getOrthZComp,
            WaveEmissor::new
    );

    public static final MapCodec<WaveEmissor> WAVE = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.LONG.fieldOf("expiryTick").forGetter(WaveEmissor::getExpiryTick),
                    Codec.DOUBLE.fieldOf("posX").forGetter(WaveEmissor::getPosX),
                    Codec.DOUBLE.fieldOf("posY").forGetter(WaveEmissor::getPosY),
                    Codec.DOUBLE.fieldOf("posZ").forGetter(WaveEmissor::getPosZ),
                    Codec.STRING.fieldOf("uuid").forGetter(WaveEmissor::getUuid),
                    Codec.FLOAT.fieldOf("speed").forGetter(WaveEmissor::getSpeed),
                    Codec.FLOAT.fieldOf("strength").forGetter(WaveEmissor::getStrength),
                    Codec.DOUBLE.fieldOf("xComponent").forGetter(WaveEmissor::getxComponent),
                    Codec.DOUBLE.fieldOf("zComponent").forGetter(WaveEmissor::getzComponent),
                    Codec.DOUBLE.fieldOf("xOrth").forGetter(WaveEmissor::getOrthXComp),
                    Codec.DOUBLE.fieldOf("zOrth").forGetter(WaveEmissor::getOrthZComp)
            ).apply(instance, WaveEmissor::new)
    );

    @Override
    public MapCodec<? extends Emissor> type() {
        return WAVE;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, ? extends Emissor> streamCodec() {
        return WAVE_STREAM;
    }

    @Override
    public void evolve(int factor, ServerLevel serverLevel) {

    }

    @Override
    public void devolve(int factor, ServerLevel serverLevel) {

    }

    @Override
    public void handle(ServerLevel serverLevel) {
        float reduce = 0.01F;
        double x = getPosX();
        double y = getPosY();
        double z = getPosZ();

        int minX;
        int minZ;
        int maxX;
        int maxZ;
        if(orthXComp > 0) {
            minX = (int) (x-orthXComp*strength);
            maxX = (int) (x+orthXComp*strength);
        } else {
            minX = (int) (x+orthXComp*strength);
            maxX = (int) (x-orthXComp*strength);
        }

        if(orthZComp > 0) {
            minZ = (int) (z-orthZComp*strength);
            maxZ = (int) (z+orthZComp*strength);
        } else {
            minZ = (int) (z+orthZComp*strength);
            maxZ = (int) (z-orthZComp*strength);
        }
        for (BlockPos pos : BlockPos.betweenClosed(minX, (int) y, minZ, maxX, (int) (y+strength), maxZ)) {
            if (serverLevel.isEmptyBlock(pos)) {
                BlockState state = WATER.defaultBlockState().setValue(LEVEL,1);
                serverLevel.setBlock(pos, state, UPDATE_ALL);
            }
        }
        walter++;

        if(!serverLevel.getBlockState(getBlockPos().below()).is(WATER)) {
            reduce = 0.11F;
        }

        if(strength > reduce) {
            strength -= reduce;
        } else {
            EmissorHelper.removeEmissor(this, serverLevel);
        }

        moveTo(new Vec3(x+xComponent*speed,y,z+zComponent*speed), serverLevel);
        System.out.println("Walter: "+ strength);
        System.out.println(getBlockPos());
    }

    public double getzComponent() {
        return zComponent;
    }

    public double getxComponent() {
        return xComponent;
    }

    public float getStrength() {
        return strength;
    }

    public float getSpeed() {
        return speed;
    }

    public double getOrthZComp() {
        return orthZComp;
    }

    public double getOrthXComp() {
        return orthXComp;
    }

    @Override
    public Component getEventDialog() {
        return getEventDialog("wave", ChatFormatting.BLUE,new Integer[]{(int) getPosX(),(int)getPosY(),(int)getPosZ()});
    }
}
