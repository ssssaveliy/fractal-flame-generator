package fractal.cli;

import static org.junit.jupiter.api.Assertions.*;

import java.util.EnumMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class OptionDescriptorTest {

    private static final OptionKey TEST_KEY = OptionKey.WIDTH;

    private static final String SHORT_TOKEN = "-w";
    private static final String LONG_TOKEN = "--width";

    private static final String OTHER_LONG = "--height";
    private static final String INLINE_SEPARATOR = "=";

    private static final String INLINE_VALUE = "800";
    private static final String INLINE_TOKEN = LONG_TOKEN + INLINE_SEPARATOR + INLINE_VALUE;

    private static final String INVALID_INLINE_EMPTY = LONG_TOKEN + INLINE_SEPARATOR;
    private static final String INVALID_INLINE_NO_EQUALS = LONG_TOKEN;

    @Test
    void key_returnsSameKey() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertEquals(TEST_KEY, descriptor.key());
    }

    @Test
    void matches_returnsTrueForShortToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertTrue(descriptor.matches(SHORT_TOKEN));
    }

    @Test
    void matches_returnsTrueForLongToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertTrue(descriptor.matches(LONG_TOKEN));
    }

    @Test
    void matches_returnsTrueForInlineToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertTrue(descriptor.matches(INLINE_TOKEN));
    }

    @Test
    void matches_returnsFalseForOtherToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertFalse(descriptor.matches(OTHER_LONG));
    }

    @Test
    void expectsValueInline_trueForInlineToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertTrue(descriptor.expectsValueInline(INLINE_TOKEN));
    }

    @Test
    void expectsValueInline_falseForPlainLongToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertFalse(descriptor.expectsValueInline(LONG_TOKEN));
    }

    @Test
    void readInlineValue_returnsValueAfterEquals() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertEquals(INLINE_VALUE, descriptor.readInlineValue(INLINE_TOKEN));
    }

    @Test
    void readInlineValue_throwsForEmptyInlineValue() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertThrows(IllegalArgumentException.class, () -> descriptor.readInlineValue(INVALID_INLINE_EMPTY));
    }

    @Test
    void readInlineValue_throwsWhenNoEqualsPresent() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, SHORT_TOKEN, LONG_TOKEN);

        assertThrows(IllegalArgumentException.class, () -> descriptor.readInlineValue(INVALID_INLINE_NO_EQUALS));
    }

    @Test
    void findByToken_returnsDescriptorWhenTokenMatches() {
        OptionDescriptor target = new OptionDescriptor(OptionKey.WIDTH, SHORT_TOKEN, LONG_TOKEN);
        OptionDescriptor other = new OptionDescriptor(OptionKey.HEIGHT, "-h", "--height");

        Map<OptionKey, OptionDescriptor> map = new EnumMap<>(OptionKey.class);
        map.put(target.key(), target);
        map.put(other.key(), other);

        assertEquals(target, OptionDescriptor.findByToken(map, LONG_TOKEN));
    }

    @Test
    void findByToken_returnsNullWhenNoDescriptorMatches() {
        OptionDescriptor target = new OptionDescriptor(OptionKey.WIDTH, SHORT_TOKEN, LONG_TOKEN);

        Map<OptionKey, OptionDescriptor> map = new EnumMap<>(OptionKey.class);
        map.put(target.key(), target);

        assertNull(OptionDescriptor.findByToken(map, OTHER_LONG));
    }

    @Test
    void constructor_withLongTokenOnly_stillMatchesLongToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, LONG_TOKEN);

        assertTrue(descriptor.matches(LONG_TOKEN));
    }

    @Test
    void constructor_withLongTokenOnly_matchesInlineToken() {
        OptionDescriptor descriptor = new OptionDescriptor(TEST_KEY, LONG_TOKEN);

        assertTrue(descriptor.matches(INLINE_TOKEN));
    }
}
