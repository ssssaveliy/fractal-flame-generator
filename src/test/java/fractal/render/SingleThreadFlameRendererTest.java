package fractal.render;

import static org.junit.jupiter.api.Assertions.*;

import fractal.config.RenderConfig;
import fractal.config.RenderConfigFactory;
import fractal.util.ConsoleLogger;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;

class SingleThreadFlameRendererTest {

    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;

    private static final int ITERATIONS_SMALL = 1;
    private static final int ITERATIONS_NORMAL = 10;

    @Test
    void render_whenConfigIsNull_wrapsException() {
        SingleThreadFlameRenderer renderer = new SingleThreadFlameRenderer(new ConsoleLogger());

        assertThrows(IllegalStateException.class, () -> renderer.render(null));
    }

    @Test
    void render_whenConfigIsValid_returnsImageWithExpectedWidth() {
        SingleThreadFlameRenderer renderer = new SingleThreadFlameRenderer(new ConsoleLogger());

        RenderConfig config = new RenderConfigFactory()
                .defaultConfig()
                .withWidth(WIDTH)
                .withHeight(HEIGHT)
                .withIterationCount(ITERATIONS_NORMAL);

        BufferedImage image = renderer.render(config);

        assertEquals(WIDTH, image.getWidth());
    }

    @Test
    void render_whenIterationCountIsOne_returnsImageWithExpectedWidth() {
        SingleThreadFlameRenderer renderer = new SingleThreadFlameRenderer(new ConsoleLogger());

        RenderConfig config = new RenderConfigFactory()
                .defaultConfig()
                .withWidth(WIDTH)
                .withHeight(HEIGHT)
                .withIterationCount(ITERATIONS_SMALL);

        BufferedImage image = renderer.render(config);

        assertEquals(WIDTH, image.getWidth());
    }
}
