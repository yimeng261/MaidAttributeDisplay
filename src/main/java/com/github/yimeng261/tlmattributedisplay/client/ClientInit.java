package com.github.yimeng261.tlmattributedisplay.client;

import com.github.yimeng261.tlmattributedisplay.TlmAtrributeDisplay;
import com.github.yimeng261.tlmattributedisplay.client.gui.MaidAttributeScreen;
import com.github.yimeng261.tlmattributedisplay.init.ModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = TlmAtrributeDisplay.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientInit {
    private ClientInit() {
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> MenuScreens.register(ModMenus.MAID_ATTRIBUTE_MENU.get(), MaidAttributeScreen::new));
    }
}
