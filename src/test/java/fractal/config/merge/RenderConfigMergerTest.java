package fractal.config.merge;

import static org.junit.jupiter.api.Assertions.*;

import fractal.cli.CliArguments;
import fractal.cli.OptionKey;
import fractal.config.RenderConfig;
import fractal.config.VariationWeight;
import fractal.config.json.JsonConfig;
import fractal.config.json.JsonSize;
import fractal.util.Constants;
import fractal.variation.VariationType;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RenderConfigMergerTest {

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

    private static final int JSON_WIDTH = 900;
    private static final int CLI_WIDTH = 1200;

    @Test
    void merge_withNullJsonAndNullCli_returnsBase() {
        RenderConfigMerger merger = new RenderConfigMerger();

        RenderConfig result = merger.merge(null, null, BASE_CONFIG);

        assertEquals(BASE_CONFIG.width(), result.width());
    }

    @Test
    void merge_appliesJsonValues() {
        JsonConfig json =
                new JsonConfig(new JsonSize(JSON_WIDTH, null), null, null, null, null, null, null, null, null, null);
        RenderConfigMerger merger = new RenderConfigMerger();

        RenderConfig result = merger.merge(json, null, BASE_CONFIG);

        assertEquals(JSON_WIDTH, result.width());
    }

    @Test
    void merge_appliesCliValues() {
        CliArguments cli = new CliArguments(Map.of(OptionKey.WIDTH, String.valueOf(CLI_WIDTH)));
        RenderConfigMerger merger = new RenderConfigMerger();

        RenderConfig result = merger.merge(null, cli, BASE_CONFIG);

        assertEquals(CLI_WIDTH, result.width());
    }

    @Test
    void merge_cliOverridesJson() {
        JsonConfig json =
                new JsonConfig(new JsonSize(JSON_WIDTH, null), null, null, null, null, null, null, null, null, null);
        CliArguments cli = new CliArguments(Map.of(OptionKey.WIDTH, String.valueOf(CLI_WIDTH)));
        RenderConfigMerger merger = new RenderConfigMerger();

        RenderConfig result = merger.merge(json, cli, BASE_CONFIG);

        assertEquals(CLI_WIDTH, result.width());
    }
}
