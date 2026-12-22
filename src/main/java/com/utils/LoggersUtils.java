package com.utils;

import java.util.logging.Logger;

/** Legacy reporting logger using the JDK logging API. */
public final class LoggersUtils {
    private static final LoggersUtils INSTANCE = new LoggersUtils();
    private static volatile Logger log = Logger.getLogger(LoggersUtils.class.getName());

    private LoggersUtils() { }

    public static LoggersUtils getInstance(Class<?> owner) {
        log = Logger.getLogger(owner.getName());
        return INSTANCE;
    }

    public static Logger getLog() {
        return log;
    }

    public static void setLog(Logger logger) {
        log = logger;
    }
}
