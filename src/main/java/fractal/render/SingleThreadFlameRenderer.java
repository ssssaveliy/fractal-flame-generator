package fractal.render;

import fractal.config.RenderConfig;
import fractal.image.ToneMapper;
import fractal.math.RgbColor;
import fractal.math.Vec2;
import fractal.render.histogram.Histogram;
import fractal.render.mapping.CoordinateMapper;
import fractal.render.symmetry.RotationalSymmetry;
import fractal.render.transform.TransformFactory;
import fractal.transform.ColoredTransform;
import fractal.util.ConsoleLogger;
import fractal.util.Constants;
import fractal.util.RandomProvider;
import fractal.variation.VariationRegistry;
import java.awt.image.BufferedImage;
import java.util.List;

public final class SingleThreadFlameRenderer implements FlameRenderer {

    private final ConsoleLogger logger;

    public SingleThreadFlameRenderer(ConsoleLogger logger) {
        this.logger = logger;
    }

    @Override
    public BufferedImage render(RenderConfig config) {
        try {
            Histogram histogram = new Histogram(config.width(), config.height());
            List<ColoredTransform> transforms = TransformFactory.createDefaultTransforms(config.seed());

            RandomProvider random = new RandomProvider(Double.doubleToLongBits(config.seed()));

            Vec2 point = new Vec2(
                    random.nextDouble(Constants.PLANE_MIN_X, Constants.PLANE_MAX_X),
                    random.nextDouble(Constants.PLANE_MIN_Y, Constants.PLANE_MAX_Y));

            RgbColor currentColor =
                    new RgbColor(random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0), random.nextDouble(0.0, 1.0));

            int totalSteps = config.iterationCount();
            int progressStep = Math.max(1, totalSteps / 10);

            VariationRegistry registry = new VariationRegistry();
            VariationPipeline pipeline = new VariationPipeline(registry, config.variationWeights());

            RotationalSymmetry symmetry = new RotationalSymmetry(config.symmetryLevel());

            for (int step = 0; step < totalSteps; step++) {
                int idx = random.nextInt(transforms.size());
                ColoredTransform transform = transforms.get(idx);

                Vec2 affinePoint = transform.affineTransform().apply(point);
                point = pipeline.applyAll(affinePoint);

                currentColor = currentColor.blendHalf(transform.color());

                if (step >= Constants.SKIP_INITIAL_ITERATIONS) {
                    for (int k = 0; k < symmetry.level(); k++) {

                        int pixelX = CoordinateMapper.mapToPixelX(point.x(), config.width());
                        int pixelY = CoordinateMapper.mapToPixelY(point.y(), config.height());

                        histogram.accumulate(
                                pixelX, pixelY, currentColor.red(), currentColor.green(), currentColor.blue());
                    }
                }

                if ((step + 1) % progressStep == 0) {
                    int percent = (int) (((long) (step + 1) * 100L) / (long) totalSteps);
                    logger.info("Progress: " + percent + "%");
                }
            }

            ToneMapper toneMapper = new ToneMapper();
            return toneMapper.toImage(histogram, config.gammaCorrection(), config.gamma());
        } catch (RuntimeException exception) {
            throw new IllegalStateException("Render failed: " + exception.getMessage(), exception);
        }
    }
}
