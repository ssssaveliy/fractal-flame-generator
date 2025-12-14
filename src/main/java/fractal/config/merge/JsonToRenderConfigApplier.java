package fractal.config.merge;

import fractal.config.RenderConfig;
import fractal.config.VariationWeight;
import fractal.config.json.JsonAffineParams;
import fractal.config.json.JsonConfig;
import fractal.config.json.JsonFunction;
import fractal.render.AffineTransformParams;
import fractal.variation.VariationType;
import java.util.ArrayList;
import java.util.List;

public final class JsonToRenderConfigApplier {

    public JsonToRenderConfigApplier() {}

    public RenderConfig apply(RenderConfig base, JsonConfig json) {
        if (json == null) {
            return base;
        }

        RenderConfig cfg = base;

        if (json.size() != null) {
            if (json.size().width() != null) cfg = cfg.withWidth(json.size().width());
            if (json.size().height() != null) cfg = cfg.withHeight(json.size().height());
        }
        if (json.iterationCount() != null) cfg = cfg.withIterationCount(json.iterationCount());
        if (json.outputPath() != null) cfg = cfg.withOutputPath(json.outputPath());
        if (json.threads() != null) cfg = cfg.withThreads(json.threads());
        if (json.seed() != null) cfg = cfg.withSeed(json.seed());

        if (json.functions() != null) {
            cfg = cfg.withVariationWeights(mapFunctions(json.functions()));
        }

        if (json.affineParams() != null) {
            cfg = cfg.withAffineParams(mapAffine(json.affineParams()));
        }

        if (json.gammaCorrection() != null) cfg = cfg.withGammaCorrection(json.gammaCorrection());
        if (json.gamma() != null) cfg = cfg.withGamma(json.gamma());
        if (json.symmetryLevel() != null) cfg = cfg.withSymmetryLevel(json.symmetryLevel());

        return cfg;
    }

    private List<AffineTransformParams> mapAffine(List<JsonAffineParams> src) {
        List<AffineTransformParams> result = new ArrayList<>(src.size());
        for (JsonAffineParams p : src) {
            if (p == null) continue;
            result.add(new AffineTransformParams(
                    req(p.a(), "a"),
                    req(p.b(), "b"),
                    req(p.c(), "c"),
                    req(p.d(), "d"),
                    req(p.e(), "e"),
                    req(p.f(), "f")));
        }
        return List.copyOf(result);
    }

    private double req(Double value, String name) {
        if (value == null) {
            throw new IllegalArgumentException("Missing affine param: " + name);
        }
        return value;
    }

    private List<VariationWeight> mapFunctions(List<JsonFunction> src) {
        List<VariationWeight> result = new ArrayList<>(src.size());
        for (JsonFunction f : src) {
            if (f == null) {
                continue;
            }
            if (f.name() == null || f.name().isBlank()) {
                throw new IllegalArgumentException("Function name is missing in JSON");
            }
            if (f.weight() == null) {
                throw new IllegalArgumentException("Function weight is missing in JSON for: " + f.name());
            }

            VariationType type = VariationType.fromName(f.name());
            result.add(new VariationWeight(type, f.weight()));
        }
        return List.copyOf(result);
    }
}
