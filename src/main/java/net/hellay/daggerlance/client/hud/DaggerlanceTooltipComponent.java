package net.hellay.daggerlance.client.hud;

import net.hellay.daggerlance.Daggerlance;
import net.hellay.daggerlance.init.DaggerlanceDataComponents;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.world.item.ItemStack;

public class DaggerlanceTooltipComponent implements ClientTooltipComponent {

    private final ItemStack stack;

    public DaggerlanceTooltipComponent(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public int getHeight(Font font) {
        return 0;
    }

    @Override
    public int getWidth(Font font) {
        return 0;
    }

    @Override
    public void extractImage(Font font, int x, int y, int w, int h, GuiGraphicsExtractor graphics) {
        ClientTooltipComponent.super.extractImage(font, x, y, w, h, graphics);
        int xl = x + w / 12 * 11 + 2;
        int yl = y - h / 12;
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Daggerlance.id("rune_border"),18,18, 0, 0, xl - 1, yl - 1, 18, 18);
        graphics.item(stack.getOrDefault(DaggerlanceDataComponents.DAGGERLANCE_RUNE,ItemStack.EMPTY),xl,yl);
    }

}
