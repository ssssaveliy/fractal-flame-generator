package fractal.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import fractal.config.json.JsonConfig;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class JsonConfigLoader {

    private final ObjectMapper mapper;

    public JsonConfigLoader() {
        this.mapper = new ObjectMapper();
    }

    public JsonConfig load(Path path) throws IOException {
        if (path == null) {
            throw new IllegalArgumentException("Config path is null");
        }
        if (!Files.exists(path)) {
            throw new IOException("Config file not found: " + path);
        }
        return mapper.readValue(Files.newBufferedReader(path), JsonConfig.class);
    }
}
