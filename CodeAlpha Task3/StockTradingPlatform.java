import java.util.HashMap;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User("Nishanthi", 100000);

        HashMap<String, Stock> market = new HashMap<>();

        market.put("TCS", new Stock("TCS", 3800));
        market.put("INFOSYS", new Stock("INFOSYS", 1600));
        market.put("RELIANCE", new Stock("RELIANCE", 2900));
        market.put("HDFCBANK", new Stock("HDFCBANK", 1700));

        while (true) {

            System.out.println("\n========== STOCK TRADING PLATFORM ==========");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Stocks");
                    System.out.println("-----------------------------");

                    for (Stock stock : market.values()) {
                        stock.displayStock();
                    }

                    break;

                case 2:

                    System.out.print("Enter Stock Name: ");
                    String buyStock = sc.nextLine().toUpperCase();

                    if (!market.containsKey(buyStock)) {
                        System.out.println("Stock not found!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    Stock stock = market.get(buyStock);

                    double amount = stock.getPrice() * buyQty;

                    if (user.getBalance() >= amount) {

                        user.deductBalance(amount);
                        user.buyStock(buyStock, buyQty);

                        Transaction t = new Transaction("BUY", buyStock, buyQty, stock.getPrice());

                        System.out.println("\nStock Purchased Successfully!");
                        t.displayTransaction();

                    } else {
                        System.out.println("Insufficient Balance!");
                    }

                    break;

                case 3:

                    System.out.print("Enter Stock Name: ");
                    String sellStock = sc.nextLine().toUpperCase();

                    if (!market.containsKey(sellStock)) {
                        System.out.println("Stock not found!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    if (user.sellStock(sellStock, sellQty)) {

                        Stock sell = market.get(sellStock);

                        double money = sell.getPrice() * sellQty;

                        user.addBalance(money);

                        Transaction t = new Transaction("SELL", sellStock, sellQty, sell.getPrice());

                        System.out.println("\nStock Sold Successfully!");
                        t.displayTransaction();

                    } else {

                        System.out.println("You don't have enough shares.");
                    }

                    break;

                case 4:

                    user.showPortfolio();

                    break;

                case 5:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }
} 
