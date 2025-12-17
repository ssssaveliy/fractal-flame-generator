package fractal.render.histogram;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class HistogramTileTest {

    private static final int ORIGIN_X = 10;
    private static final int ORIGIN_Y = 20;

    private static final int WIDTH = 2;
    private static final int HEIGHT = 3;

    private static final int LOCAL_X = 1;
    private static final int LOCAL_Y = 2;

    private static final double RED_1 = 0.2;
    private static final double GREEN_1 = 0.3;
    private static final double BLUE_1 = 0.4;

    private static final double RED_2 = 0.5;

    @Test
    void constructor_setsOriginX() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        assertEquals(ORIGIN_X, tile.originX());
    }

    @Test
    void constructor_setsOriginY() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        assertEquals(ORIGIN_Y, tile.originY());
    }

    @Test
    void constructor_setsWidth() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        assertEquals(WIDTH, tile.width());
    }

    @Test
    void constructor_setsHeight() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        assertEquals(HEIGHT, tile.height());
    }

    @Test
    void constructor_initializesHitCountArraySize() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        int expectedSize = WIDTH * HEIGHT;

        assertEquals(expectedSize, tile.hitCount().length);
    }

    @Test
    void accumulate_incrementsHitCount() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        tile.accumulate(LOCAL_X, LOCAL_Y, RED_1, GREEN_1, BLUE_1);

        int index = LOCAL_Y * WIDTH + LOCAL_X;

        assertEquals(1, tile.hitCount()[index]);
    }

    @Test
    void accumulate_addsToRedChannelSum() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        tile.accumulate(LOCAL_X, LOCAL_Y, RED_1, GREEN_1, BLUE_1);

        int index = LOCAL_Y * WIDTH + LOCAL_X;

        assertEquals(RED_1, tile.redChannelSum()[index]);
    }

    @Test
    void accumulate_addsToGreenChannelSum() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        tile.accumulate(LOCAL_X, LOCAL_Y, RED_1, GREEN_1, BLUE_1);

        int index = LOCAL_Y * WIDTH + LOCAL_X;

        assertEquals(GREEN_1, tile.greenChannelSum()[index]);
    }

    @Test
    void accumulate_addsToBlueChannelSum() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        tile.accumulate(LOCAL_X, LOCAL_Y, RED_1, GREEN_1, BLUE_1);

        int index = LOCAL_Y * WIDTH + LOCAL_X;

        assertEquals(BLUE_1, tile.blueChannelSum()[index]);
    }

    @Test
    void accumulate_twice_accumulatesRedSum() {
        HistogramTile tile = new HistogramTile(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);

        tile.accumulate(LOCAL_X, LOCAL_Y, RED_1, GREEN_1, BLUE_1);
        tile.accumulate(LOCAL_X, LOCAL_Y, RED_2, GREEN_1, BLUE_1);

        int index = LOCAL_Y * WIDTH + LOCAL_X;
        double expected = RED_1 + RED_2;

        assertEquals(expected, tile.redChannelSum()[index]);
    }
}
