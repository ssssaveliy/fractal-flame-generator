package fractal.config;

import static org.junit.jupiter.api.Assertions.*;

import fractal.util.Constants;
import fractal.variation.VariationType;
import java.util.List;
import org.junit.jupiter.api.Test;

class RenderConfigFactoryTest {

    private static final int VALID_WIDTH = Constants.DEFAULT_WIDTH;
    private static final int VALID_HEIGHT = Constants.DEFAULT_HEIGHT;
    private static final int VALID_ITERATIONS = Constants.DEFAULT_ITERATION_COUNT;
    private static final String VALID_OUTPUT = Constants.DEFAULT_OUTPUT_PATH;
    private static final long VALID_SEED = Constants.DEFAULT_SEED;
    private static final int VALID_THREADS = Constants.DEFAULT_THREADS;
    private static final boolean VALID_GAMMA_CORRECTION = Constants.DEFAULT_GAMMA_CORRECTION;
    private static final double VALID_GAMMA = Constants.DEFAULT_GAMMA;
    private static final int VALID_SYMMETRY = Constants.DEFAULT_SYMMETRY_LEVEL;

    private static final List<VariationWeight> VALID_VARIATIONS =
            List.of(new VariationWeight(VariationType.LINEAR, 1.0));

    @Test
    void defaultConfig_returnsNonNullConfig() {
        RenderConfigFactory factory = new RenderConfigFactory();

        RenderConfig config = factory.defaultConfig();

        assertNotNull(config);
    }

    @Test
    void validate_acceptsValidConfig() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig();

        assertDoesNotThrow(() -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenConfigIsNull() {
        RenderConfigFactory factory = new RenderConfigFactory();

        assertThrows(IllegalArgumentException.class, () -> factory.validate(null));
    }

    @Test
    void validate_throwsWhenWidthIsNonPositive() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withWidth(0);

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenHeightIsNonPositive() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withHeight(0);

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenIterationCountIsNonPositive() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withIterationCount(0);

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenOutputPathIsBlank() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withOutputPath(" ");

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenOutputPathHasWrongExtension() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withOutputPath("image.jpg");

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenVariationsAreEmpty() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = new RenderConfig(
                VALID_WIDTH,
                VALID_HEIGHT,
                VALID_ITERATIONS,
                VALID_OUTPUT,
                VALID_SEED,
                VALID_THREADS,
                VALID_GAMMA_CORRECTION,
                VALID_GAMMA,
                VALID_SYMMETRY,
                List.of(),
                List.of());

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenThreadsIsNonPositive() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withThreads(0);

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenGammaIsNonPositive() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withGamma(0.0);

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    @Test
    void validate_throwsWhenSymmetryLevelIsLessThanOne() {
        RenderConfigFactory factory = new RenderConfigFactory();
        RenderConfig config = validConfig().withSymmetryLevel(0);

        assertThrows(IllegalArgumentException.class, () -> factory.validate(config));
    }

    private RenderConfig validConfig() {
        return new RenderConfig(
                VALID_WIDTH,
                VALID_HEIGHT,
                VALID_ITERATIONS,
                VALID_OUTPUT,
                VALID_SEED,
                VALID_THREADS,
                VALID_GAMMA_CORRECTION,
                VALID_GAMMA,
                VALID_SYMMETRY,
                VALID_VARIATIONS,
                List.of());
    }
}
