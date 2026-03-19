package com.github.yimeng261.tlmattributedisplay.client;

import com.github.tartaricacid.touhoulittlemaid.api.event.client.MaidContainerGuiEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.yimeng261.tlmattributedisplay.TlmAtrributeDisplay;
import com.github.yimeng261.tlmattributedisplay.client.gui.MaidAttributeScreen;
import com.github.yimeng261.tlmattributedisplay.client.gui.widget.MaidAttributeTabButton;
import com.github.yimeng261.tlmattributedisplay.network.ModNetwork;
import com.github.yimeng261.tlmattributedisplay.network.message.OpenMaidAttributeScreenMessage;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = TlmAtrributeDisplay.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class MaidGuiEventHandler {
    private static final String BUTTON_ID = TlmAtrributeDisplay.MOD_ID + ":attribute_tab";

    private MaidGuiEventHandler() {
    }

    @SubscribeEvent
    public static void onMaidGuiInit(MaidContainerGuiEvent.Init event) {
        if (event.getGui() instanceof MaidAttributeScreen) {
            return;
        }
        EntityMaid maid = event.getGui().getMaid();
        if (maid == null) {
            return;
        }
        event.addButton(BUTTON_ID, new MaidAttributeTabButton(event.getLeftPos(), event.getTopPos(), true,
                button -> ModNetwork.CHANNEL.sendToServer(new OpenMaidAttributeScreenMessage(maid.getId()))));
    }
}
