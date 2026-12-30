package baseclient.gg.dhyeybg.baseclient.module.movement;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;

/**
 * Holds forward movement while enabled. The physical forward key is respected
 * when the module is disabled so it does not cancel a key the user is holding.
 */
public class AutoWalk extends Module {

    public AutoWalk() {
        super("AutoWalk", "Moves forward while enabled", Category.MOVEMENT);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null || mc.player.movementInput == null || mc.currentScreen != null) {
            return;
        }

        mc.player.movementInput.field_192832_b = 1.0F;
        mc.player.movementInput.forwardKeyDown = true;
    }

    @Override
    public void onDisable() {
        if (mc.player == null || mc.player.movementInput == null) {
            return;
        }

        boolean physicallyHeld = mc.gameSettings.keyBindForward.isKeyDown();
        mc.player.movementInput.field_192832_b = physicallyHeld ? 1.0F : 0.0F;
        mc.player.movementInput.forwardKeyDown = physicallyHeld;
    }
}
