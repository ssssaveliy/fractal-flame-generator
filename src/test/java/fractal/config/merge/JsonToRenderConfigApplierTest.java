package fractal.config.merge;

import static org.junit.jupiter.api.Assertions.*;

import fractal.config.RenderConfig;
import fractal.config.VariationWeight;
import fractal.config.json.JsonAffineParams;
import fractal.config.json.JsonConfig;
import fractal.config.json.JsonFunction;
import fractal.config.json.JsonSize;
import fractal.util.Constants;
import fractal.variation.VariationType;
import java.util.List;
import org.junit.jupiter.api.Test;

class JsonToRenderConfigApplierTest {

    private static final RenderConfig BASE_CONFIG = new RenderConfig(
            Constants.DEFAULT_WIDTH,
            Constants.DEFAULT_HEIGHT,
            Constants.DEFAULT_ITERATION_COUNT,
            Constants.DEFAULT_OUTPUT_PATH,
            Constants.DEFAULT_SEED,
            Constants.DEFAULT_THREADS,
            Constants.DEFAULT_GAMMA_CORRECTION,
            Constants.DEFAULT_GAMMA,
            Constants.DEFAULT_SYMMETRY_LEVEL,
            List.of(new VariationWeight(VariationType.LINEAR, 1.0)),
            List.of());

    private static final int NEW_WIDTH = 1024;
    private static final int NEW_HEIGHT = 768;
    private static final int NEW_ITER = 3000;
    private static final int NEW_THREADS = 4;
    private static final long NEW_SEED = 99L;
    private static final double NEW_GAMMA = 1.8;
    private static final int NEW_SYMMETRY = 3;
    private static final String NEW_OUTPUT = "out.png";

    @Test
    void apply_withNullJson_returnsBase() {
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, null);

        assertEquals(BASE_CONFIG.width(), result.width());
    }

    @Test
    void apply_updatesWidth() {
        JsonConfig json =
                new JsonConfig(new JsonSize(NEW_WIDTH, null), null, null, null, null, null, null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_WIDTH, result.width());
    }

    @Test
    void apply_updatesHeight() {
        JsonConfig json =
                new JsonConfig(new JsonSize(null, NEW_HEIGHT), null, null, null, null, null, null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_HEIGHT, result.height());
    }

    @Test
    void apply_updatesIterationCount() {
        JsonConfig json = new JsonConfig(null, NEW_ITER, null, null, null, null, null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_ITER, result.iterationCount());
    }

    @Test
    void apply_updatesOutputPath() {
        JsonConfig json = new JsonConfig(null, null, NEW_OUTPUT, null, null, null, null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_OUTPUT, result.outputPath());
    }

    @Test
    void apply_updatesThreads() {
        JsonConfig json = new JsonConfig(null, null, null, NEW_THREADS, null, null, null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_THREADS, result.threads());
    }

    @Test
    void apply_updatesSeed() {
        JsonConfig json = new JsonConfig(null, null, null, null, NEW_SEED, null, null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_SEED, result.seed());
    }

    @Test
    void apply_updatesGammaCorrection() {
        JsonConfig json = new JsonConfig(null, null, null, null, null, null, null, true, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertTrue(result.gammaCorrection());
    }

    @Test
    void apply_updatesGamma() {
        JsonConfig json = new JsonConfig(null, null, null, null, null, null, null, null, NEW_GAMMA, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_GAMMA, result.gamma());
    }

    @Test
    void apply_updatesSymmetryLevel() {
        JsonConfig json = new JsonConfig(null, null, null, null, null, null, null, null, null, NEW_SYMMETRY);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(NEW_SYMMETRY, result.symmetryLevel());
    }

    @Test
    void apply_updatesFunctions() {
        JsonFunction fn = new JsonFunction("linear", 2.0);
        JsonConfig json = new JsonConfig(null, null, null, null, null, List.of(fn), null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        RenderConfig result = applier.apply(BASE_CONFIG, json);

        assertEquals(VariationType.LINEAR, result.variationWeights().getFirst().type());
    }

    @Test
    void apply_functionWithoutName_throws() {
        JsonFunction fn = new JsonFunction(null, 1.0);
        JsonConfig json = new JsonConfig(null, null, null, null, null, List.of(fn), null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        assertThrows(IllegalArgumentException.class, () -> applier.apply(BASE_CONFIG, json));
    }

    @Test
    void apply_functionWithoutWeight_throws() {
        JsonFunction fn = new JsonFunction("linear", null);
        JsonConfig json = new JsonConfig(null, null, null, null, null, List.of(fn), null, null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        assertThrows(IllegalArgumentException.class, () -> applier.apply(BASE_CONFIG, json));
    }

    @Test
    void apply_affineParamWithMissingValue_throws() {
        JsonAffineParams p = new JsonAffineParams(null, 0.0, 0.0, 1.0, 0.0, 0.0);
        JsonConfig json = new JsonConfig(null, null, null, null, null, null, List.of(p), null, null, null);
        JsonToRenderConfigApplier applier = new JsonToRenderConfigApplier();

        assertThrows(IllegalArgumentException.class, () -> applier.apply(BASE_CONFIG, json));
    }
}
