package fractal.render.transform;

import static fractal.util.Constants.AFFINE_SCALE_MAIN;
import static fractal.util.Constants.AFFINE_SCALE_SECONDARY;
import static fractal.util.Constants.AFFINE_SCALE_TERTIARY;
import static fractal.util.Constants.AFFINE_SHEAR_SECONDARY;
import static fractal.util.Constants.AFFINE_SHEAR_ZERO;
import static fractal.util.Constants.RANDOM_COLOR_MAX_EXCLUSIVE;

import fractal.math.RgbColor;
import fractal.transform.AffineTransform2D;
import fractal.transform.ColoredTransform;
import fractal.util.RandomProvider;
import java.util.List;

public final class TransformFactory {

    public static final long LONG = 0x9E3779B97F4A7C15L;

    private TransformFactory() {}

    public static List<ColoredTransform> createDefaultTransforms(double seed) {
        try {
            RandomProvider random = new RandomProvider(Double.doubleToLongBits(seed) ^ LONG);

            fractal.transform.ColoredTransform t1 = new fractal.transform.ColoredTransform(
                    new AffineTransform2D(
                            AFFINE_SCALE_MAIN,
                            AFFINE_SHEAR_ZERO,
                            random.nextDouble(-AFFINE_SCALE_MAIN, AFFINE_SCALE_MAIN),
                            AFFINE_SHEAR_ZERO,
                            AFFINE_SCALE_MAIN,
                            random.nextDouble(-AFFINE_SCALE_MAIN, AFFINE_SCALE_MAIN)),
                    new RgbColor(
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE),
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE),
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE)));

            fractal.transform.ColoredTransform t2 = new fractal.transform.ColoredTransform(
                    new AffineTransform2D(
                            AFFINE_SCALE_SECONDARY,
                            AFFINE_SHEAR_SECONDARY,
                            random.nextDouble(-AFFINE_SCALE_MAIN, AFFINE_SCALE_MAIN),
                            -AFFINE_SHEAR_SECONDARY,
                            AFFINE_SCALE_SECONDARY,
                            random.nextDouble(-AFFINE_SCALE_MAIN, AFFINE_SCALE_MAIN)),
                    new RgbColor(
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE),
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE),
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE)));

            fractal.transform.ColoredTransform t3 = new fractal.transform.ColoredTransform(
                    new AffineTransform2D(
                            AFFINE_SCALE_TERTIARY,
                            -AFFINE_SCALE_TERTIARY,
                            random.nextDouble(-AFFINE_SCALE_MAIN, AFFINE_SCALE_MAIN),
                            AFFINE_SCALE_TERTIARY,
                            AFFINE_SCALE_TERTIARY,
                            random.nextDouble(-AFFINE_SCALE_MAIN, AFFINE_SCALE_MAIN)),
                    new RgbColor(
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE),
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE),
                            random.nextDouble(AFFINE_SHEAR_ZERO, RANDOM_COLOR_MAX_EXCLUSIVE)));

            return List.of(t1, t2, t3);
        } catch (RuntimeException exception) {
            throw new IllegalStateException(
                    "Failed to create default transforms: " + exception.getMessage(), exception);
        }
    }
}
