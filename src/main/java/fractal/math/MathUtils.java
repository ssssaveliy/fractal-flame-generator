package fractal.math;

import fractal.util.Constants;

public final class MathUtils {

    private MathUtils() {}

    public static double clampUnit(double value) {
        if (value < Constants.AFFINE_SHEAR_ZERO) {
            return Constants.AFFINE_SHEAR_ZERO;
        }
        return Math.min(value, Constants.RANDOM_COLOR_MAX_EXCLUSIVE);
    }
}
