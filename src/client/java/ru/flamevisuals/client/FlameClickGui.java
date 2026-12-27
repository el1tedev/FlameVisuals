package ru.flamevisuals.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class FlameClickGui extends Screen {
    private static final int PANEL_WIDTH = 165;
    private static final int HEADER_HEIGHT = 20;
    private static final int ITEM_HEIGHT = 18;
    private static final int TOTAL_ITEMS = 8;

    public FlameClickGui() {
        super(Component.literal("FlameVisuals GUI"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int totalHeight = HEADER_HEIGHT + TOTAL_ITEMS * ITEM_HEIGHT + 4;
        int startX = (this.width - PANEL_WIDTH) / 2;
        int startY = (this.height - totalHeight) / 2;

        graphics.fill(startX, startY, startX + PANEL_WIDTH, startY + totalHeight, 0xE6140A0A);
        graphics.fill(startX, startY, startX + PANEL_WIDTH, startY + 2, 0xFFFF5500);
        graphics.drawString(this.font, "§6§lFlame§c§lVisuals §7", startX + 8, startY + 6, 0xFFFFFFFF, true);

        for (int i = 0; i < TOTAL_ITEMS; i++) {
            int itemY = startY + HEADER_HEIGHT + i * ITEM_HEIGHT;
            boolean enabled = isModuleEnabled(i);
            boolean hovered = mouseX >= startX + 4 && mouseX <= startX + PANEL_WIDTH - 4 && mouseY >= itemY && mouseY <= itemY + ITEM_HEIGHT - 2;

            int bgColor = enabled ? 0x66FF5500 : (hovered ? 0x33FFFFFF : 0x22000000);
            graphics.fill(startX + 4, itemY, startX + PANEL_WIDTH - 4, itemY + ITEM_HEIGHT - 2, bgColor);

            if (enabled) {
                graphics.fill(startX + 4, itemY, startX + 6, itemY + ITEM_HEIGHT - 2, 0xFFFF5500);
            }

            String label = getModuleLabel(i);
            graphics.drawString(this.font, (enabled ? "§f" : "§7") + label, startX + 10, itemY + 4, 0xFFFFFFFF, true);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            double mouseX = event.x();
            double mouseY = event.y();

            int totalHeight = HEADER_HEIGHT + TOTAL_ITEMS * ITEM_HEIGHT + 4;
            int startX = (this.width - PANEL_WIDTH) / 2;
            int startY = (this.height - totalHeight) / 2;

            for (int i = 0; i < TOTAL_ITEMS; i++) {
                int itemY = startY + HEADER_HEIGHT + i * ITEM_HEIGHT;
                if (mouseX >= startX + 4 && mouseX <= startX + PANEL_WIDTH - 4 && mouseY >= itemY && mouseY <= itemY + ITEM_HEIGHT - 2) {
                    toggleModule(i);
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private String getModuleLabel(int index) {
        return switch (index) {
            case 0 -> "Optimization (Max FPS)";
            case 1 -> "Watermark (Top HUD)";
            case 2 -> "TargetHUD";
            case 3 -> "NoHurtCam";
            case 4 -> "LowFire";
            case 5 -> "FullBright";
            case 6 -> "Aspect Ratio: §6" + FlameConfig.ASPECT_NAMES[FlameConfig.aspectMode];
            case 7 -> "Sky Color: §6" + FlameConfig.SKY_NAMES[FlameConfig.skyColorIndex];
            default -> "";
        };
    }

    private boolean isModuleEnabled(int index) {
        return switch (index) {
            case 0 -> FlameConfig.optimization;
            case 1 -> FlameConfig.watermark;
            case 2 -> FlameConfig.targetHud;
            case 3 -> FlameConfig.noHurtCam;
            case 4 -> FlameConfig.lowFire;
            case 5 -> FlameConfig.fullBright;
            case 6 -> FlameConfig.aspectMode > 0;
            case 7 -> FlameConfig.skyColorIndex > 0;
            default -> false;
        };
    }

    private void toggleModule(int index) {
        switch (index) {
            case 0 -> FlameConfig.optimization = !FlameConfig.optimization;
            case 1 -> FlameConfig.watermark = !FlameConfig.watermark;
            case 2 -> FlameConfig.targetHud = !FlameConfig.targetHud;
            case 3 -> FlameConfig.noHurtCam = !FlameConfig.noHurtCam;
            case 4 -> FlameConfig.lowFire = !FlameConfig.lowFire;
            case 5 -> FlameConfig.fullBright = !FlameConfig.fullBright;
            case 6 -> FlameConfig.aspectMode = (FlameConfig.aspectMode + 1) % FlameConfig.ASPECT_NAMES.length;
            case 7 -> FlameConfig.skyColorIndex = (FlameConfig.skyColorIndex + 1) % FlameConfig.SKY_NAMES.length;
        }
    }
}
