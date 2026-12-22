package com.config;

import java.net.URI;
import java.util.Locale;
import com.support.Browsers;

/** Runtime settings: JVM properties override environment variables. */
public record FrameworkConfig(Browsers browser, boolean headless, String baseUrl,
        int waitSeconds, int pageLoadSeconds, String screenshots) {
    public static FrameworkConfig load() {
        Browsers browser;
        try {
            browser = Browsers.valueOf(value("browser", "BROWSER", "edge").toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("browser must be edge, chrome or firefox", e);
        }
        String url = value("baseUrl", "BASE_URL", System.getProperty("practice.baseUrl", "https://the-internet.herokuapp.com")).replaceAll("/+$", "");
        URI uri = URI.create(url);
        if (!("https".equals(uri.getScheme()) || "http".equals(uri.getScheme())) || uri.getHost() == null ||
                uri.getUserInfo() != null || uri.getQuery() != null || uri.getFragment() != null)
            throw new IllegalArgumentException("baseUrl must be an HTTP(S) URL without credentials, query or fragment");
        String headless = value("headless", "HEADLESS", System.getProperty("practice.headless", "true"));
        if (!headless.equalsIgnoreCase("true") && !headless.equalsIgnoreCase("false"))
            throw new IllegalArgumentException("headless must be true or false");
        String shots = value("screenshots", "SCREENSHOTS", "always").toLowerCase(Locale.ROOT);
        if (!shots.equals("always") && !shots.equals("failure") && !shots.equals("off"))
            throw new IllegalArgumentException("screenshots must be always, failure or off");
        return new FrameworkConfig(browser, Boolean.parseBoolean(headless), url,
            seconds("waitSeconds", "WAIT_SECONDS", 15), seconds("pageLoadSeconds", "PAGE_LOAD_SECONDS", 30), shots);
    }
    private static String value(String property, String env, String fallback) {
        String setting = System.getProperty("specweft." + property);
        if (setting == null || setting.isBlank()) setting = System.getenv("SPECWEFT_" + env);
        return setting == null || setting.isBlank() ? fallback : setting.trim();
    }
    private static int seconds(String property, String env, int fallback) {
        try {
            int n = Integer.parseInt(value(property, env, Integer.toString(fallback)));
            if (n > 0 && n <= 600) return n;
        } catch (NumberFormatException ignored) { }
        throw new IllegalArgumentException(property + " must be an integer between 1 and 600");
    }
}
