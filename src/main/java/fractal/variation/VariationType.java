package fractal.variation;

public enum VariationType {
    LINEAR("linear"),
    SINUSOIDAL("sinusoidal"),
    SPHERICAL("spherical"),
    SWIRL("swirl"),
    HORSESHOE("horseshoe");

    private final String cliName;

    VariationType(String cliName) {
        this.cliName = cliName;
    }

    public static VariationType fromName(String name) {
        for (VariationType type : values()) {
            if (type.cliName.equalsIgnoreCase(name)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown variation: " + name);
    }
}
