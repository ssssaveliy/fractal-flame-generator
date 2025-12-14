package fractal.variation;

import fractal.math.Vec2;

public final class SinusoidalVariation implements Variation {

    public SinusoidalVariation() {}

    @Override
    public Vec2 apply(Vec2 input) {
        return new Vec2(Math.sin(input.x()), Math.sin(input.y()));
    }
}
