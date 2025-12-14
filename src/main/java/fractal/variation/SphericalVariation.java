package fractal.variation;

import fractal.math.Vec2;

public final class SphericalVariation implements Variation {

    private static final double EPSILON = 1e-12;

    public SphericalVariation() {}

    @Override
    public Vec2 apply(Vec2 input) {
        double x = input.x();
        double y = input.y();
        double r2 = x * x + y * y;
        double denom = Math.max(r2, EPSILON);
        return new Vec2(x / denom, y / denom);
    }
}
