package fractal.render;

import fractal.config.RenderConfig;
import fractal.math.Point2D;
import fractal.math.RgbColor;
import fractal.render.histogram.Histogram;
import fractal.render.mapping.CoordinateMapper;
import fractal.render.symmetry.RotationalSymmetry;
import fractal.render.transform.TransformFactory;
import fractal.transform.ColoredTransform;
import fractal.util.ConsoleLogger;
import fractal.util.Constants;
import fractal.util.RandomProvider;
import fractal.variation.VariationRegistry;
import java.util.List;
import java.util.concurrent.Callable;

public final class Worker implements Callable<Histogram> {

    private final RenderConfig config;
    private final int steps;
    private final long seed;
    private final ConsoleLogger logger;

    public Worker(RenderConfig config, int steps, long seed, ConsoleLogger logger) {
        this.config = config;
        this.steps = steps;
        this.seed = seed;
        this.logger = logger;
    }

    @Override
    public Histogram call() {
        Histogram histogram = new Histogram(config.width(), config.height());

        List<ColoredTransform> transforms = TransformFactory.createDefaultTransforms(config.seed());
        RandomProvider random = new RandomProvider(seed);

        Point2D point = new Point2D(
                random.nextDouble(Constants.PLANE_MIN_X, Constants.PLANE_MAX_X),
                random.nextDouble(Constants.PLANE_MIN_Y, Constants.PLANE_MAX_Y));

        RgbColor currentColor =
                new RgbColor(random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0));

        VariationRegistry registry = new VariationRegistry();
        VariationPipeline pipeline = new VariationPipeline(registry, config.variationWeights());
        RotationalSymmetry symmetry = new RotationalSymmetry(config.symmetryLevel());

        for (int step = 0; step < steps; step++) {
            int idx = random.nextInt(transforms.size());
            ColoredTransform transform = transforms.get(idx);

            Point2D affinePoint = transform.affineTransform().apply(point);
            point = pipeline.applyAll(affinePoint);

            currentColor = currentColor.blendHalf(transform.color());

            if (step >= Constants.SKIP_INITIAL_ITERATIONS) {
                for (int k = 0; k < symmetry.level(); k++) {
                    Point2D rotated = symmetry.rotate(point, k);

                    int pixelX = CoordinateMapper.mapToPixelX(rotated.x(), config.width());
                    int pixelY = CoordinateMapper.mapToPixelY(rotated.y(), config.height());

                    histogram.accumulate(pixelX, pixelY, currentColor.red(), currentColor.green(), currentColor.blue());
                }
            }
        }

        return histogram;
    }

    public ConsoleLogger getLogger() {
        return logger;
    }
}
