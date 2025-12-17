package fractal.config.merge;

import fractal.config.RenderConfig;

public interface BoolSetter {
    RenderConfig set(RenderConfig cfg, boolean v);
}
