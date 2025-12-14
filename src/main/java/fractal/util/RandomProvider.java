package fractal.util;

import java.util.SplittableRandom;

public final class RandomProvider {

    private final SplittableRandom random;

    public RandomProvider(long seed) {
        this.random = new SplittableRandom(seed);
    }

    public double nextDouble(double minInclusive, double maxExclusive) {
        return minInclusive + random.nextDouble() * (maxExclusive - minInclusive);
    }

    public int nextInt(int boundExclusive) {
        return random.nextInt(boundExclusive);
    }
}
