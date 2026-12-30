package baseclient.gg.dhyeybg.baseclient.module.movement;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;

/**
 * Applies forward movement while enabled. Disable before opening menus or
 * interacting with hazards in the game world.
 */
public class AutoWalk extends Module {

    public AutoWalk() {
        super("AutoWalk", "Moves forward while enabled", Category.MOVEMENT);
    }

    @Override
    public void onUpdate() {
        if (mc.player != null && mc.player.movementInput != null) {
            mc.player.movementInput.field_192832_b = 1.0F;
        }
    }

    @Override
    public void onDisable() {
        if (mc.player != null && mc.player.movementInput != null) {
            mc.player.movementInput.field_192832_b = 0.0F;
        }
    }
}
