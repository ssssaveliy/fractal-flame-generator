package fractal.math;

public record RgbColor(double red, double green, double blue) {

    public RgbColor(double red, double green, double blue) {
        this.red = clamp01(red);
        this.green = clamp01(green);
        this.blue = clamp01(blue);
    }

    public RgbColor blendHalf(RgbColor other) {
        return new RgbColor(
                (this.red + other.red) * 0.5, (this.green + other.green) * 0.5, (this.blue + other.blue) * 0.5);
    }

    private double clamp01(double value) {
        if (value < 0.0) {
            return 0.0;
        }
        return Math.min(value, 1.0);
    }
}
