package fractal.render;

import fractal.config.RenderConfig;

public final class RendererProvider {

    private static final int SINGLE_THREAD = 1;

    public RendererProvider() {}

    public FlameRenderer get(RenderConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("RenderConfig must not be null");
        }

        if (config.threads() <= SINGLE_THREAD) {
            return new SingleThreadFlameRenderer();
        }

        return new MultiThreadFlameRenderer();
    }
}
