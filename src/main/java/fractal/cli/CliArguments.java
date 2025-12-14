package fractal.cli;

import java.util.Map;
import java.util.Optional;

public final class CliArguments {

    private final Map<OptionKey, String> values;

    public CliArguments(Map<OptionKey, String> values) {
        this.values = Map.copyOf(values);
    }

    public Optional<String> get(OptionKey key) {
        return Optional.ofNullable(values.get(key));
    }
}
