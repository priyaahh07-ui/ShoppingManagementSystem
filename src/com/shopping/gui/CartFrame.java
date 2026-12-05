
package com.shopping.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;

import com.shopping.database.DBConnection;

public class CartFrame extends JFrame {

    private final Color sage = new Color(126, 145, 119);
    private final Color darkSage = new Color(76, 91, 70);
    private final Color cream = new Color(249, 247, 241);
    private final Color champagne = new Color(237, 229, 215);
    private final Color charcoal = new Color(67, 65, 58);
    private final Color white = Color.WHITE;

    private JComboBox<String> customerBox;
    private JComboBox<String> productBox;
    private JTextField quantityField;
    private JTable table;
    private DefaultTableModel model;
    private JLabel totalLabel;

    public CartFrame() {

        setTitle("Shopping Management System - Cart");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(cream);
        main.setBorder(new EmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(darkSage);
        header.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("🛒  SHOPPING CART");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(white);

        JLabel subtitle = new JLabel("Manage your selected products");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(cream);

        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 15, 15));
        inputPanel.setBackground(champagne);
        inputPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        customerBox = new JComboBox<>();
        productBox = new JComboBox<>();
        quantityField = new JTextField();

        inputPanel.add(createFieldPanel("👤 Select Customer", customerBox));
        inputPanel.add(createFieldPanel("📦 Select Product", productBox));
        inputPanel.add(createFieldPanel("🔢 Quantity", quantityField));

        JButton addButton = createButton("＋ ADD TO CART");
        JButton removeButton = createButton("✕ REMOVE ITEM");
        JButton placeButton = createButton("✓ PLACE ORDER");
        JButton clearButton = createButton("↻ CLEAR");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        buttonPanel.setBackground(cream);
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(placeButton);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBackground(cream);
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // CART TABLE
        model = new DefaultTableModel(
            new String[]{"Product ID", "Product Name", "Quantity", "Price", "Subtotal"}, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setForeground(charcoal);
        table.setBackground(white);
        table.setSelectionBackground(champagne);
        table.setSelectionForeground(charcoal);
        table.getTableHeader().setBackground(sage);
        table.getTableHeader().setForeground(white);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(sage));

        // TOTAL PANEL
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(champagne);
        bottomPanel.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel totalHeading = new JLabel("💰 GRAND TOTAL");
        totalHeading.setFont(new Font("Arial", Font.BOLD, 18));
        totalHeading.setForeground(darkSage);

        totalLabel = new JLabel("₹ 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 24));
        totalLabel.setForeground(darkSage);

        bottomPanel.add(totalHeading, BorderLayout.WEST);
        bottomPanel.add(totalLabel, BorderLayout.EAST);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(cream);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(bottomPanel, BorderLayout.SOUTH);

        main.add(topPanel, BorderLayout.NORTH);
        main.add(centerPanel, BorderLayout.CENTER);

        add(main);

        loadCustomers();
        loadProducts();

        addButton.addActionListener(e -> addToCart());
        removeButton.addActionListener(e -> removeItem());
        clearButton.addActionListener(e -> clearCart());
        placeButton.addActionListener(e -> placeOrder());

        setVisible(true);
    }

    private JPanel createFieldPanel(String text, JComponent field) {

        JPanel panel = new JPanel(new BorderLayout(5, 8));
        panel.setBackground(champagne);

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(darkSage);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(200, 35));

        panel.add(label, BorderLayout.NORTH);
        panel.add(field, BorderLayout.CENTER);

        return panel;
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(sage);
        button.setForeground(white);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 18, 12, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private void loadCustomers() {

        customerBox.removeAllItems();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT customer_id, customer_name FROM customers")) {

            while (rs.next()) {
                customerBox.addItem(
                    rs.getInt("customer_id") + " - " +
                    rs.getString("customer_name")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void loadProducts() {

        productBox.removeAllItems();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT product_id, product_name, price FROM products")) {

            while (rs.next()) {
                productBox.addItem(
                    rs.getInt("product_id") + " - " +
                    rs.getString("product_name") + " - ₹" +
                    rs.getDouble("price")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void addToCart() {

        try {
            if (customerBox.getSelectedItem() == null ||
                productBox.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Select customer and product!");
                return;
            }

            int productId = Integer.parseInt(
                productBox.getSelectedItem().toString().split(" - ")[0]
            );

            int quantity = Integer.parseInt(quantityField.getText().trim());

            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Enter a valid quantity!");
                return;
            }

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(
                     "SELECT product_name, price, stock FROM products WHERE product_id=?")) {

                ps.setInt(1, productId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        JOptionPane.showMessageDialog(this, "Product not found!");
                        return;
                    }

                    int stock = rs.getInt("stock");

                    if (quantity > stock) {
                        JOptionPane.showMessageDialog(this, "Not enough stock available!");
                        return;
                    }

                    String name = rs.getString("product_name");
                    double price = rs.getDouble("price");

                    model.addRow(new Object[]{
                        productId, name, quantity, price, quantity * price
                    });

                    updateTotal();
                    quantityField.setText("");
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid quantity!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void removeItem() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select an item to remove!");
            return;
        }

        model.removeRow(selectedRow);
        updateTotal();
    }

    private void clearCart() {

        model.setRowCount(0);
        updateTotal();
    }

    private void updateTotal() {

        double total = 0;

        for (int i = 0; i < model.getRowCount(); i++) {
            total += Double.parseDouble(model.getValueAt(i, 4).toString());
        }

        totalLabel.setText(String.format("₹ %.2f", total));
    }

    private void placeOrder() {

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Cart is empty!");
            return;
        }

        if (customerBox.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Select a customer!");
            return;
        }

        int customerId = Integer.parseInt(
            customerBox.getSelectedItem().toString().split(" - ")[0]
        );

        Connection con = null;

        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            double total = 0;

            for (int i = 0; i < model.getRowCount(); i++) {
                total += Double.parseDouble(model.getValueAt(i, 4).toString());
            }

            String orderSql =
                "INSERT INTO orders (customer_id, total_amount) VALUES (?, ?)";

            int orderId;

            try (PreparedStatement ps = con.prepareStatement(
                    orderSql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, customerId);
                ps.setDouble(2, total);
                ps.executeUpdate();

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) {
                        throw new SQLException("Order ID was not generated.");
                    }
                    orderId = keys.getInt(1);
                }
            }

            String itemSql =
                "INSERT INTO order_items (order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";

            String stockSql =
                "UPDATE products SET stock = stock - ? WHERE product_id = ? AND stock >= ?";

            try (PreparedStatement itemPs = con.prepareStatement(itemSql);
                 PreparedStatement stockPs = con.prepareStatement(stockSql)) {

                for (int i = 0; i < model.getRowCount(); i++) {

                    int productId = Integer.parseInt(
                        model.getValueAt(i, 0).toString()
                    );

                    int quantity = Integer.parseInt(
                        model.getValueAt(i, 2).toString()
                    );

                    double price = Double.parseDouble(
                        model.getValueAt(i, 3).toString()
                    );

                    stockPs.setInt(1, quantity);
                    stockPs.setInt(2, productId);
                    stockPs.setInt(3, quantity);

                    if (stockPs.executeUpdate() == 0) {
                        throw new SQLException(
                            "Insufficient stock for product ID: " + productId
                        );
                    }

                    itemPs.setInt(1, orderId);
                    itemPs.setInt(2, productId);
                    itemPs.setInt(3, quantity);
                    itemPs.setDouble(4, price);
                    itemPs.executeUpdate();
                }
            }

            con.commit();

            JOptionPane.showMessageDialog(
                this,
                "Order placed successfully!\nOrder ID: " + orderId,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

            model.setRowCount(0);
            updateTotal();
            loadProducts();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            JOptionPane.showMessageDialog(this, e.getMessage());

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CartFrame());
    }
}
