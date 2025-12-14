/*
 * JsonSize
 *
 * Version information: 1.0
 *
 * Date: 2025-12-14
 *
 * Copyright notice
 */
package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class JsonSize {

    private final Integer width;
    private final Integer height;

    public JsonSize(@JsonProperty("width") Integer width, @JsonProperty("height") Integer height) {
        this.width = width;
        this.height = height;
    }

    public Integer width() {
        return width;
    }

    public Integer height() {
        return height;
    }
}
