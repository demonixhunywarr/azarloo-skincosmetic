package dev.skincosmetics;

import net.minecraft.client.gui.screens.Screen;
import net.uku3lig.ukulib.config.option.CyclingOption;
import net.uku3lig.ukulib.config.option.WidgetCreator;
import net.uku3lig.ukulib.config.screen.AbstractConfigScreen;

public class CosmeticScreen extends AbstractConfigScreen<Config> {
    public CosmeticScreen(Screen parent) {
        super("skincosmetics.title", parent, SkinCosmetics.CONFIG);
    }

    @Override
    protected WidgetCreator[] getWidgets(Config c) {
        return new WidgetCreator[]{
                toggle("enabled", c.enabled, v -> c.enabled = v),
                toggle("flap", c.flap, v -> c.flap = v),
                toggle("bandana", c.bandana, v -> c.bandana = v),
                CyclingOption.ofEnum("skincosmetics.bandanaColor", Config.Color.class, c.bandanaColor, v -> c.bandanaColor = v),
                CyclingOption.ofEnum("skincosmetics.wings", Config.Wings.class, c.wings, v -> c.wings = v),
                CyclingOption.ofEnum("skincosmetics.wingColor", Config.Color.class, c.wingColor, v -> c.wingColor = v),
                CyclingOption.ofEnum("skincosmetics.wingSize", Config.Size.class, c.wingSize, v -> c.wingSize = v),
                CyclingOption.ofEnum("skincosmetics.headwear", Config.Headwear.class, c.headwear, v -> c.headwear = v),
                CyclingOption.ofEnum("skincosmetics.pet", Config.Pet.class, c.pet, v -> c.pet = v),
                CyclingOption.ofEnum("skincosmetics.petSide", Config.Side.class, c.petSide, v -> c.petSide = v),
                toggle("glasses", c.glasses, v -> c.glasses = v),
                toggle("scarf", c.scarf, v -> c.scarf = v),
                toggle("backpack", c.backpack, v -> c.backpack = v),
                toggle("sword", c.sword, v -> c.sword = v),
                toggle("tail", c.tail, v -> c.tail = v),
                CyclingOption.ofEnum("skincosmetics.accessoryColor", Config.Color.class, c.accessoryColor, v -> c.accessoryColor = v),
        };
    }

    private static WidgetCreator toggle(String key, boolean value, java.util.function.Consumer<Boolean> setter) {
        return CyclingOption.ofBoolean("skincosmetics." + key, value, setter);
    }
}
