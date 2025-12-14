/*
 * JsonAffineParams
 *
 * Version information: 1.0
 *
 * Date: 2025-12-14
 *
 * Copyright notice
 */
package fractal.config.json;

import com.fasterxml.jackson.annotation.JsonProperty;

public final class JsonAffineParams {

    private final Double a;
    private final Double b;
    private final Double c;
    private final Double d;
    private final Double e;
    private final Double f;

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

    public Double a() {
        return a;
    }

    public Double b() {
        return b;
    }

    public Double c() {
        return c;
    }

    public Double d() {
        return d;
    }

    public Double e() {
        return e;
    }

    public Double f() {
        return f;
    }
}
