package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;

public record JsonAffineParams(Double a, Double b, Double c, Double d, Double e, Double f) {

    public JsonAffineParams(
            @JsonProperty("a") Double a,
            @JsonProperty("b") Double b,
            @JsonProperty("c") Double c,
            @JsonProperty("d") Double d,
            @JsonProperty("e") Double e,
            @JsonProperty("f") Double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }
}
