package fractal.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ConsoleLoggerTest {

    @Test
    void constructor_createsInstance() {
        ConsoleLogger logger = new ConsoleLogger();

        assertNotNull(logger);
    }
}
