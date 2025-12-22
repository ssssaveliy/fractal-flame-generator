package fractal.render;

import fractal.config.RenderConfig;
import fractal.image.ToneMapper;
import fractal.render.histogram.Histogram;
import java.awt.image.BufferedImage;

public final class SingleThreadFlameRenderer implements FlameRenderer {

    public SingleThreadFlameRenderer() {}

    @Override
    public BufferedImage render(RenderConfig config) {
        try {
            int totalSteps = config.iterationCount();
            long seed = Double.doubleToLongBits(config.seed());

            Worker worker = new Worker(config, totalSteps, seed);
            Histogram histogram = worker.call();

            ToneMapper toneMapper = new ToneMapper();
            return toneMapper.toImage(histogram, config.gammaCorrection(), config.gamma());
        } catch (RuntimeException exception) {
            throw new IllegalStateException("Render failed: " + exception.getMessage(), exception);
        }
    }
}
