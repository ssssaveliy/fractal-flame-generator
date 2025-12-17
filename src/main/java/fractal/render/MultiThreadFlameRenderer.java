package fractal.render;

import fractal.config.RenderConfig;
import fractal.image.ToneMapper;
import fractal.render.histogram.Histogram;
import fractal.render.histogram.HistogramMerger;
import fractal.util.ConsoleLogger;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class MultiThreadFlameRenderer implements FlameRenderer {

    private static final int MIN_THREADS = 1;
    public static final long THREAD_SEED_OFFSET = 1_000_003L;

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
                    long seed = Double.doubleToLongBits(config.seed()) + (long) t * THREAD_SEED_OFFSET;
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
}
