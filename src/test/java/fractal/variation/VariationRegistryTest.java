package fractal.variation;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VariationRegistryTest {

    @Test
    void get_whenVariationIsRegistered_returnsInstance() {
        VariationRegistry registry = new VariationRegistry();

        Variation variation = registry.get(VariationType.LINEAR);

        assertNotNull(variation);
    }

    @Test
    void get_whenVariationIsNotRegistered_throws() {
        VariationRegistry registry = new VariationRegistry();

        assertThrows(IllegalArgumentException.class, () -> registry.get(null));
    }
}
