package fractal.config.parse;

import static org.junit.jupiter.api.Assertions.*;

import fractal.render.AffineTransformParams;
import java.util.List;
import org.junit.jupiter.api.Test;

class AffineParamsStringParserTest {

    private static final String BLANK = "   ";

    private static final String VALID_SINGLE = "1,0,0,1,0,0";

    private static final String VALID_MULTIPLE = "1,0,0,1,0,0 / 0.5,0,0,0.5,1,1";

    private static final String INVALID_COUNT = "1,0,0,1,0";

    private static final String INVALID_DOUBLE = "a,0,0,1,0,0";

    private static final String EXTRA_SEPARATORS = " /  ";

    @Test
    void parse_null_returnsEmptyList() {
        AffineParamsStringParser parser = new AffineParamsStringParser();

        List<AffineTransformParams> result = parser.parse(null);

        assertTrue(result.isEmpty());
    }

    @Test
    void parse_blank_returnsEmptyList() {
        AffineParamsStringParser parser = new AffineParamsStringParser();

        List<AffineTransformParams> result = parser.parse(BLANK);

        assertTrue(result.isEmpty());
    }

    @Test
    void parse_validSingle_returnsOneTransform() {
        AffineParamsStringParser parser = new AffineParamsStringParser();

        List<AffineTransformParams> result = parser.parse(VALID_SINGLE);

        assertEquals(1, result.size());
    }

    @Test
    void parse_validMultiple_returnsTwoTransforms() {
        AffineParamsStringParser parser = new AffineParamsStringParser();

        List<AffineTransformParams> result = parser.parse(VALID_MULTIPLE);

        assertEquals(2, result.size());
    }

    @Test
    void parse_ignoresEmptyBlocks() {
        AffineParamsStringParser parser = new AffineParamsStringParser();

        List<AffineTransformParams> result = parser.parse(EXTRA_SEPARATORS);

        assertTrue(result.isEmpty());
    }

    @Test
    void parse_invalidValueCount_throws() {
        AffineParamsStringParser parser = new AffineParamsStringParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parse(INVALID_COUNT));
    }

    @Test
    void parse_invalidDouble_throws() {
        AffineParamsStringParser parser = new AffineParamsStringParser();

        assertThrows(IllegalArgumentException.class, () -> parser.parse(INVALID_DOUBLE));
    }
}
