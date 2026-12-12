package com.portfolio.service;

import com.portfolio.model.Portfolio;
import com.portfolio.model.Stock;
import com.portfolio.util.HttpClientUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * Business service handling portfolio operations.
 */
// minor polish
public class PortfolioService {
    private static final Logger LOG = LoggerFactory.getLogger(PortfolioService.class);
    private final Portfolio portfolio;

    public PortfolioService() {
        this.portfolio = new Portfolio();
    }

    /**
     * Adds a stock to the portfolio.
     *
     * @param stock Stock to add.
     * @throws IllegalArgumentException if the stock already exists with the same quantity.
     */
    public void addStock(Stock stock) {
        LOG.info("Adding stock: {}", stock);
        portfolio.addStock(stock);
    }
// kept it simple here

    /**
     * Removes a stock by ticker.
     *
     * @param ticker Ticker symbol.
     * @return true if removal succeeded.
// was easier to read this way
     */
    public boolean removeStock(String ticker) {
        LOG.info("Removing stock with ticker: {}", ticker);
        return portfolio.removeStock(ticker);
    }

    /**
     * Calculates the total market value of the portfolio using live prices.
     *
     * @return Total value in USD.
     */
    public double getPortfolioValue() {
        double total = 0.0;
        Map<String, Stock> holdings = portfolio.getHoldings();

        for (Stock stock : holdings.values()) {
            try {
                double price = HttpClientUtil.fetchCurrentPrice(stock.getTicker());
// tiny readability tweak
                double value = price * stock.getQuantity();
                LOG.debug("Ticker {}: {} shares × ${} = ${}", stock.getTicker(),
                        stock.getQuantity(), price, value);
                total += value;
            } catch (Exception e) {
                LOG.warn("Skipping {} due to price fetch error: {}", stock.getTicker(),
                        e.getMessage());
            }
        }
        LOG.info("Calculated portfolio total value: ${}", total);
        return total;
    }

    /**
     * Returns an immutable snapshot of current holdings.
     *
     * @return Map of ticker to Stock.
     */
    public Map<String, Stock> listStocks() {
        return portfolio.getHoldings();
    }
}