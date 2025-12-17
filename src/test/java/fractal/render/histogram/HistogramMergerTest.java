package fractal.render.histogram;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HistogramMergerTest {

    private static final int WIDTH = 2;
    private static final int HEIGHT = 2;
    private static final int TILE_SIZE = 2;

    private static final int X0 = 0;
    private static final int Y0 = 0;

    private static final double RED_1 = 0.2;
    private static final double GREEN_1 = 0.3;
    private static final double BLUE_1 = 0.4;

    private static final double RED_2 = 0.5;
    private static final double GREEN_2 = 0.6;
    private static final double BLUE_2 = 0.7;

    @Test
    void mergeInto_whenTargetIsNull_throws() {
        HistogramMerger merger = new HistogramMerger();
        Histogram source = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        assertThrows(IllegalArgumentException.class, () -> merger.mergeInto(null, source));
    }

    @Test
    void mergeInto_whenSourceIsNull_throws() {
        HistogramMerger merger = new HistogramMerger();
        Histogram target = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        assertThrows(IllegalArgumentException.class, () -> merger.mergeInto(target, null));
    }

    @Test
    void mergeInto_whenSizesDoNotMatch_throws() {
        HistogramMerger merger = new HistogramMerger();
        Histogram target = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        int otherWidth = WIDTH + 1;
        Histogram source = new Histogram(otherWidth, HEIGHT, TILE_SIZE);

        assertThrows(IllegalArgumentException.class, () -> merger.mergeInto(target, source));
    }

    @Test
    void mergeInto_addsHitCounts() {
        HistogramMerger merger = new HistogramMerger();
        Histogram target = new Histogram(WIDTH, HEIGHT, TILE_SIZE);
        Histogram source = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        target.accumulate(X0, Y0, RED_1, GREEN_1, BLUE_1);
        source.accumulate(X0, Y0, RED_2, GREEN_2, BLUE_2);

        merger.mergeInto(target, source);

        HistogramTile tile = target.tiles()[0][0];
        int index = (Y0 - tile.originY()) * tile.width() + (X0 - tile.originX());

        assertEquals(2, tile.hitCount()[index]);
    }

    @Test
    void mergeInto_addsRedChannelSum() {
        HistogramMerger merger = new HistogramMerger();
        Histogram target = new Histogram(WIDTH, HEIGHT, TILE_SIZE);
        Histogram source = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        target.accumulate(X0, Y0, RED_1, GREEN_1, BLUE_1);
        source.accumulate(X0, Y0, RED_2, GREEN_2, BLUE_2);

        merger.mergeInto(target, source);

        HistogramTile tile = target.tiles()[0][0];
        int index = (Y0 - tile.originY()) * tile.width() + (X0 - tile.originX());
        double expected = RED_1 + RED_2;

        assertEquals(expected, tile.redChannelSum()[index]);
    }
}
