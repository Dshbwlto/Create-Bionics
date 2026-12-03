package net.dshbwlto.createbionics.Util;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class BionicsNetworking {

    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playBidirectional(
                BionicsPartEntityMessage.ID,
                BionicsPartEntityMessage.CODEC,
                BionicsPartEntityMessage::handle
        );
    }
}
