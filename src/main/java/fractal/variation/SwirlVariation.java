package fractal.variation;

import fractal.math.Vec2;

public final class SwirlVariation implements Variation {

    public SwirlVariation() {}

    @Override
    public Vec2 apply(Vec2 input) {
        double x = input.x();
        double y = input.y();
        double r2 = x * x + y * y;
        double sin = Math.sin(r2);
        double cos = Math.cos(r2);
        return new Vec2(x * sin - y * cos, x * cos + y * sin);
    }
}
