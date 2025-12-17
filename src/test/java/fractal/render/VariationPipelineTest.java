package fractal.render;

import static org.junit.jupiter.api.Assertions.*;

import fractal.config.VariationWeight;
import fractal.math.Point2D;
import fractal.variation.VariationRegistry;
import fractal.variation.VariationType;
import java.util.List;
import org.junit.jupiter.api.Test;

class VariationPipelineTest {

    private static final double X = 1.0;
    private static final double Y = 2.0;

    private static final double WEIGHT_ONE = 1.0;
    private static final double WEIGHT_ZERO = 0.0;

    private static final double EPS = 1e-9;

    @Test
    void applyAll_whenSumOfWeightsIsZero_throws() {
        VariationPipeline pipeline = new VariationPipeline(
                new VariationRegistry(), List.of(new VariationWeight(VariationType.LINEAR, WEIGHT_ZERO)));

        assertThrows(IllegalArgumentException.class, () -> pipeline.applyAll(new Point2D(X, Y)));
    }

    @Test
    void applyAll_withSingleLinearVariation_returnsSamePoint() {
        VariationPipeline pipeline = new VariationPipeline(
                new VariationRegistry(), List.of(new VariationWeight(VariationType.LINEAR, WEIGHT_ONE)));

        Point2D result = pipeline.applyAll(new Point2D(X, Y));

        boolean ok = Math.abs(result.x() - X) < EPS && Math.abs(result.y() - Y) < EPS;

        assertTrue(ok);
    }

    @Test
    void applyAll_withTwoEqualLinearVariations_returnsSamePoint() {
        VariationPipeline pipeline = new VariationPipeline(
                new VariationRegistry(),
                List.of(
                        new VariationWeight(VariationType.LINEAR, WEIGHT_ONE),
                        new VariationWeight(VariationType.LINEAR, WEIGHT_ONE)));

        Point2D result = pipeline.applyAll(new Point2D(X, Y));

        boolean ok = Math.abs(result.x() - X) < EPS && Math.abs(result.y() - Y) < EPS;

        assertTrue(ok);
    }
}
