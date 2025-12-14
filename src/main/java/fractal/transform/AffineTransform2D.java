package fractal.transform;

import fractal.math.Vec2;

public final class AffineTransform2D {

    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;

    public AffineTransform2D(double a, double b, double c, double d, double e, double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }

    public Vec2 apply(Vec2 point) {
        double x = point.x();
        double y = point.y();
        return new Vec2(a * x + b * y + c, d * x + e * y + f);
    }
}
