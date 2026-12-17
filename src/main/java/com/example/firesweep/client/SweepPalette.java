package com.example.firesweep.client;

public final class SweepPalette {
    public record Tint(String name, float red, float green, float blue) {}

    private static final Tint[] COLORS = {
        new Tint("Fire Orange", 1.00F, 0.34F, 0.035F),
        new Tint("Red",         1.00F, 0.035F, 0.025F),
        new Tint("Blue",        0.10F, 0.38F, 1.00F),
        new Tint("Green",       0.08F, 0.90F, 0.20F)
    };

    private static int selected = 0;

    private SweepPalette() {}

    public static Tint current() {
        return COLORS[selected];
    }

    public static Tint next() {
        selected = (selected + 1) % COLORS.length;
        return current();
    }
}
