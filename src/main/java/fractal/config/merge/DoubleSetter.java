package fractal.config.merge;

import fractal.config.RenderConfig;

public interface DoubleSetter {
    RenderConfig set(RenderConfig cfg, double v);
}
