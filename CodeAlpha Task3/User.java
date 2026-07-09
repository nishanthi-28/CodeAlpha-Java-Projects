import java.util.HashMap;

public class User {

    private String name;
    private double balance;
    private HashMap<String, Integer> portfolio;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        portfolio = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public void deductBalance(double amount) {
        balance -= amount;
    }

    public void buyStock(String stockName, int quantity) {
        portfolio.put(stockName,
                portfolio.getOrDefault(stockName, 0) + quantity);
    }

    public boolean sellStock(String stockName, int quantity) {

        if (!portfolio.containsKey(stockName))
            return false;

        int currentQty = portfolio.get(stockName);

        if (currentQty < quantity)
            return false;

        if (currentQty == quantity)
            portfolio.remove(stockName);
        else
            portfolio.put(stockName, currentQty - quantity);

        return true;
    }

    public void showPortfolio() {

        System.out.println("\n===== PORTFOLIO =====");

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased.");
            return;
        }

        for (String stock : portfolio.keySet()) {
            System.out.println(stock + " : " + portfolio.get(stock) + " shares");
        }

        System.out.println("Available Balance : ₹" + balance);
    }
} 