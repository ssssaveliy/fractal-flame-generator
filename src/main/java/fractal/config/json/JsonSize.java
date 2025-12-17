package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;

public record JsonSize(Integer width, Integer height) {

    public JsonSize(@JsonProperty("width") Integer width, @JsonProperty("height") Integer height) {
        this.width = width;
        this.height = height;
    }
}
