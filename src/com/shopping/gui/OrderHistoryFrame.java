
package com.shopping.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;

import com.shopping.database.DBConnection;

public class OrderHistoryFrame extends JFrame {

    private final Color sage = new Color(126, 145, 119);
    private final Color darkSage = new Color(76, 91, 70);
    private final Color cream = new Color(249, 247, 241);
    private final Color champagne = new Color(237, 229, 215);
    private final Color charcoal = new Color(67, 65, 58);
    private final Color white = Color.WHITE;

    private JTable table;
    private DefaultTableModel model;

    public OrderHistoryFrame() {

        setTitle("Shopping Management System - Order History");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(cream);
        main.setBorder(new EmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(darkSage);
        header.setBorder(new EmptyBorder(22, 20, 22, 20));

        JLabel title = new JLabel("📋  ORDER HISTORY");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(white);

        JLabel subtitle = new JLabel("View and manage all customer orders");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(cream);

        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        // TABLE
        model = new DefaultTableModel(
            new String[]{
                "Order ID",
                "Customer ID",
                "Customer Name",
                "Total Amount",
                "Order Date"
            }, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setForeground(charcoal);
        table.setBackground(white);
        table.setSelectionBackground(champagne);
        table.setSelectionForeground(charcoal);

        table.getTableHeader().setBackground(sage);
        table.getTableHeader().setForeground(white);
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
            BorderFactory.createLineBorder(sage)
        );

        // BUTTONS
        JButton refreshButton = createButton("↻ REFRESH");
        JButton detailsButton = createButton("🔍 VIEW DETAILS");

        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 12)
        );
        buttonPanel.setBackground(cream);

        buttonPanel.add(refreshButton);
        buttonPanel.add(detailsButton);

        main.add(header, BorderLayout.NORTH);
        main.add(scrollPane, BorderLayout.CENTER);
        main.add(buttonPanel, BorderLayout.SOUTH);

        add(main);

        refreshButton.addActionListener(e -> loadOrders());
        detailsButton.addActionListener(e -> viewDetails());

        loadOrders();

        setVisible(true);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(sage);
        button.setForeground(white);
        button.setFocusPainted(false);
        button.setBorder(
            new EmptyBorder(12, 20, 12, 20)
        );
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    private void loadOrders() {

        model.setRowCount(0);

        String sql =
            "SELECT o.order_id, o.customer_id, " +
            "c.customer_name, o.total_amount, o.order_date " +
            "FROM orders o " +
            "JOIN customers c ON o.customer_id = c.customer_id " +
            "ORDER BY o.order_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("order_id"),
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    "₹ " + rs.getDouble("total_amount"),
                    rs.getTimestamp("order_date")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to load orders: " + e.getMessage()
            );
        }
    }

    private void viewDetails() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                this,
                "Please select an order!"
            );
            return;
        }

        String orderId =
            table.getValueAt(selectedRow, 0).toString();

        String customer =
            table.getValueAt(selectedRow, 2).toString();

        String amount =
            table.getValueAt(selectedRow, 3).toString();

        JOptionPane.showMessageDialog(
            this,
            "ORDER DETAILS\n\n" +
            "Order ID: " + orderId + "\n" +
            "Customer: " + customer + "\n" +
            "Total Amount: " + amount,
            "Order Information",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
            () -> new OrderHistoryFrame()
        );
    }
}

