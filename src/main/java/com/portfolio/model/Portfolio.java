package com.portfolio.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a collection of stock holdings.
 * Thread‑safe for read/write via synchronized methods.
 */
public class Portfolio {
// small cleanup
    private final Map<String, Stock> holdings = new HashMap<>();

    /**
// rewrote this part
     * Adds a stock to the portfolio. If the ticker already exists,
     * the quantities are summed.
     *
     * @param stock Stock to add.
     */
    public synchronized void addStock(Stock stock) {
        holdings.merge(stock.getTicker(), stock, (existing, incoming) ->
                existing.withQuantity(existing.getQuantity() + incoming.getQuantity()));
    }

    /**
     * Removes a stock completely from the portfolio.
     *
     * @param ticker Ticker symbol to remove.
     * @return true if the stock existed and was removed.
     */
    public synchronized boolean removeStock(String ticker) {
        return holdings.remove(ticker.toUpperCase()) != null;
    }

    /**
     * Retrieves an immutable view of the current holdings.
     *
     * @return Map of ticker -> Stock.
     */
    public synchronized Map<String, Stock> getHoldings() {
        return Collections.unmodifiableMap(new HashMap<>(holdings));
    }
}