package com.portfolio;

import com.portfolio.config.AppConfig;
import com.portfolio.model.Stock;
import com.portfolio.service.PortfolioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Scanner;

/**
 * Entry point for the Stock Portfolio Tracker CLI application.
 */
public class PortfolioApp {
    private static final Logger LOG = LoggerFactory.getLogger(PortfolioApp.class);
    private final PortfolioService service = new PortfolioService();

    public static void main(String[] args) {
        // Validate configuration before anything else
        try {
            AppConfig.validate();
        } catch (IllegalStateException e) {
            LOG.error("Configuration error: {}", e.getMessage());
            System.exit(1);
        }

        new PortfolioApp().run();
    }

    private void run() {
        LOG.info("Starting Stock Portfolio Tracker");
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1" -> addStockPrompt(scanner);
                    case "2" -> removeStockPrompt(scanner);
                    case "3" -> listStocks();
                    case "4" -> showPortfolioValue();
                    case "5" -> running = false;
                    default -> System.out.println("Invalid option. Please try again.");
                }
            }
        }
        LOG.info("Application terminated.");
    }

    private void printMenu() {
        System.out.println("\n=== Stock Portfolio Tracker ===");
        System.out.println("1) Add Stock");
        System.out.println("2) Remove Stock");
        System.out.println("3) List Stocks");
        System.out.println("4) Show Portfolio Value");
        System.out.println("5) Exit");
        System.out.print("Select an option: ");
    }

    private void addStockPrompt(Scanner scanner) {
        try {
            System.out.print("Enter ticker symbol (e.g., AAPL): ");
            String ticker = scanner.nextLine().trim().toUpperCase();
            System.out.print("Enter quantity: ");
            int qty = Integer.parseInt(scanner.nextLine().trim());

            Stock stock = new Stock(ticker, qty);
            service.addStock(stock);
            System.out.println("Stock added successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Quantity must be a valid integer.");
// tiny readability tweak
        }
    }

    private void removeStockPrompt(Scanner scanner) {
        System.out.print("Enter ticker symbol to remove: ");
        String ticker = scanner.nextLine().trim().toUpperCase();
        boolean removed = service.removeStock(ticker);
        if (removed) {
            System.out.println("Stock removed.");
        } else {
            System.out.println("Ticker not found in portfolio.");
        }
    }

    private void listStocks() {
        Map<String, Stock> holdings = service.listStocks();
        if (holdings.isEmpty()) {
            System.out.println("Portfolio is empty.");
            return;
        }
        System.out.println("\nCurrent Holdings:");
        holdings.values().forEach(stock ->
                System.out.printf("- %s: %d shares%n", stock.getTicker(), stock.getQuantity()));
    }

    private void showPortfolioValue() {
        double value = service.getPortfolioValue();
        System.out.printf("Total Portfolio Value: $%.2f%n", value);
    }
}