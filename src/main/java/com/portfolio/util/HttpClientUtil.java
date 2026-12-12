package com.portfolio.util;

import com.portfolio.config.AppConfig;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility for performing HTTP requests to external services.
 */
public final class HttpClientUtil {
    private static final Logger LOG = LoggerFactory.getLogger(HttpClientUtil.class);
    private static final CloseableHttpClient CLIENT = HttpClients.createDefault();

    private HttpClientUtil() {
        // Prevent instantiation
    }

    /**
     * Fetches the latest price for the given ticker symbol.
     *
     * @param ticker Stock ticker (e.g., "AAPL").
     * @return Current price as double.
     * @throws RuntimeException if the request fails or the response cannot be parsed.
     */
    public static double fetchCurrentPrice(String ticker) {
        String url = String.format("%s?symbol=%s&apikey=%s",
                AppConfig.PRICE_API_BASE_URL,
                ticker.toUpperCase(),
                AppConfig.PRICE_API_KEY);

        HttpGet request = new HttpGet(url);
        LOG.debug("Requesting price for {}: {}", ticker, url);

        try (ClassicHttpResponse response = CLIENT.executeOpen(null, request, null)) {
            int status = response.getCode();
            if (status >= 200 && status < 300) {
                String json = EntityUtils.toString(response.getEntity());
                JsonObject obj = JsonParser.parseString(json).getAsJsonObject();

                // Assuming the JSON structure: { "price": 123.45 }
                if (obj.has("price")) {
                    return obj.get("price").getAsDouble();
                } else {
                    throw new RuntimeException("Price field missing in API response.");
                }
            } else {
                throw new RuntimeException("Unexpected HTTP status: " + status);
            }
        } catch (Exception e) {
            LOG.error("Failed to fetch price for {}: {}", ticker, e.getMessage());
            throw new RuntimeException("Error fetching price for " + ticker, e);
        }
    }
}