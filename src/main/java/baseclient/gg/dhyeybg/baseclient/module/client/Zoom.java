package baseclient.gg.dhyeybg.baseclient.module.client;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;

/** Client-side zoom that restores the user's original FOV when disabled. */
public class Zoom extends Module {

    private float previousFov;

    public Zoom() {
        super("Zoom", "Temporarily narrows the field of view", Category.CLIENT);
    }

    @Override
    public void onEnable() {
        if (mc.gameSettings != null) {
            previousFov = mc.gameSettings.fovSetting;
            mc.gameSettings.fovSetting = 30.0F;
        }
    }

    @Override
    public void onDisable() {
        if (mc.gameSettings != null) {
            mc.gameSettings.fovSetting = previousFov;
        }
    }
}
