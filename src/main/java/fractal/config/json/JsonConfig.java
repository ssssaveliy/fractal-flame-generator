/*
 * JsonConfig
 *
 * Version information: 1.0
 *
 * Date: 2025-12-14
 *
 * Copyright notice
 */
package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public final class JsonConfig {

    private final JsonSize size;
    private final Integer iterationCount;
    private final String outputPath;
    private final Integer threads;
    private final Double seed;
    private final List<JsonFunction> functions;
    private final List<JsonAffineParams> affineParams;

    private final Boolean gammaCorrection;
    private final Double gamma;
    private final Integer symmetryLevel;

    public JsonConfig(
            @JsonProperty("size") JsonSize size,
            @JsonProperty("iteration_count") Integer iterationCount,
            @JsonProperty("output_path") String outputPath,
            @JsonProperty("threads") Integer threads,
            @JsonProperty("seed") Double seed,
            @JsonProperty("functions") List<JsonFunction> functions,
            @JsonProperty("affine_params") List<JsonAffineParams> affineParams,
            @JsonProperty("gamma_correction") Boolean gammaCorrection,
            @JsonProperty("gamma") Double gamma,
            @JsonProperty("symmetry_level") Integer symmetryLevel) {
        this.size = size;
        this.iterationCount = iterationCount;
        this.outputPath = outputPath;
        this.threads = threads;
        this.seed = seed;
        this.functions = functions;
        this.affineParams = affineParams;
        this.gammaCorrection = gammaCorrection;
        this.gamma = gamma;
        this.symmetryLevel = symmetryLevel;
    }

    public JsonSize size() {
        return size;
    }

    public Integer iterationCount() {
        return iterationCount;
    }

    public String outputPath() {
        return outputPath;
    }

    public Integer threads() {
        return threads;
    }

    public Double seed() {
        return seed;
    }

    public List<JsonFunction> functions() {
        return functions;
    }

    public List<JsonAffineParams> affineParams() {
        return affineParams;
    }

    public Boolean gammaCorrection() {
        return gammaCorrection;
    }

    public Double gamma() {
        return gamma;
    }

    public Integer symmetryLevel() {
        return symmetryLevel;
    }
}
