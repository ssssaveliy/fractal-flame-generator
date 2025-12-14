package fractal.variation;

import fractal.math.Vec2;

public final class LinearVariation implements Variation {

    public LinearVariation() {}

    @Override
    public Vec2 apply(Vec2 input) {
        return input;
    }
}
