package main;

import java.io.*;
import java.util.ArrayList;

public class ScrapManager {
    private ArrayList<ScrapOrder> orderList = new ArrayList<>();
    private final String FILE_NAME = "scrap_data.txt";

    // Get the whole list (used to fill the GUI table)
    public ArrayList<ScrapOrder> getOrderList() {
        return orderList;
    }

    // 1. Add a new order from GUI text fields
    public void addOrder(String name, double buy, double sell, int qty) {
        ScrapOrder newOrder = new ScrapOrder(name, buy, sell, qty);
        orderList.add(newOrder);
        saveToFile();
    }

    // 2. Edit an existing order selected in the table
    public void editOrder(int index, String name, double buy, double sell, int qty) {
        if (index >= 0 && index < orderList.size()) {
            ScrapOrder order = orderList.get(index);
            order.setItemName(name);
            order.setBuyPrice(buy);
            order.setSellPrice(sell);
            order.setQuantity(qty);
            order.updateTotals();
            saveToFile();
        }
    }

    // 3. Delete an order selected in the table
    public void deleteOrder(int index) {
        if (index >= 0 && index < orderList.size()) {
            orderList.remove(index);
            saveToFile();
        }
    }

    // 4. Search orders and return matching list
    public ArrayList<ScrapOrder> searchOrder(String keyword) {
        ArrayList<ScrapOrder> results = new ArrayList<>();
        for (ScrapOrder order : orderList) {
            if (order.getItemName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(order);
            }
        }
        return results;
    }

    // 5. Calculate Total Investment
    public double getOverallInvestment() {
        double total = 0;
        for (ScrapOrder order : orderList) {
            total += order.getTotalInvestment();
        }
        return total;
    }

    // 6. Calculate Total Profit
    public double getOverallProfit() {
        double total = 0;
        for (ScrapOrder order : orderList) {
            total += order.getTotalProfit();
        }
        return total;
    }

    // Save to scrap_data.txt
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (ScrapOrder order : orderList) {
                writer.write(order.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // Load from scrap_data.txt
    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            orderList.clear();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    orderList.add(new ScrapOrder(
                        parts[0],
                        Double.parseDouble(parts[1]),
                        Double.parseDouble(parts[2]),
                        Integer.parseInt(parts[3])
                    ));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}
