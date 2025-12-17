package fractal.util;

public final class Constants {

    public static final int DEFAULT_WIDTH = 1920;
    public static final int DEFAULT_HEIGHT = 1080;
    public static final int DEFAULT_ITERATION_COUNT = 2500;
    public static final String DEFAULT_OUTPUT_PATH = "result.png";
    public static final long DEFAULT_SEED = 5L;

    public static final String PNG_EXTENSION = ".png";

    public static final int SKIP_INITIAL_ITERATIONS = 20;

    public static final int DEFAULT_TILE_SIZE = 64;

    public static final double PLANE_MIN_X = -1.777;
    public static final double PLANE_MAX_X = 1.777;
    public static final double PLANE_MIN_Y = -1.0;
    public static final double PLANE_MAX_Y = 1.0;

    public static final double DEFAULT_GAMMA = 2.2;

    public static final int DEFAULT_THREADS = 1;
    public static final boolean DEFAULT_GAMMA_CORRECTION = false;
    public static final int DEFAULT_SYMMETRY_LEVEL = 1;

    public static final double AFFINE_SCALE_MAIN = 0.5;
    public static final double AFFINE_SHEAR_ZERO = 0.0;
    public static final double RANDOM_COLOR_MAX_EXCLUSIVE = 1.0;
    public static final double AFFINE_SCALE_SECONDARY = 0.4;
    public static final double AFFINE_SHEAR_SECONDARY = 0.2;
    public static final double AFFINE_SCALE_TERTIARY = 0.3;

    private Constants() {}
}
