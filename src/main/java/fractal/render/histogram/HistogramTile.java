package fractal.render.histogram;

public final class HistogramTile {

    private final int originX;
    private final int originY;
    private final int width;
    private final int height;

    private final int[] hitCount;
    private final double[] redChannelSum;
    private final double[] greenChannelSum;
    private final double[] blueChannelSum;

    public HistogramTile(int originX, int originY, int width, int height) {
        this.originX = originX;
        this.originY = originY;
        this.width = width;
        this.height = height;

        int size = width * height;
        this.hitCount = new int[size];
        this.redChannelSum = new double[size];
        this.greenChannelSum = new double[size];
        this.blueChannelSum = new double[size];
    }

    public int originX() {
        return originX;
    }

    public int originY() {
        return originY;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public int[] hitCount() {
        return hitCount;
    }

    public double[] redChannelSum() {
        return redChannelSum;
    }

    public double[] greenChannelSum() {
        return greenChannelSum;
    }

    public double[] blueChannelSum() {
        return blueChannelSum;
    }

    public void accumulate(int localX, int localY, double redValue, double greenValue, double blueValue) {
        int index = localY * width + localX;
        hitCount[index] += 1;
        redChannelSum[index] += redValue;
        greenChannelSum[index] += greenValue;
        blueChannelSum[index] += blueValue;
    }
}
