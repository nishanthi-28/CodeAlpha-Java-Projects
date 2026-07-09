public class Transaction {

    private String type;
    private String stockName;
    private int quantity;
    private double price;

    public Transaction(String type, String stockName, int quantity, double price) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public String getStockName() {
        return stockName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void displayTransaction() {

        System.out.println("--------------------------------");
        System.out.println("Transaction Type : " + type);
        System.out.println("Stock Name       : " + stockName);
        System.out.println("Quantity         : " + quantity);
        System.out.println("Price per Share  : ₹" + price);
        System.out.println("Total Amount     : ₹" + (price * quantity));
        System.out.println("--------------------------------");
    }
} 
