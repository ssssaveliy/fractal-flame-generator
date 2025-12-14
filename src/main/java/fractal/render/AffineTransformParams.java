package fractal.render;

public record AffineTransformParams(double a, double b, double c, double d, double e, double f) {
    public static final int VALUE_COUNT = 6;
}
