package fractal.variation;

import java.util.EnumMap;
import java.util.Map;

public final class VariationRegistry {

    private final Map<VariationType, Variation> variations;

    public VariationRegistry() {
        this.variations = new EnumMap<>(VariationType.class);
        registerDefaults();
    }

    public Variation get(VariationType type) {
        Variation variation = variations.get(type);
        if (variation == null) {
            throw new IllegalArgumentException("Variation not registered: " + type);
        }
        return variation;
    }

    private void registerDefaults() {
        variations.put(VariationType.LINEAR, new LinearVariation());
        variations.put(VariationType.SINUSOIDAL, new SinusoidalVariation());
        variations.put(VariationType.SPHERICAL, new SphericalVariation());
        variations.put(VariationType.SWIRL, new SwirlVariation());
        variations.put(VariationType.HORSESHOE, new HorseshoeVariation());
    }
}
