package fractal.variation;

import fractal.math.Point2D;

public final class LinearVariation implements Variation {

    public LinearVariation() {}

    @Override
    public Point2D apply(Point2D input) {
        return input;
    }
}
