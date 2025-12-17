package fractal.render.transform;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

class TransformFactoryTest {

    private static final double SEED = 1.25;
    private static final double SEED_NAN = Double.NaN;
    private static final int EXPECTED_COUNT = 3;

    @Test
    void createDefaultTransforms_returnsThreeTransforms() {
        List<?> transforms = TransformFactory.createDefaultTransforms(SEED);

        assertEquals(EXPECTED_COUNT, transforms.size());
    }

    @Test
    void createDefaultTransforms_sameSeed_returnsSameCount() {
        List<?> first = TransformFactory.createDefaultTransforms(SEED);
        List<?> second = TransformFactory.createDefaultTransforms(SEED);

        assertEquals(first.size(), second.size());
    }

    @Test
    void createDefaultTransforms_nanSeed_doesNotThrow() {
        List<?> transforms = TransformFactory.createDefaultTransforms(SEED_NAN);

        assertEquals(EXPECTED_COUNT, transforms.size());
    }
}
