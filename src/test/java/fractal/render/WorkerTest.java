package fractal.render;

import static org.junit.jupiter.api.Assertions.*;

import fractal.config.RenderConfig;
import fractal.config.RenderConfigFactory;
import fractal.render.histogram.Histogram;
import fractal.util.ConsoleLogger;
import org.junit.jupiter.api.Test;

class WorkerTest {

    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;

    private static final int STEPS_ZERO = 0;
    private static final int STEPS_SMALL = 5;

    private static final long SEED = 123L;

    @Test
    void call_whenStepsIsZero_returnsHistogramWithExpectedSize() {
        RenderConfig config =
                new RenderConfigFactory().defaultConfig().withWidth(WIDTH).withHeight(HEIGHT);

        Worker worker = new Worker(config, STEPS_ZERO, SEED, new ConsoleLogger());

        Histogram histogram = worker.call();

        boolean ok = histogram.width() == WIDTH && histogram.height() == HEIGHT;
        assertTrue(ok);
    }

    @Test
    void call_whenStepsPositive_returnsHistogramWithExpectedSize() {
        RenderConfig config =
                new RenderConfigFactory().defaultConfig().withWidth(WIDTH).withHeight(HEIGHT);

        Worker worker = new Worker(config, STEPS_SMALL, SEED, new ConsoleLogger());

        Histogram histogram = worker.call();

        boolean ok = histogram.width() == WIDTH && histogram.height() == HEIGHT;
        assertTrue(ok);
    }

    @Test
    void call_whenConfigIsNull_throwsException() {
        Worker worker = new Worker(null, STEPS_SMALL, SEED, new ConsoleLogger());

        assertThrows(RuntimeException.class, worker::call);
    }
}
