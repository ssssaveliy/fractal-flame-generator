package fractal.image;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;

public final class PngImageWriter implements ImageWriter {

    public PngImageWriter() {}

    public void write(String outputPath, BufferedImage image) {
        try {
            File file = Path.of(outputPath).toFile();
            File parent = file.getParentFile();
            if (parent != null && !parent.exists() && !parent.mkdirs()) {
                throw new IOException("Unable to create output directory: " + parent);
            }

            boolean ok = ImageIO.write(image, "png", file);
            if (!ok) {
                throw new IOException("PNG writer is not available in ImageIO");
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to write PNG: " + exception.getMessage(), exception);
        }
    }
}
