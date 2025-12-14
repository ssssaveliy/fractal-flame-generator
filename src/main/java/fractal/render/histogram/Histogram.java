package fractal.render.histogram;

import fractal.util.Constants;

public final class Histogram {

    private final int width;
    private final int height;
    private final int tileSize;
    private final HistogramTile[][] tiles;

    public Histogram(int width, int height) {
        this(width, height, Constants.DEFAULT_TILE_SIZE);
    }

    public Histogram(int width, int height, int tileSize) {
        this.width = width;
        this.height = height;
        this.tileSize = tileSize;
        this.tiles = createTiles(width, height, tileSize);
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public void accumulate(int pixelX, int pixelY, double redValue, double greenValue, double blueValue) {
        if (pixelX < 0 || pixelX >= width || pixelY < 0 || pixelY >= height) {
            return;
        }
        int tileX = pixelX / tileSize;
        int tileY = pixelY / tileSize;
        HistogramTile tile = tiles[tileY][tileX];
        tile.accumulate(pixelX - tile.originX(), pixelY - tile.originY(), redValue, greenValue, blueValue);
    }

    public HistogramTile[][] tiles() {
        return tiles;
    }

    private HistogramTile[][] createTiles(int width, int height, int tileSize) {
        int tilesX = (width + tileSize - 1) / tileSize;
        int tilesY = (height + tileSize - 1) / tileSize;
        HistogramTile[][] result = new HistogramTile[tilesY][tilesX];

        for (int ty = 0; ty < tilesY; ty++) {
            for (int tx = 0; tx < tilesX; tx++) {
                int originX = tx * tileSize;
                int originY = ty * tileSize;
                int tileWidth = Math.min(tileSize, width - originX);
                int tileHeight = Math.min(tileSize, height - originY);
                result[ty][tx] = new HistogramTile(originX, originY, tileWidth, tileHeight);
            }
        }

        return result;
    }
}
