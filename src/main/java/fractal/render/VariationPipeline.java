package fractal.render;

import fractal.config.VariationWeight;
import fractal.math.Vec2;
import fractal.variation.Variation;
import fractal.variation.VariationRegistry;
import java.util.List;

public final class VariationPipeline {

    private final VariationRegistry registry;
    private final List<VariationWeight> weights;

    public VariationPipeline(VariationRegistry registry, List<VariationWeight> weights) {
        this.registry = registry;
        this.weights = List.copyOf(weights);
    }

    public Vec2 applyAll(Vec2 input) {
        double sumWeights = 0.0;
        for (VariationWeight w : weights) {
            sumWeights += w.weight();
        }
        if (sumWeights <= 0.0) {
            throw new IllegalArgumentException("Sum of variation weights must be positive");
        }

        double outX = 0.0;
        double outY = 0.0;

        for (VariationWeight w : weights) {
            if (w.weight() == 0.0) {
                continue;
            }
            Variation v = registry.get(w.type());
            Vec2 p = v.apply(input);
            double normalized = w.weight() / sumWeights;
            outX += normalized * p.x();
            outY += normalized * p.y();
        }

        return new Vec2(outX, outY);
    }
}
