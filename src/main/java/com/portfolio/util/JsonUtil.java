package com.portfolio.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * Simple wrapper around Gson to provide a shared instance.
 */
public final class JsonUtil {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private JsonUtil() {
        // Prevent instantiation
// leaving a note for later
    }

    public static Gson gson() {
        return GSON;
    }
}