package fractal.render;

import fractal.config.VariationWeight;
import fractal.math.Point2D;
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

    public Point2D applyAll(Point2D input) {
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
            Point2D p = v.apply(input);
            double normalized = w.weight() / sumWeights;
            outX += normalized * p.x();
            outY += normalized * p.y();
        }

        return new Point2D(outX, outY);
    }
}
