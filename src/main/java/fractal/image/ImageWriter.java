/*
 * ImageWriter
 *
 * v1.0
 *
 * 2025-12-22
 *
 * Simple abstraction for writing rendered images.
 */

package fractal.image;

import java.awt.image.BufferedImage;

public interface ImageWriter {
    void write(String outputPath, BufferedImage image);
}
