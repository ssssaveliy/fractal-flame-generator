package fractal.render;

import fractal.config.RenderConfig;
import fractal.image.ToneMapper;
import fractal.math.RgbColor;
import fractal.math.Vec2;
import fractal.render.histogram.Histogram;
import fractal.render.histogram.HistogramMerger;
import fractal.render.mapping.CoordinateMapper;
import fractal.render.symmetry.RotationalSymmetry;
import fractal.render.transform.TransformFactory;
import fractal.transform.ColoredTransform;
import fractal.util.ConsoleLogger;
import fractal.util.Constants;
import fractal.util.RandomProvider;
import fractal.variation.VariationRegistry;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class MultiThreadFlameRenderer implements FlameRenderer {

    private static final int MIN_THREADS = 1;

    private final ConsoleLogger logger;
    private final HistogramMerger merger;

    public MultiThreadFlameRenderer(ConsoleLogger logger) {
        this.logger = logger;
        this.merger = new HistogramMerger();
    }

    @Override
    public BufferedImage render(RenderConfig config) {
        try {
            int threads = Math.max(MIN_THREADS, config.threads());
            if (threads == 1) {
                return new SingleThreadFlameRenderer(logger).render(config);
            }

            ExecutorService pool = Executors.newFixedThreadPool(threads);
            try {
                List<Future<Histogram>> futures = new ArrayList<>(threads);

                int total = config.iterationCount();
                int base = total / threads;
                int rem = total % threads;

                for (int t = 0; t < threads; t++) {
                    int steps = base + (t < rem ? 1 : 0);
                    long seed = Double.doubleToLongBits(config.seed()) + (long) t * 1_000_003L;

                    futures.add(pool.submit(new Worker(config, steps, seed, logger)));
                }

                Histogram result = new Histogram(config.width(), config.height());
                for (Future<Histogram> f : futures) {
                    Histogram part = f.get();
                    merger.mergeInto(result, part);
                }

                ToneMapper toneMapper = new ToneMapper();
                return toneMapper.toImage(result, config.gammaCorrection(), config.gamma());
            } finally {
                pool.shutdownNow();
            }
        } catch (Exception exception) {
            throw new IllegalStateException("Render failed: " + exception.getMessage(), exception);
        }
    }

    private static final class Worker implements Callable<Histogram> {

        private final RenderConfig config;
        private final int steps;
        private final long seed;

        private Worker(RenderConfig config, int steps, long seed, ConsoleLogger logger) {
            this.config = config;
            this.steps = steps;
            this.seed = seed;
        }

        @Override
        public Histogram call() {
            Histogram histogram = new Histogram(config.width(), config.height());

            List<ColoredTransform> transforms = TransformFactory.createDefaultTransforms(config.seed());
            RandomProvider random = new RandomProvider(seed);

            Vec2 point = new Vec2(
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

                Vec2 affinePoint = transform.affineTransform().apply(point);
                point = pipeline.applyAll(affinePoint);

                currentColor = currentColor.blendHalf(transform.color());

                if (step >= Constants.SKIP_INITIAL_ITERATIONS) {
                    for (int k = 0; k < symmetry.level(); k++) {
                        Vec2 rotated = symmetry.rotate(point, k);

                        int pixelX = CoordinateMapper.mapToPixelX(rotated.x(), config.width());
                        int pixelY = CoordinateMapper.mapToPixelY(rotated.y(), config.height());

                        histogram.accumulate(
                                pixelX, pixelY, currentColor.red(), currentColor.green(), currentColor.blue());
                    }
                }
            }

            return histogram;
        }
    }
}
