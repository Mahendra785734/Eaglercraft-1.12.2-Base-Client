package baseclient.gg.dhyeybg.baseclient.module.movement;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;

/**
 * Holds the sneak state while enabled. This is a movement quality-of-life option.
 */
public class AutoSneak extends Module {

    public AutoSneak() {
        super("AutoSneak", "Keeps sneak enabled while active", Category.MOVEMENT);
    }

    @Override
    public void onUpdate() {
        if (mc.player != null) {
            mc.player.setSneaking(true);
        }
    }

    @Override
    public void onDisable() {
        if (mc.player != null) {
            mc.player.setSneaking(false);
        }
    }
}
