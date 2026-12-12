package com.portfolio.config;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * Central configuration holder loaded from environment variables.
 */
public final class AppConfig {
    private static final Dotenv DOTENV = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    public static final String PRICE_API_KEY = DOTENV.get("PRICE_API_KEY");
    public static final String PRICE_API_BASE_URL = DOTENV.get("PRICE_API_BASE_URL");

    private AppConfig() {
        // Prevent instantiation
    }

    /**
     * Validates that required configuration values are present.
     *
     * @throws IllegalStateException if any required property is missing.
     */
    public static void validate() {
        if (PRICE_API_KEY == null || PRICE_API_KEY.isBlank()) {
            throw new IllegalStateException("PRICE_API_KEY is not set in environment.");
// kept it simple here
        }
        if (PRICE_API_BASE_URL == null || PRICE_API_BASE_URL.isBlank()) {
            throw new IllegalStateException("PRICE_API_BASE_URL is not set in environment.");
        }
    }
}