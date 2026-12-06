
package dev.obsidian.client.gui;

import dev.obsidian.client.module.ClientModule;
import dev.obsidian.client.module.ModuleManager;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public final class ClickGuiScreen extends Screen {
    private static final int PANEL_WIDTH = 260;
    private static final int ROW_HEIGHT = 20;
    private int scroll;

    public ClickGuiScreen() {
        super(Text.literal("Obsidian Client"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = (width - PANEL_WIDTH) / 2;
        int top = 35;
        context.fill(left, top, left + PANEL_WIDTH, height - 35, 0xEE171923);
        context.fill(left, top, left + PANEL_WIDTH, top + 28, 0xFF343B58);
        context.drawText(textRenderer, "OBSIDIAN CLIENT", left + 10, top + 9, 0xFFFFFFFF, false);

        List<ClientModule> modules = ModuleManager.all();
        int y = top + 36 - scroll;
        for (ClientModule module : modules) {
            if (y >= top + 30 && y + ROW_HEIGHT <= height - 35) {
                boolean hovered = mouseX >= left + 5 && mouseX <= left + PANEL_WIDTH - 5
                        && mouseY >= y && mouseY < y + ROW_HEIGHT;
                int bg = hovered ? 0xFF3A4055 : 0xFF242938;
                context.fill(left + 5, y, left + PANEL_WIDTH - 5, y + ROW_HEIGHT - 2, bg);
                int color = module.isEnabled() ? 0xFF72E6A1 : 0xFFD5D8E2;
                context.drawText(textRenderer, module.getName(), left + 12, y + 5, color, false);
                context.drawText(textRenderer, module.isEnabled() ? "ON" : "OFF",
                        left + PANEL_WIDTH - 35, y + 5, color, false);
            }
            y += ROW_HEIGHT;
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();

        if (button == 0) {
            int left = (width - PANEL_WIDTH) / 2;
            int top = 35;
            int y = top + 36 - scroll;
            for (ClientModule module : ModuleManager.all()) {
                if (mouseX >= left + 5 && mouseX <= left + PANEL_WIDTH - 5
                        && mouseY >= y && mouseY < y + ROW_HEIGHT) {
                    module.toggle();
                    return true;
                }
                y += ROW_HEIGHT;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int maxScroll = Math.max(0, ModuleManager.all().size() * ROW_HEIGHT - (height - 110));
        scroll = Math.max(0, Math.min(maxScroll, scroll - (int) (verticalAmount * ROW_HEIGHT * 2)));
        return true;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

