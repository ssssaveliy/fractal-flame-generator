package fractal.math;

public final class MathUtils {

    private MathUtils() {}

    public static double clampUnit(double value) {
        if (value < 0.0) {
            return 0.0;
        }
        return Math.min(value, 1.0);
    }
}
