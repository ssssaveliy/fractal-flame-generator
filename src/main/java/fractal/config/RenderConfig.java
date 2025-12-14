package fractal.config;

import fractal.render.AffineTransformParams;
import java.util.List;

public final class RenderConfig {

    private static final List<AffineTransformParams> EMPTY_AFFINE_PARAMS = List.of();

    private final int width;
    private final int height;
    private final int iterationCount;
    private final String outputPath;
    private final double seed;

    private final int threads;

    private final boolean gammaCorrection;
    private final double gamma;

    private final int symmetryLevel;

    private final List<VariationWeight> variationWeights;
    private final List<AffineTransformParams> affineParams;

    public RenderConfig(
            int width,
            int height,
            int iterationCount,
            String outputPath,
            double seed,
            int threads,
            boolean gammaCorrection,
            double gamma,
            int symmetryLevel,
            List<VariationWeight> variationWeights,
            List<AffineTransformParams> affineParams) {
        this.width = width;
        this.height = height;
        this.iterationCount = iterationCount;
        this.outputPath = outputPath;
        this.seed = seed;
        this.threads = threads;
        this.gammaCorrection = gammaCorrection;
        this.gamma = gamma;
        this.symmetryLevel = symmetryLevel;
        this.variationWeights = List.copyOf(variationWeights);
        this.affineParams = affineParams == null ? EMPTY_AFFINE_PARAMS : List.copyOf(affineParams);
    }

    private static final int DEFAULT_THREADS = 1;
    private static final boolean DEFAULT_GAMMA_CORRECTION = false;
    private static final double DEFAULT_GAMMA = 2.2;
    private static final int DEFAULT_SYMMETRY_LEVEL = 1;

    public RenderConfig(
            int width,
            int height,
            int iterationCount,
            String outputPath,
            double seed,
            List<VariationWeight> variationWeights) {
        this(
                width,
                height,
                iterationCount,
                outputPath,
                seed,
                DEFAULT_THREADS,
                DEFAULT_GAMMA_CORRECTION,
                DEFAULT_GAMMA,
                DEFAULT_SYMMETRY_LEVEL,
                variationWeights,
                EMPTY_AFFINE_PARAMS);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public int iterationCount() {
        return iterationCount;
    }

    public String outputPath() {
        return outputPath;
    }

    public double seed() {
        return seed;
    }

    public int threads() {
        return threads;
    }

    public boolean gammaCorrection() {
        return gammaCorrection;
    }

    public double gamma() {
        return gamma;
    }

    public int symmetryLevel() {
        return symmetryLevel;
    }

    public List<VariationWeight> variationWeights() {
        return variationWeights;
    }

    public RenderConfig withWidth(int value) {
        return new RenderConfig(
                value,
                height,
                iterationCount,
                outputPath,
                seed,
                threads,
                gammaCorrection,
                gamma,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withHeight(int value) {
        return new RenderConfig(
                width,
                value,
                iterationCount,
                outputPath,
                seed,
                threads,
                gammaCorrection,
                gamma,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withIterationCount(int value) {
        return new RenderConfig(
                width,
                height,
                value,
                outputPath,
                seed,
                threads,
                gammaCorrection,
                gamma,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withOutputPath(String value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                value,
                seed,
                threads,
                gammaCorrection,
                gamma,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withSeed(double value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                outputPath,
                value,
                threads,
                gammaCorrection,
                gamma,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withThreads(int value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                outputPath,
                seed,
                value,
                gammaCorrection,
                gamma,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withGammaCorrection(boolean value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                outputPath,
                seed,
                threads,
                value,
                gamma,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withGamma(double value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                outputPath,
                seed,
                threads,
                gammaCorrection,
                value,
                symmetryLevel,
                variationWeights,
                affineParams);
    }

    public RenderConfig withSymmetryLevel(int value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                outputPath,
                seed,
                threads,
                gammaCorrection,
                gamma,
                value,
                variationWeights,
                affineParams);
    }

    public RenderConfig withVariationWeights(List<VariationWeight> value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                outputPath,
                seed,
                threads,
                gammaCorrection,
                gamma,
                symmetryLevel,
                value,
                affineParams);
    }

    public RenderConfig withAffineParams(List<AffineTransformParams> value) {
        return new RenderConfig(
                width,
                height,
                iterationCount,
                outputPath,
                seed,
                threads,
                gammaCorrection,
                gamma,
                symmetryLevel,
                variationWeights,
                value);
    }

    @Override
    public String toString() {
        return "RenderConfig{"
                + "width=" + width
                + ", height=" + height
                + ", iterationCount=" + iterationCount
                + ", outputPath='" + outputPath + '\''
                + ", seed=" + seed
                + ", threads=" + threads
                + ", gammaCorrection=" + gammaCorrection
                + ", gamma=" + gamma
                + ", symmetryLevel=" + symmetryLevel
                + ", variationWeights=" + variationWeights.size()
                + ", affineParams=" + affineParams.size()
                + '}';
    }
}
