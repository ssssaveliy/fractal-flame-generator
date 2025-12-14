package fractal.config;

import fractal.variation.VariationType;
import java.util.ArrayList;
import java.util.List;

public final class FunctionsStringParser {

    private static final String ITEM_SEPARATOR = ",";
    private static final String KEY_VALUE_SEPARATOR = ":";

    public FunctionsStringParser() {}

    public List<VariationWeight> parseOrDefault(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return List.of(new VariationWeight(VariationType.LINEAR, 1.0));
        }

        String[] items = rawValue.split(ITEM_SEPARATOR);
        List<VariationWeight> result = new ArrayList<>();

        for (String item : items) {
            String trimmed = item.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            String[] parts = trimmed.split(KEY_VALUE_SEPARATOR);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid functions item: " + trimmed);
            }

            VariationType type = VariationType.fromName(parts[0].trim());
            double weight = parseWeight(parts[1].trim());

            if (weight < 0.0) {
                throw new IllegalArgumentException("Weight must be non-negative: " + trimmed);
            }

            result.add(new VariationWeight(type, weight));
        }

        if (result.isEmpty()) {
            return List.of(new VariationWeight(VariationType.LINEAR, 1.0));
        }

        return result;
    }

    private double parseWeight(String raw) {
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Invalid weight: " + raw, exception);
        }
    }
}
