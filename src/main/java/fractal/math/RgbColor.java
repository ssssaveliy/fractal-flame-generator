package fractal.math;

import static fractal.math.MathUtils.clampUnit;

public record RgbColor(double red, double green, double blue) {

    public RgbColor(double red, double green, double blue) {
        this.red = clampUnit(red);
        this.green = clampUnit(green);
        this.blue = clampUnit(blue);
    }

    public RgbColor blendHalf(RgbColor other) {
        return new RgbColor(
            (this.red + other.red) * 0.5, (this.green + other.green) * 0.5, (this.blue + other.blue) * 0.5);
    }
}
