package fractal.image;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class PngImageWriterTest {

    private static final int IMAGE_WIDTH = 10;
    private static final int IMAGE_HEIGHT = 10;

    private static BufferedImage testImage() {
        return new BufferedImage(IMAGE_WIDTH, IMAGE_HEIGHT, BufferedImage.TYPE_INT_RGB);
    }

    @Test
    void write_createsPngFile(@TempDir Path tempDir) {
        PngImageWriter writer = new PngImageWriter();
        File output = tempDir.resolve("image.png").toFile();

        writer.write(output.getAbsolutePath(), testImage());

        assertTrue(output.exists());
    }

    @Test
    void write_createsParentDirectories(@TempDir Path tempDir) {
        PngImageWriter writer = new PngImageWriter();
        File nested = tempDir.resolve("a/b/c/image.png").toFile();

        writer.write(nested.getAbsolutePath(), testImage());

        assertTrue(nested.exists());
    }

    @Test
    void write_whenParentIsFile_throwsIllegalStateException(@TempDir Path tempDir) throws Exception {
        PngImageWriter writer = new PngImageWriter();

        File parentAsFile = tempDir.resolve("parent").toFile();
        assertTrue(parentAsFile.createNewFile());

        File output = new File(parentAsFile, "image.png");

        assertThrows(IllegalStateException.class, () -> writer.write(output.getAbsolutePath(), testImage()));
    }

    @Test
    void write_nullImage_throwsIllegalStateException(@TempDir Path tempDir) {
        PngImageWriter writer = new PngImageWriter();
        File output = tempDir.resolve("image.png").toFile();

        assertThrows(IllegalArgumentException.class, () -> writer.write(output.getAbsolutePath(), null));
    }
}
