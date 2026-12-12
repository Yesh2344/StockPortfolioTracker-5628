package com.portfolio.service;

import com.portfolio.model.Stock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PortfolioServiceTest {
    private PortfolioService service;

    @BeforeEach
    void setUp() {
        service = new PortfolioService();
    }

    @Test
    void addAndListStocks() {
        Stock aapl = new Stock("AAPL", 10);
        Stock msft = new Stock("MSFT", 5);

        service.addStock(aapl);
        service.addStock(msft);

        var holdings = service.listStocks();
        assertThat(holdings).hasSize(2);
        assertThat(holdings).containsEntry("AAPL", aapl);
        assertThat(holdings).containsEntry("MSFT", msft);
    }

    @Test
    void removeExistingStock() {
        Stock tsla = new Stock("TSLA", 3);
        service.addStock(tsla);
        boolean removed = service.removeStock("TSLA");
        assertThat(removed).isTrue();
        assertThat(service.listStocks()).doesNotContainKey("TSLA");
    }

    @Test
    void removeNonExistingStockReturnsFalse() {
        boolean removed = service.removeStock("GOOG");
        assertThat(removed).isFalse();
    }

    @Test
    void portfolioValueHandlesMissingPriceGracefully() {
        // This test does not hit the real API; it only ensures that the method
        // returns a non‑exceptional result even when the HTTP call fails.
        Stock fake = new Stock("FAKE", 1);
        service.addStock(fake);
        double value = service.getPortfolioValue();
        // Since the price fetch will fail, value should be 0.0
        assertThat(value).isEqualTo(0.0);
    }
}