package fractal.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ConsoleLogger {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ConsoleLogger() {}

    public void info(String message) {
        System.out.println(prefix("INFO") + message);
    }

    public void error(String message) {
        System.err.println(prefix("ERROR") + message);
    }

    private String prefix(String level) {
        return "[" + level + " " + LocalDateTime.now().format(FORMATTER) + "] ";
    }
}
