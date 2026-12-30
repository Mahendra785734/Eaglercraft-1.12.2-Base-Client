package baseclient.gg.dhyeybg.baseclient.Clickgui.component;

import java.util.ArrayList;

import baseclient.gg.dhyeybg.baseclient.BaseClient;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.components.Button;
import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;
import baseclient.gg.dhyeybg.baseclient.util.AnimationUtil;
import net.lax1dude.eaglercraft.opengl.GlStateManager;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;

public class Frame {

    public ArrayList<Component> components;
    public Category category;
    private boolean open;
    private int width;
    private int y;
    private int x;
    private int barHeight;
    private boolean isDragging;
    private float hoverProgress;
    private float openProgress;
    public int dragX;
    public int dragY;

    public Frame(Category cat) {
        this.components = new ArrayList<Component>();
        this.category = cat;
        this.width = 104;
        this.x = 10;
        this.y = 10;
        this.barHeight = 16;
        this.dragX = 0;
        this.open = false;
        this.isDragging = false;
        this.hoverProgress = 0.0F;
        this.openProgress = 0.0F;
        int offsetY = this.barHeight;

        for (Module module : BaseClient.instance.moduleManager.getModulesInCategory(category)) {
            Button moduleButton = new Button(module, this, offsetY);
            this.components.add(moduleButton);
            offsetY += 12;
        }
    }

    public ArrayList<Component> getComponents() {
        return components;
    }

    public void setX(int newX) {
        this.x = newX;
    }

    public void setY(int newY) {
        this.y = newY;
    }

    public void setDrag(boolean drag) {
        this.isDragging = drag;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public void renderFrame(FontRenderer fontRenderer) {
        openProgress = AnimationUtil.approach(openProgress, open ? 1.0F : 0.0F, 0.18F);
        int headerColor = AnimationUtil.lerpColor(0xFF111111, 0xFF292929, hoverProgress);
        Gui.drawRect(this.x, this.y, this.x + this.width, this.y + this.barHeight, headerColor);
        Gui.drawRect(this.x, this.y + this.barHeight - 1, this.x + this.width, this.y + this.barHeight, 0xFF777777);

        GlStateManager.pushMatrix();
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        fontRenderer.drawStringWithShadow(this.category.name(), (this.x + 7) * 2, (this.y + 4) * 2, 0xFFFFFFFF);
        fontRenderer.drawStringWithShadow(this.open ? "−" : "+",
                (this.x + this.width - 12) * 2, (this.y + 4) * 2, 0xFFFFFFFF);
        GlStateManager.popMatrix();

        if (openProgress > 0.01F) {
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, -8.0F * (1.0F - openProgress), 0.0F);
            for (Component component : components) {
                component.renderComponent();
            }
            GlStateManager.popMatrix();
        }
    }

    public void refresh() {
        int offset = this.barHeight;
        for (Component component : components) {
            component.setOff(offset);
            offset += component.getHeight();
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public void updatePosition(int mouseX, int mouseY) {
        if (this.isDragging) {
            this.setX(mouseX - dragX);
            this.setY(mouseY - dragY);
        }
        boolean hovered = isWithinHeader(mouseX, mouseY);
        hoverProgress = AnimationUtil.approach(hoverProgress, hovered ? 1.0F : 0.0F, 0.22F);
    }

    public boolean isWithinHeader(int mouseX, int mouseY) {
        return mouseX >= this.x && mouseX <= this.x + this.width
                && mouseY >= this.y && mouseY <= this.y + this.barHeight;
    }
}
