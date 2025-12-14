package fractal.render.histogram;

public final class HistogramMerger {

    public HistogramMerger() {}

    public void mergeInto(Histogram target, Histogram source) {
        if (target == null || source == null) {
            throw new IllegalArgumentException("Histograms must not be null");
        }
        if (target.width() != source.width() || target.height() != source.height()) {
            throw new IllegalArgumentException("Histogram sizes must match");
        }

        HistogramTile[][] tTiles = target.tiles();
        HistogramTile[][] sTiles = source.tiles();

        for (int ty = 0; ty < tTiles.length; ty++) {
            HistogramTile[] tRow = tTiles[ty];
            HistogramTile[] sRow = sTiles[ty];

            for (int tx = 0; tx < tRow.length; tx++) {
                mergeTile(tRow[tx], sRow[tx]);
            }
        }
    }

    private void mergeTile(HistogramTile target, HistogramTile source) {
        int[] tHits = target.hitCount();
        int[] sHits = source.hitCount();

        double[] tR = target.redChannelSum();
        double[] sR = source.redChannelSum();

        double[] tG = target.greenChannelSum();
        double[] sG = source.greenChannelSum();

        double[] tB = target.blueChannelSum();
        double[] sB = source.blueChannelSum();

        if (tHits.length != sHits.length) {
            throw new IllegalArgumentException("Tile sizes must match");
        }

        for (int i = 0; i < tHits.length; i++) {
            tHits[i] += sHits[i];
            tR[i] += sR[i];
            tG[i] += sG[i];
            tB[i] += sB[i];
        }
    }
}
