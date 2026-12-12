package com.portfolio.model;

import java.util.Objects;

/**
 * Immutable representation of a stock holding.
 */
public final class Stock {
    private final String ticker;
    private final int quantity; // Number of shares

    public Stock(String ticker, int quantity) {
        if (ticker == null || ticker.isBlank()) {
            throw new IllegalArgumentException("Ticker symbol cannot be null or empty.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        this.ticker = ticker.toUpperCase();
        this.quantity = quantity;
    }

    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public Stock withQuantity(int newQuantity) {
        return new Stock(this.ticker, newQuantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Stock stock = (Stock) o;
        return quantity == stock.quantity && ticker.equals(stock.ticker);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ticker, quantity);
    }

    @Override
    public String toString() {
        return "Stock{" +
                "ticker='" + ticker + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}