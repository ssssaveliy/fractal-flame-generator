package fractal.cli;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CliParserTest {

    private static final String WIDTH_SHORT = "-w";
    private static final String WIDTH_LONG = "--width";
    private static final String HEIGHT_SHORT = "-h";
    private static final String SEED_LONG = "--seed";
    private static final String GAMMA_FLAG_SHORT = "-g";

    private static final String VALUE_WIDTH = "800";
    private static final String VALUE_HEIGHT = "600";
    private static final String VALUE_FALSE = "false";
    private static final String VALUE_TRUE = "true";
    private static final String VALUE_SEED = "123";
    private static final String INLINE_SEED_TOKEN = SEED_LONG + "=" + VALUE_SEED;

    private static final String UNKNOWN_OPTION = "--unknown-option";

    private static final String MSG_USAGE = "Usage examples:";
    private static final String MSG_MISSING_PREFIX = "Missing value for option:";

    @Test
    void parse_emptyArgs_returnsNoValues() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[0]);

        assertTrue(args.get(OptionKey.WIDTH).isEmpty());
    }

    @Test
    void parse_widthShort_readsNextTokenAsValue() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[] {WIDTH_SHORT, VALUE_WIDTH});

        assertEquals(VALUE_WIDTH, args.get(OptionKey.WIDTH).orElse(null));
    }

    @Test
    void parse_widthLong_readsNextTokenAsValue() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[] {WIDTH_LONG, VALUE_WIDTH});

        assertEquals(VALUE_WIDTH, args.get(OptionKey.WIDTH).orElse(null));
    }

    @Test
    void parse_multipleOptions_parsesEachIndependently() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[] {WIDTH_SHORT, VALUE_WIDTH, HEIGHT_SHORT, VALUE_HEIGHT});

        assertEquals(VALUE_HEIGHT, args.get(OptionKey.HEIGHT).orElse(null));
    }

    @Test
    void parse_gammaFlagWithoutValue_setsTrue() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[] {GAMMA_FLAG_SHORT});

        assertEquals(VALUE_TRUE, args.get(OptionKey.GAMMA_CORRECTION).orElse(null));
    }

    @Test
    void parse_gammaFlagWithExplicitValue_readsThatValue() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[] {GAMMA_FLAG_SHORT, VALUE_FALSE});

        assertEquals(VALUE_FALSE, args.get(OptionKey.GAMMA_CORRECTION).orElse(null));
    }

    @Test
    void parse_gammaFlagFollowedByAnotherOption_setsTrueAndDoesNotConsumeNextOption() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[] {GAMMA_FLAG_SHORT, WIDTH_SHORT, VALUE_WIDTH});

        assertEquals(VALUE_TRUE, args.get(OptionKey.GAMMA_CORRECTION).orElse(null));
    }

    @Test
    void parse_seedInlineToken_parsesInlineValue() {
        CliParser parser = new CliParser();
        CliArguments args = parser.parse(new String[] {INLINE_SEED_TOKEN});

        assertEquals(VALUE_SEED, args.get(OptionKey.SEED).orElse(null));
    }

    @Test
    void parse_unknownOption_wrapsErrorWithHelpMessage() {
        CliParser parser = new CliParser();

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> parser.parse(new String[] {UNKNOWN_OPTION}));

        assertTrue(ex.getMessage().contains(MSG_USAGE));
    }

    @Test
    void parse_missingValue_wrapsErrorWithHelpMessage() {
        CliParser parser = new CliParser();

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class, () -> parser.parse(new String[] {WIDTH_SHORT}));

        assertTrue(ex.getMessage().contains(MSG_MISSING_PREFIX));
    }
}
