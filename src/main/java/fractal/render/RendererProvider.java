package fractal.render;

import fractal.config.RenderConfig;
import fractal.util.ConsoleLogger;

public final class RendererProvider {

    private static final int SINGLE_THREAD = 1;

    private final ConsoleLogger logger;

    public RendererProvider(ConsoleLogger logger) {
        this.logger = logger;
    }

    public FlameRenderer get(RenderConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("RenderConfig must not be null");
        }

        if (config.threads() <= SINGLE_THREAD) {
            return new SingleThreadFlameRenderer(logger);
        }

        return new MultiThreadFlameRenderer(logger);
    }
}
