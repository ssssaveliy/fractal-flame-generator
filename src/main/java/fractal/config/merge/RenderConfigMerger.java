/*
 * RenderConfigMerger
 *
 * Version information: 1.0
 *
 * Date: 2025-12-14
 *
 * Copyright notice
 */
package fractal.config.merge;

import fractal.cli.CliArguments;
import fractal.config.RenderConfig;
import fractal.config.json.JsonConfig;
import fractal.config.parse.AffineParamsStringParser;

public final class RenderConfigMerger {

    private final JsonToRenderConfigApplier jsonApplier;
    private final CliToRenderConfigApplier cliApplier;

    public RenderConfigMerger() {
        AffineParamsStringParser affineParamsStringParser = new AffineParamsStringParser();
        this.jsonApplier = new JsonToRenderConfigApplier();
        this.cliApplier = new CliToRenderConfigApplier(affineParamsStringParser);
    }

    public RenderConfig merge(JsonConfig json, CliArguments cli, RenderConfig base) {
        RenderConfig withJson = jsonApplier.apply(base, json);
        return cliApplier.apply(withJson, cli);
    }
}
