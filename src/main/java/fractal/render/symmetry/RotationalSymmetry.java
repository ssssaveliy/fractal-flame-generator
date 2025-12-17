package fractal.render.symmetry;

import fractal.math.Point2D;

public final class RotationalSymmetry {

    private static final int MIN_LEVEL = 1;

    private final int level;
    private final double angleStepRad;

    public RotationalSymmetry(int level) {
        if (level < MIN_LEVEL) {
            throw new IllegalArgumentException("symmetry_level must be >= " + MIN_LEVEL);
        }
        this.level = level;
        this.angleStepRad = (2.0 * Math.PI) / (double) level;
    }

    public int level() {
        return level;
    }

    public Point2D rotate(Point2D point, int index) {
        if (index < 0 || index >= level) {
            throw new IllegalArgumentException("symmetry index out of range: " + index);
        }
        if (level == 1) {
            return point;
        }

        double angle = angleStepRad * (double) index;
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);

        double x = point.x();
        double y = point.y();

        return new Point2D(x * cos - y * sin, x * sin + y * cos);
    }
}
