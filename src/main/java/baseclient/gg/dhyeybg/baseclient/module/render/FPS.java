package baseclient.gg.dhyeybg.baseclient.module.render;

import net.minecraft.client.Minecraft;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;

/** Displays the current client frame rate. */
public class FPS extends Module {

    public FPS() {
        super("FPS", "Displays the current frames per second", Category.RENDER);
        this.visible = false;
    }

    @Override
    public void onRender2D() {
        if (mc.player != null) {
            String text = "FPS: " + Minecraft.getDebugFPS();
            mc.fontRendererObj.drawStringWithShadow(text, 4, 4, 0xFFFFFFFF);
        }
    }
}
