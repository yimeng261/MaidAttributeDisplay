package com.github.yimeng261.tlmattributedisplay.network;

import com.github.yimeng261.tlmattributedisplay.TlmAtrributeDisplay;
import com.github.yimeng261.tlmattributedisplay.network.message.OpenMaidAttributeScreenMessage;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;

public final class ModNetwork {
    private static final String VERSION = "1";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(TlmAtrributeDisplay.MOD_ID, "network"),
            () -> VERSION,
            VERSION::equals,
            VERSION::equals
    );

    private static boolean initialized;

    private ModNetwork() {
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        CHANNEL.registerMessage(
                0,
                OpenMaidAttributeScreenMessage.class,
                OpenMaidAttributeScreenMessage::encode,
                OpenMaidAttributeScreenMessage::decode,
                OpenMaidAttributeScreenMessage::handle,
                Optional.of(NetworkDirection.PLAY_TO_SERVER)
        );
    }
}
