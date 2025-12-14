package fractal.image;

import fractal.render.histogram.Histogram;
import fractal.render.histogram.HistogramTile;
import fractal.util.Constants;
import java.awt.image.BufferedImage;

public final class ToneMapper {

    public ToneMapper() {}

    public BufferedImage toImage(Histogram histogram, boolean gammaCorrection, double gamma) {
        try {
            int width = histogram.width();
            int height = histogram.height();

            int maxHitCount = findMaxHitCount(histogram);
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

            if (maxHitCount <= 0) {
                return image;
            }

            double safeGamma = validateGammaOrDefault(gamma);
            double invGamma = 1.0 / safeGamma;

            double logMax = Math.log((double) maxHitCount + 1.0);

            for (HistogramTile[] row : histogram.tiles()) {
                for (HistogramTile tile : row) {
                    writeTile(image, tile, logMax, gammaCorrection, invGamma);
                }
            }

            return image;
        } catch (RuntimeException exception) {
            throw new IllegalStateException("Tone mapping failed: " + exception.getMessage(), exception);
        }
    }

    private int findMaxHitCount(Histogram histogram) {
        int max = 0;
        for (HistogramTile[] row : histogram.tiles()) {
            for (HistogramTile tile : row) {
                int[] hitCount = tile.hitCount();
                for (int value : hitCount) {
                    if (value > max) {
                        max = value;
                    }
                }
            }
        }
        return max;
    }

    private void writeTile(
            BufferedImage image, HistogramTile tile, double logMax, boolean gammaCorrection, double invGamma) {
        int[] hitCount = tile.hitCount();
        double[] redChannelSum = tile.redChannelSum();
        double[] greenChannelSum = tile.greenChannelSum();
        double[] blueChannelSum = tile.blueChannelSum();

        int tileWidth = tile.width();
        int tileHeight = tile.height();

        for (int localY = 0; localY < tileHeight; localY++) {
            for (int localX = 0; localX < tileWidth; localX++) {
                int index = localY * tileWidth + localX;
                int hits = hitCount[index];
                if (hits <= 0) {
                    continue;
                }

                double redAvg = redChannelSum[index] / (double) hits;
                double greenAvg = greenChannelSum[index] / (double) hits;
                double blueAvg = blueChannelSum[index] / (double) hits;

                double alpha = Math.log((double) hits + 1.0) / logMax;
                double brightness = Math.pow(alpha, invGamma);

                double r = redAvg * brightness;
                double g = greenAvg * brightness;
                double b = blueAvg * brightness;

                if (gammaCorrection) {
                    r = Math.pow(clamp01(r), invGamma);
                    g = Math.pow(clamp01(g), invGamma);
                    b = Math.pow(clamp01(b), invGamma);
                }

                int red = toByte(r);
                int green = toByte(g);
                int blue = toByte(b);

                int pixelX = tile.originX() + localX;
                int pixelY = tile.originY() + localY;

                int rgb = (red << 16) | (green << 8) | blue;
                image.setRGB(pixelX, pixelY, rgb);
            }
        }
    }

    private double validateGammaOrDefault(double gamma) {
        if (Double.isNaN(gamma) || Double.isInfinite(gamma) || gamma <= 0.0) {
            return Constants.DEFAULT_GAMMA;
        }
        return gamma;
    }

    private int toByte(double value) {
        double clamped = clamp01(value);
        return (int) Math.round(clamped * 255.0);
    }

    private double clamp01(double value) {
        if (value < 0.0) {
            return 0.0;
        }
        return Math.min(value, 1.0);
    }
}
