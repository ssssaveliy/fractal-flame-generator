package fractal.config.parse;

import fractal.render.AffineTransformParams;
import java.util.ArrayList;
import java.util.List;

public final class AffineParamsStringParser {

    private static final String TRANSFORM_SEPARATOR = "/";
    private static final String VALUE_SEPARATOR = ",";

    public AffineParamsStringParser() {}

    public List<AffineTransformParams> parse(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }

        String[] blocks = raw.split(TRANSFORM_SEPARATOR);
        List<AffineTransformParams> result = new ArrayList<>(blocks.length);

        for (String block : blocks) {
            String trimmed = block.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            String[] parts = trimmed.split(VALUE_SEPARATOR);
            if (parts.length != AffineTransformParams.VALUE_COUNT) {
                throw new IllegalArgumentException("Invalid affine params block: " + trimmed);
            }

            double a = parseDouble(parts[0], "a");
            double b = parseDouble(parts[1], "b");
            double c = parseDouble(parts[2], "c");
            double d = parseDouble(parts[3], "d");
            double e = parseDouble(parts[4], "e");
            double f = parseDouble(parts[5], "f");

            result.add(new AffineTransformParams(a, b, c, d, e, f));
        }

        return List.copyOf(result);
    }

    private double parseDouble(String raw, String name) {
        try {
            return Double.parseDouble(raw.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid double for '" + name + "': " + raw, ex);
        }
    }
}
