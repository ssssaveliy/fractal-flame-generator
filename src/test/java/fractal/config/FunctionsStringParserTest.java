package fractal.config;

import static org.junit.jupiter.api.Assertions.*;

import fractal.variation.VariationType;
import java.util.List;
import org.junit.jupiter.api.Test;

class FunctionsStringParserTest {

    private static final String RAW_NULL = null;
    private static final String RAW_BLANK = "   ";

    private static final String RAW_SINGLE = "linear:1.0";
    private static final String RAW_MULTI_WITH_SPACES = " linear : 1.0 , swirl : 2.0 ";
    private static final String RAW_WITH_EMPTY_ITEMS = "linear:1.0,  ,swirl:2.0,   ";

    private static final String RAW_INVALID_ITEM_NO_COLON = "linear";
    private static final String RAW_INVALID_ITEM_TOO_MANY_COLONS = "linear:1.0:2.0";

    private static final String RAW_NEGATIVE_WEIGHT = "linear:-1.0";
    private static final String RAW_NOT_A_NUMBER = "linear:abc";

    private static final int EXPECTED_DEFAULT_SIZE = 1;

    @Test
    void parseOrDefault_whenNull_returnsDefaultLinear() {
        FunctionsStringParser parser = new FunctionsStringParser();

        List<VariationWeight> result = parser.parseOrDefault(RAW_NULL);

        assertEquals(VariationType.LINEAR, result.get(0).type());
    }

    @Test
    void parseOrDefault_whenBlank_returnsDefaultLinear() {
        FunctionsStringParser parser = new FunctionsStringParser();

        List<VariationWeight> result = parser.parseOrDefault(RAW_BLANK);

        assertEquals(EXPECTED_DEFAULT_SIZE, result.size());
    }

    @Test
    void parseOrDefault_singleItem_parsesTypeAndWeight() {
        FunctionsStringParser parser = new FunctionsStringParser();

        List<VariationWeight> result = parser.parseOrDefault(RAW_SINGLE);

        assertEquals(VariationType.LINEAR, result.get(0).type());
    }

    @Test
    void parseOrDefault_multipleItems_parsesAllItems() {
        FunctionsStringParser parser = new FunctionsStringParser();

        List<VariationWeight> result = parser.parseOrDefault(RAW_MULTI_WITH_SPACES);

        assertEquals(2, result.size());
    }

    @Test
    void parseOrDefault_skipsEmptyItems() {
        FunctionsStringParser parser = new FunctionsStringParser();

        List<VariationWeight> result = parser.parseOrDefault(RAW_WITH_EMPTY_ITEMS);

        assertEquals(2, result.size());
    }

    @Test
    void parseOrDefault_invalidItemWithoutColon_throws() {
        FunctionsStringParser parser = new FunctionsStringParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parseOrDefault(RAW_INVALID_ITEM_NO_COLON));
    }

    @Test
    void parseOrDefault_invalidItemWithTooManyColons_throws() {
        FunctionsStringParser parser = new FunctionsStringParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parseOrDefault(RAW_INVALID_ITEM_TOO_MANY_COLONS));
    }

    @Test
    void parseOrDefault_negativeWeight_throws() {
        FunctionsStringParser parser = new FunctionsStringParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parseOrDefault(RAW_NEGATIVE_WEIGHT));
    }

    @Test
    void parseOrDefault_nonNumericWeight_throws() {
        FunctionsStringParser parser = new FunctionsStringParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parseOrDefault(RAW_NOT_A_NUMBER));
    }
}
