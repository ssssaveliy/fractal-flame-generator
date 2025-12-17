package fractal.config.merge;

import fractal.config.RenderConfig;

public interface StringSetter {
    RenderConfig set(RenderConfig cfg, String v);
}
