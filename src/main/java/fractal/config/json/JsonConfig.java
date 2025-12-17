package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record JsonConfig(
        JsonSize size,
        Integer iterationCount,
        String outputPath,
        Integer threads,
        Long seed,
        List<JsonFunction> functions,
        List<JsonAffineParams> affineParams,
        Boolean gammaCorrection,
        Double gamma,
        Integer symmetryLevel) {

    public JsonConfig(
            @JsonProperty("size") JsonSize size,
            @JsonProperty("iteration_count") Integer iterationCount,
            @JsonProperty("output_path") String outputPath,
            @JsonProperty("threads") Integer threads,
            @JsonProperty("seed") Long seed,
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
}
