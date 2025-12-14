package fractal.cli;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class CliParser {

    private final Map<OptionKey, OptionDescriptor> descriptors;

    private static final Set<OptionKey> FLAG_KEYS = EnumSet.of(OptionKey.GAMMA_CORRECTION);

    public CliParser() {
        this.descriptors = new EnumMap<>(OptionKey.class);
        registerDefaults();
    }

    public CliArguments parse(String[] args) {
        try {
            Map<OptionKey, String> values = new EnumMap<>(OptionKey.class);

            int index = 0;
            while (index < args.length) {
                String token = args[index];

                OptionDescriptor descriptor = OptionDescriptor.findByToken(descriptors, token);
                if (descriptor == null) {
                    throw new IllegalArgumentException("Unknown option: " + token);
                }

                String value;

                if (descriptor.expectsValueInline(token)) {
                    value = descriptor.readInlineValue(token);
                    index += 1;
                } else if (FLAG_KEYS.contains(descriptor.key())) {
                    // флаг без значения
                    if (index + 1 < args.length && OptionDescriptor.findByToken(descriptors, args[index + 1]) == null) {
                        value = args[index + 1];
                        index += 2;
                    } else {
                        value = "true";
                        index += 1;
                    }
                } else {
                    if (index + 1 >= args.length) {
                        throw new IllegalArgumentException("Missing value for option: " + token);
                    }
                    value = args[index + 1];
                    index += 2;
                }

                values.put(descriptor.key(), value);
            }

            return new CliArguments(values);
        } catch (RuntimeException exception) {
            throw new IllegalArgumentException(buildHelpMessage(exception.getMessage()), exception);
        }
    }

    private void registerDefaults() {
        register(new OptionDescriptor(OptionKey.WIDTH, "-w", "--width"));
        register(new OptionDescriptor(OptionKey.HEIGHT, "-h", "--height"));
        register(new OptionDescriptor(OptionKey.ITERATION_COUNT, "-i", "--iteration-count"));
        register(new OptionDescriptor(OptionKey.OUTPUT_PATH, "-o", "--output-path"));
        register(new OptionDescriptor(OptionKey.THREADS, "-t", "--threads"));
        register(new OptionDescriptor(OptionKey.SEED, "--seed"));
        register(new OptionDescriptor(OptionKey.FUNCTIONS, "-f", "--functions"));
        register(new OptionDescriptor(OptionKey.AFFINE_PARAMS, "-ap", "--affine-params"));
        register(new OptionDescriptor(OptionKey.CONFIG_PATH, "--config"));
        register(new OptionDescriptor(OptionKey.GAMMA_CORRECTION, "-g", "--gamma-correction"));
        register(new OptionDescriptor(OptionKey.GAMMA, "--gamma"));
        register(new OptionDescriptor(OptionKey.SYMMETRY_LEVEL, "-s", "--symmetry-level"));
    }

    private void register(OptionDescriptor descriptor) {
        descriptors.put(descriptor.key(), descriptor);
    }

    private String buildHelpMessage(String errorMessage) {
        return errorMessage
                + System.lineSeparator()
                + "Usage examples:"
                + System.lineSeparator()
                + "  java -jar app.jar -w 800 -h 600 -i 2500 -o result.png --seed 2.1";
    }
}
