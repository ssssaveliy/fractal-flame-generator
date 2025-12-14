package fractal.render.transform;

import fractal.math.RgbColor;
import fractal.transform.AffineTransform2D;
import fractal.transform.ColoredTransform;
import fractal.util.RandomProvider;
import java.util.List;

public final class TransformFactory {

    private TransformFactory() {}

    public static List<ColoredTransform> createDefaultTransforms(double seed) {
        try {
            RandomProvider random = new RandomProvider(Double.doubleToLongBits(seed) ^ 0x9E3779B97F4A7C15L);

            fractal.transform.ColoredTransform t1 = new fractal.transform.ColoredTransform(
                    new AffineTransform2D(
                            0.5, 0.0, random.nextDouble(-0.5, 0.5), 0.0, 0.5, random.nextDouble(-0.5, 0.5)),
                    new RgbColor(
                            random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0)));

            fractal.transform.ColoredTransform t2 = new fractal.transform.ColoredTransform(
                    new AffineTransform2D(
                            0.4, 0.2, random.nextDouble(-0.5, 0.5), -0.2, 0.4, random.nextDouble(-0.5, 0.5)),
                    new RgbColor(
                            random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0)));

            fractal.transform.ColoredTransform t3 = new fractal.transform.ColoredTransform(
                    new AffineTransform2D(
                            0.3, -0.3, random.nextDouble(-0.5, 0.5), 0.3, 0.3, random.nextDouble(-0.5, 0.5)),
                    new RgbColor(
                            random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0)));

            return List.of(t1, t2, t3);
        } catch (RuntimeException exception) {
            throw new IllegalStateException(
                    "Failed to create default transforms: " + exception.getMessage(), exception);
        }
    }
}
