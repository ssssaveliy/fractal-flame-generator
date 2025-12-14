package fractal.config;

import fractal.util.Constants;
import java.util.List;

public final class RenderConfigFactory {

    private final FunctionsStringParser functionsParser;

    public RenderConfigFactory() {
        this.functionsParser = new FunctionsStringParser();
    }

    private void validateParameters(
            int width, int height, int iterationCount, String outputPath, List<VariationWeight> variationWeights) {
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        if (iterationCount <= 0) {
            throw new IllegalArgumentException("Iteration count must be positive");
        }
        if (outputPath == null || outputPath.isBlank()) {
            throw new IllegalArgumentException("Output path must be specified");
        }
        if (!outputPath.endsWith(Constants.PNG_EXTENSION)) {
            throw new IllegalArgumentException("Output file must have " + Constants.PNG_EXTENSION + " extension");
        }
        if (variationWeights == null || variationWeights.isEmpty()) {
            throw new IllegalArgumentException("At least one variation must be specified");
        }
    }

    public RenderConfig defaultConfig() {
        List<VariationWeight> variationWeights = functionsParser.parseOrDefault(null);

        return new RenderConfig(
                Constants.DEFAULT_WIDTH,
                Constants.DEFAULT_HEIGHT,
                Constants.DEFAULT_ITERATION_COUNT,
                Constants.DEFAULT_OUTPUT_PATH,
                Constants.DEFAULT_SEED,
                Constants.DEFAULT_THREADS,
                Constants.DEFAULT_GAMMA_CORRECTION,
                Constants.DEFAULT_GAMMA,
                Constants.DEFAULT_SYMMETRY_LEVEL,
                variationWeights,
                List.of());
    }

    public void validate(RenderConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("RenderConfig must not be null");
        }

        validateParameters(
                config.width(),
                config.height(),
                config.iterationCount(),
                config.outputPath(),
                config.variationWeights());

        if (config.threads() <= 0) {
            throw new IllegalArgumentException("Threads must be positive");
        }

        if (config.gamma() <= 0.0) {
            throw new IllegalArgumentException("Gamma must be positive");
        }

        if (config.symmetryLevel() < 1) {
            throw new IllegalArgumentException("Symmetry level must be >= 1");
        }
    }
}
