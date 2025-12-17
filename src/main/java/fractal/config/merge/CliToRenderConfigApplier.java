package fractal.config.merge;

import fractal.cli.CliArguments;
import fractal.cli.OptionKey;
import fractal.config.FunctionsStringParser;
import fractal.config.RenderConfig;
import fractal.config.VariationWeight;
import fractal.config.parse.AffineParamsStringParser;
import fractal.render.AffineTransformParams;
import java.util.List;

public final class CliToRenderConfigApplier {

    private final AffineParamsStringParser affineParamsStringParser;
    private final FunctionsStringParser functionsStringParser;

    public CliToRenderConfigApplier(AffineParamsStringParser affineParamsStringParser) {
        this.affineParamsStringParser = affineParamsStringParser;
        this.functionsStringParser = new FunctionsStringParser();
    }

    public RenderConfig apply(RenderConfig base, CliArguments cli) {
        if (cli == null) {
            return base;
        }

        RenderConfig cfg = base;

        cfg = applyInt(cli, cfg, OptionKey.WIDTH, RenderConfig::withWidth);
        cfg = applyInt(cli, cfg, OptionKey.HEIGHT, RenderConfig::withHeight);
        cfg = applyInt(cli, cfg, OptionKey.ITERATION_COUNT, RenderConfig::withIterationCount);
        cfg = applyInt(cli, cfg, OptionKey.THREADS, RenderConfig::withThreads);

        cfg = applyString(cli, cfg, RenderConfig::withOutputPath);
        cfg = applyLong(cli, cfg, RenderConfig::withSeed);

        cfg = applyBoolFlag(cli, cfg, RenderConfig::withGammaCorrection);
        cfg = applyDouble(cli, cfg, RenderConfig::withGamma);
        cfg = applyInt(cli, cfg, OptionKey.SYMMETRY_LEVEL, RenderConfig::withSymmetryLevel);

        String affineRaw = cli.get(OptionKey.AFFINE_PARAMS).orElse(null);
        if (affineRaw != null) {
            List<AffineTransformParams> affine = affineParamsStringParser.parse(affineRaw);
            cfg = cfg.withAffineParams(affine);
        }

        String functionsRaw = cli.get(OptionKey.FUNCTIONS).orElse(null);
        if (functionsRaw != null) {
            List<VariationWeight> weights = functionsStringParser.parseOrDefault(functionsRaw);
            cfg = cfg.withVariationWeights(weights);
        }

        return cfg;
    }

    private RenderConfig applyInt(CliArguments cli, RenderConfig cfg, OptionKey key, IntSetter setter) {
        String raw = cli.get(key).orElse(null);
        if (raw == null) {
            return cfg;
        }
        try {
            return setter.set(cfg, Integer.parseInt(raw));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid int for " + key + ": " + raw, ex);
        }
    }

    private RenderConfig applyDouble(CliArguments cli, RenderConfig cfg, DoubleSetter setter) {
        String raw = cli.get(OptionKey.GAMMA).orElse(null);
        if (raw == null) {
            return cfg;
        }
        try {
            return setter.set(cfg, Double.parseDouble(raw));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid double for " + OptionKey.GAMMA + ": " + raw, ex);
        }
    }

    private RenderConfig applyLong(CliArguments cli, RenderConfig cfg, LongSetter setter) {
        String raw = cli.get(OptionKey.SEED).orElse(null);
        if (raw == null) {
            return cfg;
        }
        try {
            return setter.set(cfg, Long.parseLong(raw));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid long for " + OptionKey.SEED + ": " + raw, ex);
        }
    }

    private RenderConfig applyString(CliArguments cli, RenderConfig cfg, StringSetter setter) {
        String raw = cli.get(OptionKey.OUTPUT_PATH).orElse(null);
        if (raw == null) {
            return cfg;
        }
        return setter.set(cfg, raw);
    }

    private RenderConfig applyBoolFlag(CliArguments cli, RenderConfig cfg, BoolSetter setter) {
        String raw = cli.get(OptionKey.GAMMA_CORRECTION).orElse(null);
        if (raw == null) {
            return cfg;
        }
        boolean value = raw.isBlank() || Boolean.parseBoolean(raw);
        return setter.set(cfg, value);
    }
}
