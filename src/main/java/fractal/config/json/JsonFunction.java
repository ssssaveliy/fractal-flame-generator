package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;

public record JsonFunction(String name, Double weight) {

    public JsonFunction(@JsonProperty("name") String name, @JsonProperty("weight") Double weight) {
        this.name = name;
        this.weight = weight;
    }
}
