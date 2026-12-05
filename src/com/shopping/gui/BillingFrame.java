


package com.shopping.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.shopping.database.DBConnection;

public class BillingFrame extends JFrame {

    private final Color sage = new Color(126, 145, 119);
    private final Color darkSage = new Color(76, 91, 70);
    private final Color cream = new Color(249, 247, 241);
    private final Color champagne = new Color(237, 229, 215);
    private final Color charcoal = new Color(67, 65, 58);
    private final Color white = Color.WHITE;

    private JComboBox<String> customerBox;
    private JComboBox<String> orderBox;

    private JLabel customerLabel;
    private JLabel orderDateLabel;
    private JLabel subtotalLabel;
    private JLabel gstLabel;
    private JLabel totalLabel;

    private JTextArea billArea;

    private double subtotal = 0;
    private final double gstRate = 0.05;

    public BillingFrame() {

        setTitle("Shopping Management System - Billing");
        setSize(1000, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(cream);
        main.setBorder(new EmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(darkSage);
        header.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("🧾  BILLING MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(white);

        JLabel subtitle = new JLabel("Generate and view customer bills");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(cream);

        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        // SELECTION PANEL
        customerBox = new JComboBox<>();
        orderBox = new JComboBox<>();

        JPanel selection = new JPanel(new GridLayout(2, 2, 15, 12));
        selection.setBackground(champagne);
        selection.setBorder(new EmptyBorder(18, 20, 18, 20));

        selection.add(createLabel("👤 Select Customer"));
        selection.add(customerBox);
        selection.add(createLabel("📦 Select Order"));
        selection.add(orderBox);

        customerBox.setFont(new Font("Arial", Font.PLAIN, 14));
        orderBox.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setBackground(cream);
        top.add(header, BorderLayout.NORTH);
        top.add(selection, BorderLayout.CENTER);

        // BILL AREA
        billArea = new JTextArea();
        billArea.setEditable(false);
        billArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        billArea.setBackground(white);
        billArea.setForeground(charcoal);
        billArea.setMargin(new Insets(20, 20, 20, 20));

        JScrollPane billScroll = new JScrollPane(billArea);
        billScroll.setBorder(BorderFactory.createLineBorder(sage));

        // TOTAL PANEL
        JPanel totals = new JPanel(new GridLayout(3, 2, 10, 12));
        totals.setBackground(champagne);
        totals.setBorder(new EmptyBorder(18, 20, 18, 20));

        subtotalLabel = new JLabel("₹ 0.00");
        gstLabel = new JLabel("₹ 0.00");
        totalLabel = new JLabel("₹ 0.00");

        totals.add(createLabel("Subtotal"));
        totals.add(subtotalLabel);

        totals.add(createLabel("GST (5%)"));
        totals.add(gstLabel);

        JLabel grandHeading = createLabel("GRAND TOTAL");
        grandHeading.setFont(new Font("Arial", Font.BOLD, 17));

        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        totalLabel.setForeground(darkSage);

        totals.add(grandHeading);
        totals.add(totalLabel);

        // BUTTONS
        JButton generateButton = createButton("✓ GENERATE BILL");
        JButton printButton = createButton("🖨 PRINT BILL");
        JButton clearButton = createButton("↻ CLEAR");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        buttons.setBackground(cream);

        buttons.add(generateButton);
        buttons.add(printButton);
        buttons.add(clearButton);

        JPanel bottom = new JPanel(new BorderLayout(10, 10));
        bottom.setBackground(cream);
        bottom.add(totals, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(cream);
        center.add(billScroll, BorderLayout.CENTER);
        center.add(bottom, BorderLayout.SOUTH);

        main.add(top, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);

        add(main);

        loadCustomers();

        customerBox.addActionListener(e -> loadOrders());

        generateButton.addActionListener(e -> generateBill());

        printButton.addActionListener(e -> printBill());

        clearButton.addActionListener(e -> clearBill());

        setVisible(true);
    }

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(darkSage);

        return label;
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

    private void loadOrders() {

        orderBox.removeAllItems();

        if (customerBox.getSelectedItem() == null) {
            return;
        }

        int customerId = Integer.parseInt(
            customerBox.getSelectedItem().toString().split(" - ")[0]
        );

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT order_id FROM orders WHERE customer_id=? ORDER BY order_id DESC")) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    orderBox.addItem(
                        String.valueOf(rs.getInt("order_id"))
                    );
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void generateBill() {

        if (customerBox.getSelectedItem() == null ||
            orderBox.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                this, "Please select customer and order!"
            );
            return;
        }

        int orderId = Integer.parseInt(
            orderBox.getSelectedItem().toString()
        );

        int customerId = Integer.parseInt(
            customerBox.getSelectedItem().toString().split(" - ")[0]
        );

        String customerName =
            customerBox.getSelectedItem().toString().split(" - ", 2)[1];

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT product_id, quantity, price FROM order_items WHERE order_id=?")) {

            ps.setInt(1, orderId);

            subtotal = 0;

            StringBuilder bill = new StringBuilder();

            bill.append("          SHOPPING MANAGEMENT SYSTEM\n");
            bill.append("              CUSTOMER INVOICE\n");
            bill.append("==============================================\n");
            bill.append("Order ID     : ").append(orderId).append("\n");
            bill.append("Customer ID  : ").append(customerId).append("\n");
            bill.append("Customer Name: ").append(customerName).append("\n");
            bill.append("Date         : ")
                 .append(new SimpleDateFormat("dd-MM-yyyy HH:mm")
                 .format(new Date())).append("\n");
            bill.append("==============================================\n");
            bill.append(String.format("%-18s %5s %10s\n",
                "Product ID", "Qty", "Amount"));
            bill.append("----------------------------------------------\n");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    int productId = rs.getInt("product_id");
                    int quantity = rs.getInt("quantity");
                    double price = rs.getDouble("price");

                    double amount = quantity * price;
                    subtotal += amount;

                    bill.append(String.format(
                        "%-18d %5d %10.2f\n",
                        productId, quantity, amount
                    ));
                }
            }

            double gst = subtotal * gstRate;
            double grandTotal = subtotal + gst;

            bill.append("==============================================\n");

            billArea.setText(bill.toString());

            subtotalLabel.setText(String.format("₹ %.2f", subtotal));
            gstLabel.setText(String.format("₹ %.2f", gst));
            totalLabel.setText(String.format("₹ %.2f", grandTotal));

            billArea.append(String.format(
                "\nSubtotal:     ₹ %.2f\nGST (5%%):     ₹ %.2f\nGRAND TOTAL:  ₹ %.2f\n",
                subtotal, gst, grandTotal
            ));

            billArea.append("==============================================\n");
            billArea.append("          THANK YOU FOR SHOPPING!\n");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this, "Unable to generate bill: " + e.getMessage()
            );
        }
    }

    private void printBill() {

        if (billArea.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Generate a bill first!");
            return;
        }

        try {
            billArea.print();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void clearBill() {

        billArea.setText("");
        subtotal = 0;

        subtotalLabel.setText("₹ 0.00");
        gstLabel.setText("₹ 0.00");
        totalLabel.setText("₹ 0.00");

        orderBox.setSelectedIndex(-1);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BillingFrame());
    }
}
