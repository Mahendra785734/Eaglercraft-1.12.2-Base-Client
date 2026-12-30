package baseclient.gg.dhyeybg.baseclient.module.render;

import net.minecraft.client.gui.ScaledResolution;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;

/** Displays the player's current block coordinates. */
public class Coordinates extends Module {

    public Coordinates() {
        super("Coordinates", "Displays your current coordinates", Category.RENDER);
        this.visible = false;
    }

    @Override
    public void onRender2D() {
        if (mc.player != null) {
            String text = "XYZ: " + (int) Math.floor(mc.player.posX) + ", "
                    + (int) Math.floor(mc.player.posY) + ", "
                    + (int) Math.floor(mc.player.posZ);
            int y = new ScaledResolution(mc).getScaledHeight() - 12;
            mc.fontRendererObj.drawStringWithShadow(text, 4, y, 0xFFFFFFFF);
        }
    }
}
