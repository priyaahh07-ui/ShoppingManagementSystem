
package com.shopping.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

import com.shopping.database.DBConnection;

public class CustomerFrame extends JFrame {

    JTextField idField, nameField, phoneField, emailField;
    JTable table;
    DefaultTableModel model;

    public CustomerFrame() {

        setTitle("Customer Management System");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        main.setBackground(new Color(249, 247, 241));

        // TITLE
        JLabel title = new JLabel(
                "CUSTOMER MANAGEMENT",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(76, 91, 70));

        main.add(title, BorderLayout.NORTH);

        // FORM
        JPanel form = new JPanel(new GridLayout(4, 2, 15, 15));
        form.setBackground(new Color(249, 247, 241));
        form.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        idField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();

        idField.setEditable(false);

        form.add(new JLabel("Customer ID:"));
        form.add(idField);

        form.add(new JLabel("Customer Name:"));
        form.add(nameField);

        form.add(new JLabel("Phone Number:"));
        form.add(phoneField);

        form.add(new JLabel("Email Address:"));
        form.add(emailField);

        // BUTTONS
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        buttons.setBackground(new Color(249, 247, 241));

        JButton add = createButton("ADD");
        JButton update = createButton("UPDATE");
        JButton delete = createButton("DELETE");
        JButton clear = createButton("CLEAR");
        JButton refresh = createButton("REFRESH");

        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(clear);
        buttons.add(refresh);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(249, 247, 241));
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        // TABLE
        model = new DefaultTableModel(
                new String[]{"Customer ID", "Customer Name",
                        "Phone", "Email"}, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(table);

        main.add(top, BorderLayout.CENTER);
        main.add(scroll, BorderLayout.SOUTH);

        // FIX TABLE HEIGHT
        scroll.setPreferredSize(new Dimension(850, 250));

        add(main);

        // BUTTON ACTIONS
        add.addActionListener(e -> addCustomer());
        update.addActionListener(e -> updateCustomer());
        delete.addActionListener(e -> deleteCustomer());
        clear.addActionListener(e -> clearFields());
        refresh.addActionListener(e -> loadCustomers());

        // SELECT TABLE ROW
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && table.getSelectedRow() != -1) {

                int row = table.getSelectedRow();

                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                phoneField.setText(model.getValueAt(row, 2).toString());
                emailField.setText(model.getValueAt(row, 3).toString());
            }
        });

        loadCustomers();

        setVisible(true);
    }

    // BUTTON DESIGN
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(new Color(76, 91, 70));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(115, 38));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // ADD CUSTOMER
    private void addCustomer() {

        if (nameField.getText().trim().isEmpty()
                || phoneField.getText().trim().isEmpty()
                || emailField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all customer details!");

            return;
        }

        String sql = "INSERT INTO customers "
                + "(customer_name, phone, email) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, phoneField.getText().trim());
            ps.setString(3, emailField.getText().trim());

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "Customer Added Successfully!");

                clearFields();
                loadCustomers();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // LOAD ALL CUSTOMERS
    private void loadCustomers() {

        model.setRowCount(0);

        String sql = "SELECT customer_id, customer_name, phone, email "
                + "FROM customers ORDER BY customer_id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("phone"),
                        rs.getString("email")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Loading Error: " + e.getMessage());
        }
    }

    // UPDATE CUSTOMER
    private void updateCustomer() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select a customer from the table!");
            return;
        }

        String sql = "UPDATE customers SET customer_name=?, "
                + "phone=?, email=? WHERE customer_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nameField.getText().trim());
            ps.setString(2, phoneField.getText().trim());
            ps.setString(3, emailField.getText().trim());
            ps.setInt(4, Integer.parseInt(idField.getText()));

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "Customer Updated Successfully!");

                clearFields();
                loadCustomers();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // DELETE CUSTOMER
    private void deleteCustomer() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select a customer first!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM customers WHERE customer_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(idField.getText()));

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "Customer Deleted Successfully!");

                clearFields();
                loadCustomers();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // CLEAR FIELDS
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");

        table.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new CustomerFrame());
    }
}

