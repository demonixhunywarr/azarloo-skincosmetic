package dev.skincosmetics;

import java.io.Serializable;

/** Saved to config/skincosmetics.toml */
public class Config implements Serializable {
    public enum Headwear { NONE, CROWN, TOPHAT, HALO, HORNS, CAT_EARS }
    public enum Wings { NONE, DRAGON_WINGS, ANGEL_WINGS, BUTTERFLY_WINGS }
    public enum Pet { NONE, BABY_DRAGON, CAT, FOX, PARROT }
    public enum Side { LEFT, RIGHT }
    public enum Size { SMALL, NORMAL, BIG }
    public enum Color {
        RED(0xC8232D), ORANGE(0xE17828), YELLOW(0xF0C830), GREEN(0x3CAA50), BLUE(0x4696DC),
        PURPLE(0x8C37B4), PINK(0xE65A8C), WHITE(0xF0F0F0), BLACK(0x28282E);

        public final int rgb;
        Color(int rgb) { this.rgb = rgb; }
    }

    public boolean enabled = true;
    public boolean bandana = true;
    public Color bandanaColor = Color.RED;
    public Wings wings = Wings.DRAGON_WINGS;
    public Color wingColor = Color.RED;
    public Size wingSize = Size.NORMAL;
    public boolean flap = true;
    public Pet pet = Pet.BABY_DRAGON;
    public Side petSide = Side.LEFT;
    public Headwear headwear = Headwear.NONE;
    public boolean glasses = false;
    public boolean scarf = false;
    public boolean backpack = false;
    public boolean sword = false;
    public boolean tail = false;
    public Color accessoryColor = Color.BLUE;
}
