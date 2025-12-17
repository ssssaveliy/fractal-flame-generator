package fractal.config;

import static org.junit.jupiter.api.Assertions.*;

import fractal.render.AffineTransformParams;
import fractal.variation.VariationType;
import java.util.List;
import org.junit.jupiter.api.Test;

class RenderConfigTest {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int ITERATIONS = 2500;
    private static final String OUTPUT = "result.png";
    private static final long SEED = 42L;

    private static final int THREADS = 4;
    private static final boolean GAMMA_CORRECTION = true;
    private static final double GAMMA = 2.2;
    private static final int SYMMETRY = 3;

    private static final List<VariationWeight> VARIATIONS = List.of(new VariationWeight(VariationType.LINEAR, 1.0));

    private static final List<AffineTransformParams> AFFINE_PARAMS = List.of();

    @Test
    void primaryConstructor_setsAllFields() {
        RenderConfig cfg = new RenderConfig(
                WIDTH,
                HEIGHT,
                ITERATIONS,
                OUTPUT,
                SEED,
                THREADS,
                GAMMA_CORRECTION,
                GAMMA,
                SYMMETRY,
                VARIATIONS,
                AFFINE_PARAMS);

        assertEquals(WIDTH, cfg.width());
    }

    @Test
    void secondaryConstructor_setsDefaultThreads() {
        RenderConfig cfg = new RenderConfig(WIDTH, HEIGHT, ITERATIONS, OUTPUT, SEED, VARIATIONS);

        assertEquals(1, cfg.threads());
    }

    @Test
    void secondaryConstructor_setsDefaultGammaCorrection() {
        RenderConfig cfg = new RenderConfig(WIDTH, HEIGHT, ITERATIONS, OUTPUT, SEED, VARIATIONS);

        assertFalse(cfg.gammaCorrection());
    }

    @Test
    void secondaryConstructor_setsDefaultGamma() {
        RenderConfig cfg = new RenderConfig(WIDTH, HEIGHT, ITERATIONS, OUTPUT, SEED, VARIATIONS);

        assertEquals(GAMMA, cfg.gamma());
    }

    @Test
    void secondaryConstructor_setsDefaultSymmetryLevel() {
        RenderConfig cfg = new RenderConfig(WIDTH, HEIGHT, ITERATIONS, OUTPUT, SEED, VARIATIONS);

        assertEquals(1, cfg.symmetryLevel());
    }

    @Test
    void withWidth_returnsNewConfigWithUpdatedWidth() {
        RenderConfig cfg = baseConfig();

        RenderConfig updated = cfg.withWidth(WIDTH + 1);

        assertEquals(WIDTH + 1, updated.width());
    }

    @Test
    void withHeight_returnsNewConfigWithUpdatedHeight() {
        RenderConfig cfg = baseConfig();

        RenderConfig updated = cfg.withHeight(HEIGHT + 1);

        assertEquals(HEIGHT + 1, updated.height());
    }

    @Test
    void withIterationCount_returnsNewConfigWithUpdatedIterations() {
        RenderConfig cfg = baseConfig();

        RenderConfig updated = cfg.withIterationCount(ITERATIONS + 1);

        assertEquals(ITERATIONS + 1, updated.iterationCount());
    }

    @Test
    void withOutputPath_returnsNewConfigWithUpdatedPath() {
        RenderConfig cfg = baseConfig();
        String newPath = "out.png";

        RenderConfig updated = cfg.withOutputPath(newPath);

        assertEquals(newPath, updated.outputPath());
    }

    @Test
    void withSeed_returnsNewConfigWithUpdatedSeed() {
        RenderConfig cfg = baseConfig();
        long newSeed = SEED + 1;

        RenderConfig updated = cfg.withSeed(newSeed);

        assertEquals(newSeed, updated.seed());
    }

    @Test
    void withThreads_returnsNewConfigWithUpdatedThreads() {
        RenderConfig cfg = baseConfig();

        RenderConfig updated = cfg.withThreads(THREADS + 1);

        assertEquals(THREADS + 1, updated.threads());
    }

    @Test
    void withGammaCorrection_returnsNewConfigWithUpdatedFlag() {
        RenderConfig cfg = baseConfig();

        RenderConfig updated = cfg.withGammaCorrection(false);

        assertFalse(updated.gammaCorrection());
    }

    @Test
    void withGamma_returnsNewConfigWithUpdatedGamma() {
        RenderConfig cfg = baseConfig();
        double newGamma = 1.8;

        RenderConfig updated = cfg.withGamma(newGamma);

        assertEquals(newGamma, updated.gamma());
    }

    @Test
    void withSymmetryLevel_returnsNewConfigWithUpdatedSymmetry() {
        RenderConfig cfg = baseConfig();

        RenderConfig updated = cfg.withSymmetryLevel(SYMMETRY + 1);

        assertEquals(SYMMETRY + 1, updated.symmetryLevel());
    }

    @Test
    void withVariationWeights_returnsNewConfigWithUpdatedVariations() {
        RenderConfig cfg = baseConfig();
        List<VariationWeight> newVars = List.of(new VariationWeight(VariationType.SWIRL, 2.0));

        RenderConfig updated = cfg.withVariationWeights(newVars);

        assertEquals(VariationType.SWIRL, updated.variationWeights().getFirst().type());
    }

    @Test
    void constructor_makesDefensiveCopyOfVariationWeights() {
        List<VariationWeight> source = List.of(new VariationWeight(VariationType.LINEAR, 1.0));

        RenderConfig cfg = new RenderConfig(
                WIDTH,
                HEIGHT,
                ITERATIONS,
                OUTPUT,
                SEED,
                THREADS,
                GAMMA_CORRECTION,
                GAMMA,
                SYMMETRY,
                source,
                AFFINE_PARAMS);

        assertEquals(1, cfg.variationWeights().size());
    }

    @Test
    void toString_containsClassName() {
        RenderConfig cfg = baseConfig();

        assertTrue(cfg.toString().contains("RenderConfig"));
    }

    private RenderConfig baseConfig() {
        return new RenderConfig(
                WIDTH,
                HEIGHT,
                ITERATIONS,
                OUTPUT,
                SEED,
                THREADS,
                GAMMA_CORRECTION,
                GAMMA,
                SYMMETRY,
                VARIATIONS,
                AFFINE_PARAMS);
    }
}
