package fractal.math;

import static fractal.math.MathUtils.clampUnit;

import fractal.util.Constants;

public record RgbColor(double red, double green, double blue) {

    public RgbColor(double red, double green, double blue) {
        this.red = clampUnit(red);
        this.green = clampUnit(green);
        this.blue = clampUnit(blue);
    }

    public RgbColor blendHalf(RgbColor other) {
        return new RgbColor(
                (this.red + other.red) * Constants.AFFINE_SCALE_MAIN,
                (this.green + other.green) * Constants.AFFINE_SCALE_MAIN,
                (this.blue + other.blue) * Constants.AFFINE_SCALE_MAIN);
    }
}
