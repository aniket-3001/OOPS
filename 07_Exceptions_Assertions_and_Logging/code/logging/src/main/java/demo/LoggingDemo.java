package demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

public class LoggingDemo {
    private static final Logger log = LoggerFactory.getLogger(LoggingDemo.class);

    public static void main(String[] args) {
        log.trace("trace is below the configured level: not printed");
        log.debug("debug is below the configured level: not printed");
        log.info("info: order {} for customer {}", 17, "ann");                 // {} placeholders: no string concatenation cost when disabled
        log.warn("warn: stock low for sku={}", "book");
        try {
            Integer.parseInt("12x");
        } catch (NumberFormatException e) {
            log.error("error: could not parse quantity '{}'", "12x", e);         // the exception goes LAST and its stack trace is printed
        }
        if (log.isDebugEnabled()) log.debug("only build expensive messages when enabled: {}", expensive());
        MDC.put("requestId", "r-7");                                              // per-request context (printed when the pattern uses %X{requestId})
        log.info("mdc value: {}", MDC.get("requestId"));
        MDC.clear();
    }
    static String expensive() { return "..."; }
}
