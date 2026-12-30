package baseclient.gg.dhyeybg.baseclient.Clickgui;

import java.io.IOException;
import java.util.ArrayList;

import baseclient.gg.dhyeybg.baseclient.Clickgui.component.Component;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.Frame;
import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.util.AnimationUtil;
import net.lax1dude.eaglercraft.opengl.GlStateManager;
import net.minecraft.client.gui.GuiScreen;

public class ClickGui extends GuiScreen {

    public static ArrayList<Frame> frames;
    public static int color = 0xFF111111;
    private float entranceProgress;

    public ClickGui() {
        frames = new ArrayList<Frame>();
        entranceProgress = 0.0F;
        for (Category category : Category.values()) {
            frames.add(new Frame(category));
        }
    }

    @Override
    public void initGui() {
        int index = 0;
        for (Frame frame : frames) {
            frame.setX(10 + (index % 4) * (frame.getWidth() + 5));
            frame.setY(10 + (index / 4) * 180);
            index++;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        entranceProgress = AnimationUtil.approach(entranceProgress, 1.0F, 0.16F);
        this.drawDefaultBackground();

        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, (1.0F - entranceProgress) * 14.0F, 0.0F);
        for (Frame frame : frames) {
            frame.renderFrame(this.fontRendererObj);
            frame.updatePosition(mouseX, mouseY);
            for (Component component : frame.getComponents()) {
                component.updateComponent(mouseX, mouseY);
            }
        }
        GlStateManager.popMatrix();
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        for (Frame frame : frames) {
            if (frame.isWithinHeader(mouseX, mouseY) && mouseButton == 0) {
                frame.setDrag(true);
                frame.dragX = mouseX - frame.getX();
                frame.dragY = mouseY - frame.getY();
            }
            if (frame.isWithinHeader(mouseX, mouseY) && mouseButton == 1) {
                frame.setOpen(!frame.isOpen());
            }
            if (frame.isOpen()) {
                for (Component component : frame.getComponents()) {
                    component.mouseClicked(mouseX, mouseY, mouseButton);
                }
            }
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        for (Frame frame : frames) {
            if (frame.isOpen() && keyCode != 1) {
                for (Component component : frame.getComponents()) {
                    component.keyTyped(typedChar, keyCode);
                }
            }
        }
        if (keyCode == 1) {
            this.mc.displayGuiScreen(null);
        }
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        for (Frame frame : frames) {
            frame.setDrag(false);
        }
        for (Frame frame : frames) {
            if (frame.isOpen()) {
                for (Component component : frame.getComponents()) {
                    component.mouseReleased(mouseX, mouseY, state);
                }
            }
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return true;
    }
}
