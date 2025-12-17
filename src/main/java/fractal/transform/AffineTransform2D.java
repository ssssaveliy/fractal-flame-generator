package fractal.transform;

import fractal.math.Point2D;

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

    public Point2D apply(Point2D point) {
        double x = point.x();
        double y = point.y();
        return new Point2D(a * x + b * y + c, d * x + e * y + f);
    }
}
