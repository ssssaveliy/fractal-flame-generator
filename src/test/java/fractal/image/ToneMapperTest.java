package fractal.image;

import static org.junit.jupiter.api.Assertions.*;

import fractal.render.histogram.Histogram;
import fractal.util.Constants;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;

class ToneMapperTest {

    private static final int WIDTH = 2;
    private static final int HEIGHT = 2;
    private static final int TILE_SIZE = 2;

    private static final int X0 = 0;
    private static final int Y0 = 0;

    private static final double GAMMA_DEFAULT = Constants.DEFAULT_GAMMA;
    private static final double GAMMA_CUSTOM = 2.0;

    private static final double RED_VALUE = 0.25;

    private static final int RED_NO_GAMMA = 64; // round(0.25 * 255) = 64
    private static final int RED_WITH_GAMMA = 128; // round(sqrt(0.25) * 255) = 128

    private static final int RGB_NO_GAMMA = (RED_NO_GAMMA << 16);
    private static final int RGB_WITH_GAMMA = (RED_WITH_GAMMA << 16);
    private static final int RGB_MASK = 0x00FFFFFF;

    private static Histogram emptyHistogram() {
        return new Histogram(WIDTH, HEIGHT, TILE_SIZE);
    }

    private static Histogram histogramWithOneHit(double red) {
        Histogram histogram = new Histogram(WIDTH, HEIGHT, TILE_SIZE);
        histogram.accumulate(X0, Y0, red, 0.0, 0.0);
        return histogram;
    }

    @Test
    void toImage_whenNoHits_returnsBlackPixel() {
        ToneMapper mapper = new ToneMapper();
        Histogram histogram = emptyHistogram();

        BufferedImage image = mapper.toImage(histogram, false, GAMMA_CUSTOM);

        int actual = image.getRGB(X0, Y0) & RGB_MASK;

        assertEquals(0, actual);
    }

    @Test
    void toImage_withoutGammaCorrection_writesExpectedPixel() {
        ToneMapper mapper = new ToneMapper();
        Histogram histogram = histogramWithOneHit(RED_VALUE);

        BufferedImage image = mapper.toImage(histogram, false, GAMMA_CUSTOM);

        int actual = image.getRGB(X0, Y0) & RGB_MASK;

        assertEquals(RGB_NO_GAMMA, actual);
    }

    @Test
    void toImage_withGammaCorrection_writesExpectedPixel() {
        ToneMapper mapper = new ToneMapper();
        Histogram histogram = histogramWithOneHit(RED_VALUE);

        BufferedImage image = mapper.toImage(histogram, true, GAMMA_CUSTOM);

        int actual = image.getRGB(X0, Y0) & RGB_MASK;

        assertEquals(RGB_WITH_GAMMA, actual);
    }

    @Test
    void toImage_invalidGamma_usesDefaultGamma() {
        ToneMapper mapper = new ToneMapper();
        Histogram histogram = histogramWithOneHit(RED_VALUE);

        BufferedImage withInvalidGamma = mapper.toImage(histogram, true, Double.NaN);
        BufferedImage withDefaultGamma = mapper.toImage(histogram, true, GAMMA_DEFAULT);

        assertEquals(withDefaultGamma.getRGB(X0, Y0), withInvalidGamma.getRGB(X0, Y0));
    }

    @Test
    void toImage_whenHistogramIsNull_wrapsException() {
        ToneMapper mapper = new ToneMapper();

        assertThrows(IllegalStateException.class, () -> mapper.toImage(null, false, GAMMA_CUSTOM));
    }
}
