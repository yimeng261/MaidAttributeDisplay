package com.github.yimeng261.tlmattributedisplay.config;

import com.github.yimeng261.tlmattributedisplay.TlmAtrributeDisplay;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig.Type;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;

public final class ModConfig {
    public static final ForgeConfigSpec CLIENT_SPEC;
    public static final Client CLIENT;
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final Common COMMON;

    static {
        Pair<Client, ForgeConfigSpec> clientPair = new ForgeConfigSpec.Builder().configure(Client::new);
        CLIENT = clientPair.getLeft();
        CLIENT_SPEC = clientPair.getRight();

        Pair<Common, ForgeConfigSpec> commonPair = new ForgeConfigSpec.Builder().configure(Common::new);
        COMMON = commonPair.getLeft();
        COMMON_SPEC = commonPair.getRight();
    }

    private ModConfig() {
    }

    public static void init() {
        ModLoadingContext context = ModLoadingContext.get();
        context.registerConfig(Type.CLIENT, CLIENT_SPEC, TlmAtrributeDisplay.MOD_ID + "-client.toml");
        context.registerConfig(Type.COMMON, COMMON_SPEC, TlmAtrributeDisplay.MOD_ID + "-common.toml");
    }

    public static final class Client {
        public final ForgeConfigSpec.IntValue attributeLinePerPage;
        public final ForgeConfigSpec.ConfigValue<List<? extends String>> favoriteAttributes;

        private Client(ForgeConfigSpec.Builder builder) {
            attributeLinePerPage = builder
                    .comment("Number of maid attribute lines shown on one page.")
                    .defineInRange("attributeLinePerPage", 7, 1, 7);
            favoriteAttributes = builder
                    .comment("Favorited maid attributes stored as registry ids.")
                    .defineListAllowEmpty(List.of("favoriteAttributes"), List::of,
                            value -> value instanceof String id && ResourceLocation.tryParse(id) != null);
        }
    }

    public static final class Common {
        public final ForgeConfigSpec.BooleanValue generateAllAttributes;
        public final ForgeConfigSpec.BooleanValue generateAllAttributesHideUnchanged;

        private Common(ForgeConfigSpec.Builder builder) {
            generateAllAttributes = builder
                    .comment("Show all registered attributes owned by the maid, not only the default curated list.")
                    .define("generateAllAttributes", false);
            generateAllAttributesHideUnchanged = builder
                    .comment("When generateAllAttributes is enabled, hide attributes that still match their default values and have no modifiers.")
                    .define("generateAllAttributesHideUnchanged", false);
        }
    }
}
