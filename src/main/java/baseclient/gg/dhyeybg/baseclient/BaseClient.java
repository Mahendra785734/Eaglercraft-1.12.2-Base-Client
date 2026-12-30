package baseclient.gg.dhyeybg.baseclient;

import baseclient.gg.dhyeybg.baseclient.Clickgui.ClickGui;
import baseclient.gg.dhyeybg.baseclient.module.Module;
import baseclient.gg.dhyeybg.baseclient.module.ModuleManager;
import baseclient.gg.dhyeybg.baseclient.settings.SettingsManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public class BaseClient {

    public static BaseClient instance;

    public static final String NAME = "Violent";
    public static final String VERSION = "v1.0.0";
    public static final int CLICKGUI_KEY = 54;

    public ModuleManager moduleManager;
    public SettingsManager settingsManager;

    public void init() {
        settingsManager = new SettingsManager();
        moduleManager = new ModuleManager();
        System.out.println("[" + NAME + "] " + VERSION + " initialised");
    }

    public void onUpdate() {
        if (moduleManager == null) return;
        for (Module module : moduleManager.getModuleList()) {
            if (module.isToggled()) module.onUpdate();
        }
    }

    public void onKey(int key) {
        if (moduleManager == null) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.currentScreen != null) return;

        if (key == CLICKGUI_KEY) {
            mc.displayGuiScreen(new ClickGui());
            return;
        }
        for (Module module : moduleManager.getModuleList()) {
            if (module.getKey() != 0 && module.getKey() == key) module.toggle();
        }
    }

    public void onRender2D() {
        if (moduleManager == null) return;
        Minecraft mc = Minecraft.getMinecraft();
        ScaledResolution resolution = new ScaledResolution(mc);

        mc.fontRendererObj.drawStringWithShadow(NAME + " " + VERSION, 2, 2, 0xFFFFFFFF);

        int y = 14;
        for (Module module : moduleManager.getModuleList()) {
            if (module.isToggled()) {
                module.onRender2D();
                if (module.visible) {
                    int width = mc.fontRendererObj.getStringWidth(module.getName());
                    mc.fontRendererObj.drawStringWithShadow(module.getName(),
                            resolution.getScaledWidth() - width - 4, y, 0xFFFFFFFF);
                    y += 11;
                }
            }
        }
    }

    public boolean onVelocity(int entityId) {
        if (moduleManager == null) return false;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || mc.player.getEntityId() != entityId) return false;
        boolean cancel = false;
        for (Module module : moduleManager.getModuleList()) {
            if (module.isToggled() && module.onVelocity(entityId)) cancel = true;
        }
        return cancel;
    }
}
