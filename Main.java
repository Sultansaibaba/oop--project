package main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class Main extends JFrame {
    // Manager object to handle ArrayList and file saving
    private ScrapManager manager = new ScrapManager();

    // GUI Components
    private JTextField txtName = new JTextField(12);
    private JTextField txtBuy = new JTextField(8);
    private JTextField txtSell = new JTextField(8);
    private JTextField txtQty = new JTextField(6);
    private JTextField txtSearch = new JTextField(12);

    private JButton btnAdd = new JButton("Add");
    private JButton btnEdit = new JButton("Edit");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnSearch = new JButton("Search");
    private JButton btnShowAll = new JButton("Show All");

    private JTable tblOrders;
    private DefaultTableModel tableModel;

    private JLabel lblInvestment = new JLabel("Total Investment: $0.0");
    private JLabel lblProfit = new JLabel("Total Profit: $0.0");

    public Main() {
        // Basic window setup
        setTitle("IT Scrap Management System");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window on screen
        setLayout(new BorderLayout(10, 10));

        // 1. TOP PANEL: Input boxes and main buttons
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(txtName);
        inputPanel.add(new JLabel("Buy Price:"));
        inputPanel.add(txtBuy);
        inputPanel.add(new JLabel("Sell Price:"));
        inputPanel.add(txtSell);
        inputPanel.add(new JLabel("Qty:"));
        inputPanel.add(txtQty);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(new JLabel("   Search:"));
        buttonPanel.add(txtSearch);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnShowAll);

        topPanel.add(inputPanel);
        topPanel.add(buttonPanel);
        add(topPanel, BorderLayout.NORTH);

        // 2. CENTER PANEL: Table to display orders
        String[] columns = {"Item Name", "Buy Price", "Sell Price", "Qty", "Investment", "Profit"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only so users use Edit button
            }
        };
        tblOrders = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblOrders);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        add(scrollPane, BorderLayout.CENTER);

        // 3. BOTTOM PANEL: Totals summary
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        lblInvestment.setFont(new Font("Arial", Font.BOLD, 14));
        lblProfit.setFont(new Font("Arial", Font.BOLD, 14));
        bottomPanel.add(lblInvestment);
        bottomPanel.add(lblProfit);
        add(bottomPanel, BorderLayout.SOUTH);

        // --- BUTTON ACTIONS ---

        // Add button
        btnAdd.addActionListener(e -> {
            try {
                String name = txtName.getText().trim();
                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter an item name!");
                    return;
                }
                double buy = Double.parseDouble(txtBuy.getText());
                double sell = Double.parseDouble(txtSell.getText());
                int qty = Integer.parseInt(txtQty.getText());

                manager.addOrder(name, buy, sell, qty);
                refreshTable(manager.getOrderList());
                clearFields();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers for prices and quantity!");
            }
        });

        // Edit button
        btnEdit.addActionListener(e -> {
            int row = tblOrders.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please click a row in the table first to edit!");
                return;
            }
            try {
                String name = txtName.getText().trim();
                double buy = Double.parseDouble(txtBuy.getText());
                double sell = Double.parseDouble(txtSell.getText());
                int qty = Integer.parseInt(txtQty.getText());

                manager.editOrder(row, name, buy, sell, qty);
                refreshTable(manager.getOrderList());
                clearFields();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
            }
        });

        // Delete button
        btnDelete.addActionListener(e -> {
            int row = tblOrders.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please click a row in the table first to delete!");
                return;
            }
            manager.deleteOrder(row);
            refreshTable(manager.getOrderList());
            clearFields();
        });

        // Search button
        btnSearch.addActionListener(e -> {
            String keyword = txtSearch.getText();
            refreshTable(manager.searchOrder(keyword));
        });

        // Show All button
        btnShowAll.addActionListener(e -> {
            txtSearch.setText("");
            refreshTable(manager.getOrderList());
        });

        // Fill input boxes when a user clicks a table row
        tblOrders.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblOrders.getSelectedRow();
                if (row >= 0) {
                    txtName.setText(tableModel.getValueAt(row, 0).toString());
                    txtBuy.setText(tableModel.getValueAt(row, 1).toString());
                    txtSell.setText(tableModel.getValueAt(row, 2).toString());
                    txtQty.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });

        // Load saved data from scrap_data.txt when app starts
        manager.loadFromFile();
        refreshTable(manager.getOrderList());
    }

    // Update JTable and bottom total labels
    private void refreshTable(ArrayList<ScrapOrder> list) {
        tableModel.setRowCount(0); // Clear old rows
        for (ScrapOrder order : list) {
            tableModel.addRow(new Object[]{
                order.getItemName(),
                order.getBuyPrice(),
                order.getSellPrice(),
                order.getQuantity(),
                order.getTotalInvestment(),
                order.getTotalProfit()
            });
        }
        lblInvestment.setText("Total Investment: $" + manager.getOverallInvestment());
        lblProfit.setText("Total Profit: $" + manager.getOverallProfit());
    }

    // Clear text boxes after adding/editing/deleting
    private void clearFields() {
        txtName.setText("");
        txtBuy.setText("");
        txtSell.setText("");
        txtQty.setText("");
    }

    // Start the GUI application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}
