package com.art5019.art5019s_injustice.data.emissors.event;

import com.art5019.art5019s_injustice.data.emissors.Emissor;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.Event;

public class EmissorUpdatedStateEvent extends EmissorEvent {

    public EmissorUpdatedStateEvent(Emissor emissor, ServerLevel serverLevel) {
        super(emissor, serverLevel);
    }
}
