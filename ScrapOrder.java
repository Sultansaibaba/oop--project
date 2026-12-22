// Pillar 3: Inheritance (ScrapOrder inherits from ScrapItem)
package main;

public class ScrapOrder extends ScrapItem {
    // Encapsulation: private fields for order details
    private int quantity;
    private double totalInvestment;
    private double totalProfit;

    // Constructor
    public ScrapOrder(String itemName, double buyPrice, double sellPrice, int quantity) {
        // Call parent class (ScrapItem) constructor
        super(itemName, buyPrice, sellPrice);
        this.quantity = quantity;
        // Calculate investment and profit automatically
        this.totalInvestment = buyPrice * quantity;
        this.totalProfit = calculateProfit();
    }

    // Pillar 4: Polymorphism (Overriding the parent's abstract method)
    @Override
    public double calculateProfit() {
        return (getSellPrice() - getBuyPrice()) * quantity;
    }

    // Helper method to recalculate values if prices or quantity change during Edit
    public void updateTotals() {
        this.totalInvestment = getBuyPrice() * quantity;
        this.totalProfit = calculateProfit();
    }

    // Getters and Setters
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        updateTotals();
    }

    public double getTotalInvestment() {
        return totalInvestment;
    }

    public double getTotalProfit() {
        return totalProfit;
    }

    // Format data nicely for saving to text file (comma separated)
    public String toFileString() {
        return getItemName() + "," + getBuyPrice() + "," + getSellPrice() + "," + quantity;
    }

    // Display order details clearly on screen
    public void displayOrder(int index) {
        System.out.println((index + 1) + ". Item: " + getItemName() +
                " | Buy: $" + getBuyPrice() +
                " | Sell: $" + getSellPrice() +
                " | Qty: " + quantity +
                " | Investment: $" + totalInvestment +
                " | Profit: $" + totalProfit);
    }
}
