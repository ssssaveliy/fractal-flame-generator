package fractal.config;

import static org.junit.jupiter.api.Assertions.*;

import fractal.cli.CliArguments;
import fractal.cli.OptionKey;
import fractal.util.Constants;
import fractal.variation.VariationType;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RenderConfigProviderTest {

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

    private static final String NON_EXISTENT_PATH = "no_such_config.json";

    @Test
    void build_withNullCli_usesDefaults() throws Exception {
        RenderConfigProvider provider = new RenderConfigProvider();

        RenderConfig result = provider.build(BASE_CONFIG, null);

        assertEquals(BASE_CONFIG.width(), result.width());
    }

    @Test
    void build_withCliWithoutConfigPath_doesNotFail() throws Exception {
        RenderConfigProvider provider = new RenderConfigProvider();
        CliArguments cli = new CliArguments(Map.of());

        RenderConfig result = provider.build(BASE_CONFIG, cli);

        assertEquals(BASE_CONFIG.height(), result.height());
    }

    @Test
    void build_withMissingConfigFile_throwsException() {
        RenderConfigProvider provider = new RenderConfigProvider();
        CliArguments cli = new CliArguments(Map.of(OptionKey.CONFIG_PATH, NON_EXISTENT_PATH));

        assertThrows(Exception.class, () -> provider.build(BASE_CONFIG, cli));
    }

    @Test
    void build_withCliConfigPath_attemptsJsonLoad() {
        RenderConfigProvider provider = new RenderConfigProvider();
        CliArguments cli = new CliArguments(Map.of(OptionKey.CONFIG_PATH, NON_EXISTENT_PATH));

        assertThrows(Exception.class, () -> provider.build(BASE_CONFIG, cli));
    }
}
