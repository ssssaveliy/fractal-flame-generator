package fractal.render;

import fractal.config.RenderConfig;
import java.awt.image.BufferedImage;

public interface FlameRenderer {

    BufferedImage render(RenderConfig config);
}
