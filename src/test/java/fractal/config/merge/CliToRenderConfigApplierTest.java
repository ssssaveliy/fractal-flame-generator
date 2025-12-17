package fractal.config.merge;

import static org.junit.jupiter.api.Assertions.*;

import fractal.cli.CliArguments;
import fractal.cli.OptionKey;
import fractal.config.RenderConfig;
import fractal.config.VariationWeight;
import fractal.config.parse.AffineParamsStringParser;
import fractal.util.Constants;
import fractal.variation.VariationType;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CliToRenderConfigApplierTest {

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

    private static final String WIDTH_VALUE = "1024";
    private static final String HEIGHT_VALUE = "768";
    private static final String ITER_VALUE = "3000";
    private static final String THREADS_VALUE = "4";
    private static final String SEED_VALUE = "123";
    private static final String GAMMA_VALUE = "1.8";
    private static final String SYMMETRY_VALUE = "3";
    private static final String OUTPUT_VALUE = "out.png";

    private static final String INVALID_INT = "abc";
    private static final String INVALID_DOUBLE = "x.y";
    private static final String INVALID_LONG = "zzz";

    private static final String GAMMA_FLAG_TRUE = "";
    private static final String FUNCTIONS_RAW = "linear:1.0";

    @Test
    void apply_withNullCli_returnsBaseConfig() {
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, null);

        assertEquals(BASE_CONFIG.width(), result.width());
    }

    @Test
    void apply_appliesWidth() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.WIDTH, WIDTH_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(Integer.parseInt(WIDTH_VALUE), result.width());
    }

    @Test
    void apply_appliesHeight() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.HEIGHT, HEIGHT_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(Integer.parseInt(HEIGHT_VALUE), result.height());
    }

    @Test
    void apply_appliesIterationCount() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.ITERATION_COUNT, ITER_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(Integer.parseInt(ITER_VALUE), result.iterationCount());
    }

    @Test
    void apply_appliesThreads() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.THREADS, THREADS_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(Integer.parseInt(THREADS_VALUE), result.threads());
    }

    @Test
    void apply_appliesSeed() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.SEED, SEED_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(Long.parseLong(SEED_VALUE), result.seed());
    }

    @Test
    void apply_appliesGamma() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.GAMMA, GAMMA_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(Double.parseDouble(GAMMA_VALUE), result.gamma());
    }

    @Test
    void apply_appliesSymmetryLevel() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.SYMMETRY_LEVEL, SYMMETRY_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(Integer.parseInt(SYMMETRY_VALUE), result.symmetryLevel());
    }

    @Test
    void apply_appliesOutputPath() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.OUTPUT_PATH, OUTPUT_VALUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(OUTPUT_VALUE, result.outputPath());
    }

    @Test
    void apply_appliesGammaFlagTrueWhenBlank() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.GAMMA_CORRECTION, GAMMA_FLAG_TRUE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertTrue(result.gammaCorrection());
    }

    @Test
    void apply_appliesFunctions() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.FUNCTIONS, FUNCTIONS_RAW));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        RenderConfig result = applier.apply(BASE_CONFIG, cli);

        assertEquals(VariationType.LINEAR, result.variationWeights().getFirst().type());
    }

    @Test
    void apply_invalidInt_throws() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.WIDTH, INVALID_INT));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        assertThrows(IllegalArgumentException.class, () -> applier.apply(BASE_CONFIG, cli));
    }

    @Test
    void apply_invalidDouble_throws() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.GAMMA, INVALID_DOUBLE));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        assertThrows(IllegalArgumentException.class, () -> applier.apply(BASE_CONFIG, cli));
    }

    @Test
    void apply_invalidLong_throws() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.SEED, INVALID_LONG));
        CliToRenderConfigApplier applier = new CliToRenderConfigApplier(new AffineParamsStringParser());

        assertThrows(IllegalArgumentException.class, () -> applier.apply(BASE_CONFIG, cli));
    }
}
