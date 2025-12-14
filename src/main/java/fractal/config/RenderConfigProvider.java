package fractal.config;

import fractal.cli.CliArguments;
import fractal.cli.OptionKey;
import fractal.config.json.JsonConfig;
import fractal.config.merge.RenderConfigMerger;
import fractal.io.JsonConfigLoader;
import java.nio.file.Path;

public final class RenderConfigProvider {

    private final JsonConfigLoader jsonLoader;
    private final RenderConfigMerger merger;

    public RenderConfigProvider() {
        this.jsonLoader = new JsonConfigLoader();
        this.merger = new RenderConfigMerger();
    }

    public RenderConfig build(RenderConfig baseDefaults, CliArguments cli) throws Exception {
        JsonConfig json = null;

        if (cli != null) {
            String configPathRaw = cli.get(OptionKey.CONFIG_PATH).orElse(null);
            if (configPathRaw != null) {
                json = jsonLoader.load(Path.of(configPathRaw));
            }
        }

        return merger.merge(json, cli, baseDefaults);
    }
}
