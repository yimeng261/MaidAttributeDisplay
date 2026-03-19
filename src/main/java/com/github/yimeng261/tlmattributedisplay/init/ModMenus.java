package com.github.yimeng261.tlmattributedisplay.init;

import com.github.yimeng261.tlmattributedisplay.TlmAtrributeDisplay;
import com.github.yimeng261.tlmattributedisplay.inventory.MaidAttributeContainer;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, TlmAtrributeDisplay.MOD_ID);

    public static final RegistryObject<MenuType<MaidAttributeContainer>> MAID_ATTRIBUTE_MENU =
            MENUS.register("maid_attribute_menu", () -> MaidAttributeContainer.TYPE);

    private ModMenus() {
    }
}
