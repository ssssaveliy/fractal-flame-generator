package fractal.variation;

import fractal.math.Point2D;

public final class SinusoidalVariation implements Variation {

    public SinusoidalVariation() {}

    @Override
    public Point2D apply(Point2D input) {
        return new Point2D(Math.sin(input.x()), Math.sin(input.y()));
    }
}
