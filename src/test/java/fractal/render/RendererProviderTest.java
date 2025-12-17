package fractal.render;

import static org.junit.jupiter.api.Assertions.*;

import fractal.config.RenderConfig;
import fractal.config.RenderConfigFactory;
import fractal.util.ConsoleLogger;
import org.junit.jupiter.api.Test;

class RendererProviderTest {

    private static final int THREADS_ONE = 1;
    private static final int THREADS_TWO = 2;

    @Test
    void get_whenConfigIsNull_throws() {
        RendererProvider provider = new RendererProvider(new ConsoleLogger());

        assertThrows(IllegalArgumentException.class, () -> provider.get(null));
    }

    @Test
    void get_whenThreadsIsOne_returnsSingleThreadRenderer() {
        RendererProvider provider = new RendererProvider(new ConsoleLogger());

        RenderConfig config = new RenderConfigFactory().defaultConfig().withThreads(THREADS_ONE);

        FlameRenderer renderer = provider.get(config);

        assertInstanceOf(SingleThreadFlameRenderer.class, renderer);
    }

    @Test
    void get_whenThreadsGreaterThanOne_returnsMultiThreadRenderer() {
        RendererProvider provider = new RendererProvider(new ConsoleLogger());

        RenderConfig config = new RenderConfigFactory().defaultConfig().withThreads(THREADS_TWO);

        FlameRenderer renderer = provider.get(config);

        assertInstanceOf(MultiThreadFlameRenderer.class, renderer);
    }
}
