package fractal.variation;

import fractal.math.Point2D;

public final class SwirlVariation implements Variation {

    public SwirlVariation() {}

    @Override
    public Point2D apply(Point2D input) {
        double x = input.x();
        double y = input.y();
        double r2 = x * x + y * y;
        double sin = Math.sin(r2);
        double cos = Math.cos(r2);
        return new Point2D(x * sin - y * cos, x * cos + y * sin);
    }
}
