package fractal.render;

import static org.junit.jupiter.api.Assertions.*;

import fractal.config.RenderConfig;
import fractal.config.RenderConfigFactory;
import fractal.util.ConsoleLogger;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;

class MultiThreadFlameRendererTest {

    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    private static final int ITERATIONS = 10;

    private static final int THREADS_ONE = 1;
    private static final int THREADS_TWO = 2;

    @Test
    void render_whenThreadsIsOne_returnsImageWithExpectedWidth() {
        ConsoleLogger logger = new ConsoleLogger();
        MultiThreadFlameRenderer renderer = new MultiThreadFlameRenderer(logger);

        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = factory.defaultConfig()
                .withWidth(WIDTH)
                .withHeight(HEIGHT)
                .withIterationCount(ITERATIONS)
                .withThreads(THREADS_ONE);

        BufferedImage image = renderer.render(config);

        assertEquals(WIDTH, image.getWidth());
    }

    @Test
    void render_whenThreadsIsMoreThanOne_returnsImageWithExpectedWidth() {
        ConsoleLogger logger = new ConsoleLogger();
        MultiThreadFlameRenderer renderer = new MultiThreadFlameRenderer(logger);

        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = factory.defaultConfig()
                .withWidth(WIDTH)
                .withHeight(HEIGHT)
                .withIterationCount(ITERATIONS)
                .withThreads(THREADS_TWO);

        BufferedImage image = renderer.render(config);

        assertEquals(WIDTH, image.getWidth());
    }

    @Test
    void render_whenConfigIsNull_wrapsException() {
        ConsoleLogger logger = new ConsoleLogger();
        MultiThreadFlameRenderer renderer = new MultiThreadFlameRenderer(logger);

        assertThrows(IllegalStateException.class, () -> renderer.render(null));
    }
}
