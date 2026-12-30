package baseclient.gg.dhyeybg.baseclient.Clickgui.component.components;

import java.util.ArrayList;

import baseclient.gg.dhyeybg.baseclient.BaseClient;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.Component;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.Frame;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.components.Sub.Checkbox;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.components.Sub.Keybind;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.components.Sub.ModuleButton;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.components.Sub.Slider;
import baseclient.gg.dhyeybg.baseclient.Clickgui.component.components.Sub.VisibleButton;
import baseclient.gg.dhyeybg.baseclient.module.Module;
import baseclient.gg.dhyeybg.baseclient.settings.Setting;
import baseclient.gg.dhyeybg.baseclient.util.AnimationUtil;
import net.lax1dude.eaglercraft.opengl.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public class Button extends Component {

    private static final int IDLE_BG = 0xFF151515;
    private static final int HOVER_BG = 0xFF292929;
    private static final int ACTIVE_BG = 0xFF3A3A3A;

    public Module mod;
    public Frame parent;
    public int offset;
    private boolean isHovered;
    private ArrayList<Component> subcomponents;
    public boolean open;
    private float hoverProgress;
    private float toggleProgress;

    public Button(Module mod, Frame parent, int offset) {
        this.mod = mod;
        this.parent = parent;
        this.offset = offset;
        this.subcomponents = new ArrayList<Component>();
        this.open = false;
        this.hoverProgress = 0.0F;
        this.toggleProgress = mod.isToggled() ? 1.0F : 0.0F;
        int optionY = offset + 12;
        ArrayList<Setting> settings = BaseClient.instance.settingsManager.getSettingsByMod(mod);
        if (settings != null) {
            for (Setting setting : settings) {
                if (setting.isCombo()) {
                    this.subcomponents.add(new ModuleButton(setting, this, mod, optionY));
                    optionY += 12;
                }
                if (setting.isSlider()) {
                    this.subcomponents.add(new Slider(setting, this, optionY));
                    optionY += 12;
                }
                if (setting.isCheck()) {
                    this.subcomponents.add(new Checkbox(setting, this, optionY));
                    optionY += 12;
                }
            }
        }
        this.subcomponents.add(new Keybind(this, optionY));
        optionY += 12;
        this.subcomponents.add(new VisibleButton(this, mod, optionY));
    }

    @Override
    public void setOff(int newOff) {
        offset = newOff;
        int optionY = offset + 12;
        for (Component component : this.subcomponents) {
            component.setOff(optionY);
            optionY += 12;
        }
    }

    @Override
    public void renderComponent() {
        int background = AnimationUtil.lerpColor(IDLE_BG, HOVER_BG, hoverProgress);
        background = AnimationUtil.lerpColor(background, ACTIVE_BG, toggleProgress);
        Gui.drawRect(parent.getX(), this.parent.getY() + this.offset,
                parent.getX() + parent.getWidth(), this.parent.getY() + 12 + this.offset, background);

        GlStateManager.pushMatrix();
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        int textColor = this.mod.isToggled() ? 0xFFFFFFFF : 0xFFB8B8B8;
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(this.mod.getName(),
                (parent.getX() + 7) * 2, (parent.getY() + offset + 2) * 2 + 4, textColor);
        if (this.subcomponents.size() > 2) {
            Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(this.open ? "−" : "+",
                    (parent.getX() + parent.getWidth() - 12) * 2,
                    (parent.getY() + offset + 2) * 2 + 4, 0xFFFFFFFF);
        }
        GlStateManager.popMatrix();

        if (this.open && !this.subcomponents.isEmpty()) {
            for (Component component : this.subcomponents) {
                component.renderComponent();
            }
            Gui.drawRect(parent.getX() + 2, parent.getY() + this.offset + 12,
                    parent.getX() + 3, parent.getY() + this.offset + ((this.subcomponents.size() + 1) * 12),
                    0xFF777777);
        }
    }

    @Override
    public int getHeight() {
        return this.open ? 12 * (this.subcomponents.size() + 1) : 12;
    }

    @Override
    public void updateComponent(int mouseX, int mouseY) {
        this.isHovered = isMouseOnButton(mouseX, mouseY);
        hoverProgress = AnimationUtil.approach(hoverProgress, this.isHovered ? 1.0F : 0.0F, 0.24F);
        toggleProgress = AnimationUtil.approach(toggleProgress, this.mod.isToggled() ? 1.0F : 0.0F, 0.20F);
        for (Component component : this.subcomponents) {
            component.updateComponent(mouseX, mouseY);
        }
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (isMouseOnButton(mouseX, mouseY) && button == 0) {
            this.mod.toggle();
        }
        if (isMouseOnButton(mouseX, mouseY) && button == 1) {
            this.open = !this.open;
            this.parent.refresh();
        }
        for (Component component : this.subcomponents) {
            component.mouseClicked(mouseX, mouseY, button);
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        for (Component component : this.subcomponents) {
            component.mouseReleased(mouseX, mouseY, mouseButton);
        }
    }

    @Override
    public void keyTyped(char typedChar, int key) {
        for (Component component : this.subcomponents) {
            component.keyTyped(typedChar, key);
        }
    }

    public boolean isMouseOnButton(int mouseX, int mouseY) {
        return mouseX > parent.getX() && mouseX < parent.getX() + parent.getWidth()
                && mouseY > this.parent.getY() + this.offset
                && mouseY < this.parent.getY() + 12 + this.offset;
    }
}
