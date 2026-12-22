// Pillar 1: Abstraction (abstract class)
package main;

public abstract class ScrapItem {
    // Pillar 2: Encapsulation (private variables)
    private String itemName;
    private double buyPrice;
    private double sellPrice;

    // Constructor to set basic item details
    public ScrapItem(String itemName, double buyPrice, double sellPrice) {
        this.itemName = itemName;
        this.buyPrice = buyPrice;
        this.sellPrice = sellPrice;
    }

    // Abstract method (no body here, child class must write it)
    public abstract double calculateProfit();

    // Getters and Setters to access private fields safely
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getBuyPrice() {
        return buyPrice;
    }

    public void setBuyPrice(double buyPrice) {
        this.buyPrice = buyPrice;
    }

    public double getSellPrice() {
        return sellPrice;
    }

    public void setSellPrice(double sellPrice) {
        this.sellPrice = sellPrice;
    }
}
