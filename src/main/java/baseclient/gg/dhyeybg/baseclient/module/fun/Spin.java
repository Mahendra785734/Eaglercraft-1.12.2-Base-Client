package baseclient.gg.dhyeybg.baseclient.module.fun;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;

/** A harmless local camera effect for fun. */
public class Spin extends Module {

    public Spin() {
        super("Spin", "Slowly rotates your view while enabled", Category.FUN);
    }

    @Override
    public void onUpdate() {
        if (mc.player != null && mc.currentScreen == null) {
            mc.player.rotationYaw += 3.0F;
        }
    }
}
