package fractal.cli;

import java.util.Map;

public final class OptionDescriptor {

    private static final String INLINE_SEPARATOR = "=";

    private final OptionKey key;
    private final String shortToken;
    private final String longToken;

    public OptionDescriptor(OptionKey key, String shortToken, String longToken) {
        this.key = key;
        this.shortToken = shortToken;
        this.longToken = longToken;
    }

    public OptionDescriptor(OptionKey key, String longToken) {
        this(key, null, longToken);
    }

    public OptionKey key() {
        return key;
    }

    public boolean matches(String token) {
        return token.equals(shortToken) || token.equals(longToken) || token.startsWith(longToken + INLINE_SEPARATOR);
    }

    public boolean expectsValueInline(String token) {
        return token.startsWith(longToken + INLINE_SEPARATOR);
    }

    public String readInlineValue(String token) {
        int pos = token.indexOf(INLINE_SEPARATOR);
        if (pos < 0 || pos + 1 >= token.length()) {
            throw new IllegalArgumentException("Invalid inline value for option: " + token);
        }
        return token.substring(pos + 1);
    }

    public static OptionDescriptor findByToken(Map<OptionKey, OptionDescriptor> descriptors, String token) {
        for (OptionDescriptor descriptor : descriptors.values()) {
            if (descriptor.matches(token)) {
                return descriptor;
            }
        }
        return null;
    }
}
