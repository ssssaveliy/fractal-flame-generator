package fractal.cli;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CliArgumentsTest {

    private static final OptionKey TEST_KEY = OptionKey.WIDTH;
    private static final String TEST_VALUE = "800";
    private static final String UPDATED_VALUE = "999";

    @Test
    void get_returnsValueWhenPresent() {
        CliArguments args = new CliArguments(Map.of(TEST_KEY, TEST_VALUE));

        assertEquals(TEST_VALUE, args.get(TEST_KEY).orElse(null));
    }

    @Test
    void get_returnsEmptyWhenAbsent() {
        CliArguments args = new CliArguments(Map.of());

        assertTrue(args.get(TEST_KEY).isEmpty());
    }

    @Test
    void constructor_makesDefensiveCopy() {
        Map<OptionKey, String> source = new HashMap<>();
        source.put(TEST_KEY, TEST_VALUE);

        CliArguments args = new CliArguments(source);

        source.put(TEST_KEY, UPDATED_VALUE);

        assertEquals(TEST_VALUE, args.get(TEST_KEY).orElse(null));
    }

    @Test
    void constructor_throwsWhenValueIsNull() {
        Map<OptionKey, String> source = new HashMap<>();
        source.put(TEST_KEY, null);

        assertThrows(NullPointerException.class, () -> new CliArguments(source));
    }

    @Test
    void get_throwsWhenKeyIsNull() {
        CliArguments args = new CliArguments(Map.of());

        assertThrows(NullPointerException.class, () -> args.get(null));
    }
}
