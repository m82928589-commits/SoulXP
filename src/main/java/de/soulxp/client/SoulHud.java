package de.soulxp.client;

import de.soulxp.SoulXP;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;

public final class SoulHud {
    private static volatile int souls;

    private SoulHud() {
    }

    public static void setSouls(int value) {
        souls = Math.max(0, value);
    }

    public static void register() {
        HudElementRegistry.addLast(SoulXP.id("soul_hud"), graphics -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player == null || minecraft.level == null) {
                return;
            }

            int x = 7;
            int y = Math.max(8, minecraft.getWindow().getGuiScaledHeight() / 2 - 43);

            // Schmale, vertikale Anzeige am linken Bildschirmrand.
            graphics.fill(x, y, x + 34, y + 88, 0xD908172B);
            graphics.fill(x, y, x + 34, y + 3, 0xFF48BFFF);
            graphics.fill(x, y, x + 3, y + 88, 0xFF168DDF);
            graphics.fill(x + 5, y + 5, x + 29, y + 83, 0x663B9DCE);

            graphics.text(minecraft.font, "S", x + 13, y + 10, 0xFFBDEBFF);
            graphics.text(minecraft.font, Integer.toString(souls), x + 7, y + 39, 0xFFFFFFFF);
            graphics.fill(x + 10, y + 65, x + 24, y + 67, 0xFF48BFFF);
            graphics.text(minecraft.font, "XP", x + 10, y + 72, 0xFF8FD9FF);
        });
    }
}
