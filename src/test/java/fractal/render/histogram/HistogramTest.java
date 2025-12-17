package fractal.render.histogram;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HistogramTest {

    private static final int WIDTH = 4;
    private static final int HEIGHT = 3;
    private static final int TILE_SIZE = 2;

    private static final int X0 = 0;
    private static final int Y0 = 0;

    private static final double RED = 0.3;
    private static final double GREEN = 0.4;
    private static final double BLUE = 0.5;

    @Test
    void constructor_withDefaultTileSize_setsCorrectDimensions() {
        Histogram histogram = new Histogram(WIDTH, HEIGHT);

        assertEquals(WIDTH, histogram.width());
    }

    @Test
    void constructor_withCustomTileSize_createsCorrectTileGrid() {
        Histogram histogram = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        HistogramTile[][] tiles = histogram.tiles();

        int expectedTilesY = (HEIGHT + TILE_SIZE - 1) / TILE_SIZE;

        assertEquals(expectedTilesY, tiles.length);
    }

    @Test
    void accumulate_whenPixelInsideBounds_incrementsHitCount() {
        Histogram histogram = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        histogram.accumulate(X0, Y0, RED, GREEN, BLUE);

        HistogramTile tile = histogram.tiles()[0][0];
        int index = (Y0 - tile.originY()) * tile.width() + (X0 - tile.originX());

        assertEquals(1, tile.hitCount()[index]);
    }

    @Test
    void accumulate_whenPixelOutsideBounds_doesNothing() {
        Histogram histogram = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        histogram.accumulate(-1, -1, RED, GREEN, BLUE);

        HistogramTile tile = histogram.tiles()[0][0];

        assertEquals(0, tile.hitCount()[0]);
    }

    @Test
    void tiles_returnsNonNullGrid() {
        Histogram histogram = new Histogram(WIDTH, HEIGHT, TILE_SIZE);

        assertNotNull(histogram.tiles());
    }
}
