package com.github.yimeng261.tlmattributedisplay;

import com.github.yimeng261.tlmattributedisplay.config.ModConfig;
import com.github.yimeng261.tlmattributedisplay.init.ModMenus;
import com.github.yimeng261.tlmattributedisplay.network.ModNetwork;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TlmAtrributeDisplay.MOD_ID)
public final class TlmAtrributeDisplay {
    public static final String MOD_ID = "tlm_atrribute_display";

    public TlmAtrributeDisplay() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModMenus.MENUS.register(modBus);
        ModConfig.init();
        ModNetwork.init();
    }
}
