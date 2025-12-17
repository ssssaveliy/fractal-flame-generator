package fractal.io;

import static org.junit.jupiter.api.Assertions.*;

import fractal.config.json.JsonConfig;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class JsonConfigLoaderTest {

    private static final String FILE_NAME = "config.json";
    private static final String MISSING_FILE_NAME = "missing.json";

    private static final String VALID_JSON = "{"
            + "\"size\": {\"width\": 800, \"height\": 600},"
            + "\"iteration_count\": 2500,"
            + "\"output_path\": \"out.png\","
            + "\"threads\": 2,"
            + "\"seed\": 42,"
            + "\"functions\": [{\"name\": \"linear\", \"weight\": 1.0}],"
            + "\"affine_params\": [{\"a\": 1.0, \"b\": 0.0, \"c\": 0.0, \"d\": 1.0, \"e\": 0.0, \"f\": 0.0}],"
            + "\"gamma_correction\": true,"
            + "\"gamma\": 2.2,"
            + "\"symmetry_level\": 1"
            + "}";

    @Test
    void load_whenPathIsNull_throwsIllegalArgumentException() {
        JsonConfigLoader loader = new JsonConfigLoader();

        assertThrows(IllegalArgumentException.class, () -> loader.load(null));
    }

    @Test
    void load_whenFileDoesNotExist_throwsIOException(@TempDir Path tempDir) {
        JsonConfigLoader loader = new JsonConfigLoader();
        Path missing = tempDir.resolve(MISSING_FILE_NAME);

        assertThrows(IOException.class, () -> loader.load(missing));
    }

    @Test
    void load_whenJsonIsValid_returnsConfig(@TempDir Path tempDir) throws Exception {
        JsonConfigLoader loader = new JsonConfigLoader();
        Path file = tempDir.resolve(FILE_NAME);
        Files.writeString(file, VALID_JSON, StandardCharsets.UTF_8);

        JsonConfig config = loader.load(file);

        assertNotNull(config);
    }

    @Test
    void load_whenJsonIsInvalid_throwsIOException(@TempDir Path tempDir) throws Exception {
        JsonConfigLoader loader = new JsonConfigLoader();
        Path file = tempDir.resolve(FILE_NAME);

        String invalidJson = "{ this is not valid json }";
        Files.writeString(file, invalidJson, StandardCharsets.UTF_8);

        assertThrows(IOException.class, () -> loader.load(file));
    }
}
