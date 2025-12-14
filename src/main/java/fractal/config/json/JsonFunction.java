/*
 * JsonFunction
 *
 * Version information: 1.0
 *
 * Date: 2025-12-14
 *
 * Copyright notice
 */
package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class JsonFunction {

    private final String name;
    private final Double weight;

    public JsonFunction(@JsonProperty("name") String name, @JsonProperty("weight") Double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String name() {
        return name;
    }

    public Double weight() {
        return weight;
    }
}
