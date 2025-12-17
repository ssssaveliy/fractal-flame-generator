package fractal.config.merge;

import fractal.config.RenderConfig;

public interface LongSetter {
    RenderConfig set(RenderConfig cfg, long v);
}
