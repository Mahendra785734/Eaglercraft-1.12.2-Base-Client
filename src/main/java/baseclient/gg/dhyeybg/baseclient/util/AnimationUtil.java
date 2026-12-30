package baseclient.gg.dhyeybg.baseclient.util;

/**
 * Small frame-independent interpolation helpers for client UI animations.
 */
public final class AnimationUtil {

    private AnimationUtil() {
    }

    public static float approach(float current, float target, float speed) {
        float amount = Math.max(0.0F, Math.min(1.0F, speed));
        return current + (target - current) * amount;
    }

    public static int lerpColor(int from, int to, float progress) {
        float amount = Math.max(0.0F, Math.min(1.0F, progress));
        int a = lerpChannel((from >>> 24) & 255, (to >>> 24) & 255, amount);
        int r = lerpChannel((from >>> 16) & 255, (to >>> 16) & 255, amount);
        int g = lerpChannel((from >>> 8) & 255, (to >>> 8) & 255, amount);
        int b = lerpChannel(from & 255, to & 255, amount);
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    private static int lerpChannel(int from, int to, float progress) {
        return Math.max(0, Math.min(255, Math.round(from + (to - from) * progress)));
    }
}
