
package com.shopping.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.*;

import com.shopping.database.DBConnection;

public class ProductFrame extends JFrame {

    Color sage = new Color(126, 145, 119);
    Color darkSage = new Color(76, 91, 70);
    Color cream = new Color(249, 247, 241);
    Color champagne = new Color(237, 229, 215);
    Color charcoal = new Color(67, 65, 58);
    Color white = Color.WHITE;

    JTextField idField, nameField, categoryField,
               priceField, stockField;

    JTable table;
    DefaultTableModel model;

    public ProductFrame() {

        setTitle("Product Management");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(cream);
        main.setBorder(new EmptyBorder(25, 30, 25, 30));

        // HEADER
        JLabel title = new JLabel("✦  PRODUCT MANAGEMENT");
        title.setFont(new Font("Serif", Font.BOLD, 29));
        title.setForeground(darkSage);

        JLabel subtitle = new JLabel(
                "Manage your store products easily");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(charcoal);

        JPanel heading = new JPanel();
        heading.setLayout(new BoxLayout(heading, BoxLayout.Y_AXIS));
        heading.setBackground(cream);
        heading.add(title);
        heading.add(Box.createVerticalStrut(7));
        heading.add(subtitle);

        main.add(heading, BorderLayout.NORTH);

        // FORM PANEL
        JPanel formCard = new JPanel(new BorderLayout(15, 15));
        formCard.setBackground(white);
        formCard.setBorder(new EmptyBorder(22, 25, 22, 25));

        JLabel formTitle = new JLabel("  Product Details");
        formTitle.setFont(new Font("Serif", Font.BOLD, 21));
        formTitle.setForeground(darkSage);

        JPanel fields = new JPanel(new GridLayout(3, 4, 15, 15));
        fields.setBackground(white);

        idField = new JTextField();
        nameField = new JTextField();
        categoryField = new JTextField();
        priceField = new JTextField();
        stockField = new JTextField();

        idField.setEditable(false);

        styleField(idField);
        styleField(nameField);
        styleField(categoryField);
        styleField(priceField);
        styleField(stockField);

        fields.add(createLabel("Product ID"));
        fields.add(idField);

        fields.add(createLabel("Product Name"));
        fields.add(nameField);

        fields.add(createLabel("Category"));
        fields.add(categoryField);

        fields.add(createLabel("Price"));
        fields.add(priceField);

        fields.add(createLabel("Stock"));
        fields.add(stockField);

        fields.add(new JLabel(""));

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 5));
        buttons.setBackground(white);

        JButton add = createButton("＋ ADD");
        JButton update = createButton("✎ UPDATE");
        JButton delete = createButton("✕ DELETE");
        JButton clear = createButton("↺ CLEAR");
        JButton refresh = createButton("⟳ REFRESH");

        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);
        buttons.add(clear);
        buttons.add(refresh);

        formCard.add(formTitle, BorderLayout.NORTH);
        formCard.add(fields, BorderLayout.CENTER);
        formCard.add(buttons, BorderLayout.SOUTH);

        // TABLE
        model = new DefaultTableModel(
                new String[]{
                    "Product ID", "Product Name",
                    "Category", "Price", "Stock"
                }, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setForeground(charcoal);
        table.setBackground(white);
        table.setSelectionBackground(champagne);
        table.setSelectionForeground(charcoal);
        table.setGridColor(new Color(235, 230, 218));

        table.getTableHeader().setBackground(darkSage);
        table.getTableHeader().setForeground(white);
        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 38));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        JPanel tableCard = new JPanel(new BorderLayout(10, 12));
        tableCard.setBackground(white);
        tableCard.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel tableTitle = new JLabel("  ✦  Product Inventory");
        tableTitle.setFont(new Font("Serif", Font.BOLD, 21));
        tableTitle.setForeground(darkSage);

        tableCard.add(tableTitle, BorderLayout.NORTH);
        tableCard.add(scroll, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(20, 20));
        center.setBackground(cream);
        center.add(formCard, BorderLayout.NORTH);
        center.add(tableCard, BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        add(main);

        // BUTTON ACTIONS
        add.addActionListener(e -> addProduct());
        update.addActionListener(e -> updateProduct());
        delete.addActionListener(e -> deleteProduct());
        clear.addActionListener(e -> clearFields());
        refresh.addActionListener(e -> loadProducts());

        // TABLE SELECTION
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && table.getSelectedRow() != -1) {

                int r = table.getSelectedRow();

                idField.setText(model.getValueAt(r, 0).toString());
                nameField.setText(model.getValueAt(r, 1).toString());
                categoryField.setText(model.getValueAt(r, 2).toString());
                priceField.setText(model.getValueAt(r, 3).toString());
                stockField.setText(model.getValueAt(r, 4).toString());
            }
        });

        loadProducts();
        setVisible(true);
    }

    // LABEL DESIGN
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setForeground(charcoal);

        return label;
    }

    // TEXT FIELD DESIGN
    private void styleField(JTextField field) {

        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setForeground(charcoal);
        field.setBackground(cream);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(champagne),
                new EmptyBorder(8, 10, 8, 10)
        ));
    }

    // BUTTON DESIGN
    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(white);
        button.setBackground(darkSage);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 15, 12, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(sage);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(darkSage);
            }
        });

        return button;
    }

    // ADD PRODUCT
    private void addProduct() {

        if (nameField.getText().trim().isEmpty()
                || categoryField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()
                || stockField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all product details!");
            return;
        }

        String sql = "INSERT INTO products "
                + "(category, product_name, stock, price) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, categoryField.getText().trim());
            ps.setString(2, nameField.getText().trim());
            ps.setInt(3, Integer.parseInt(stockField.getText().trim()));
            ps.setDouble(4, Double.parseDouble(priceField.getText().trim()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Product Added Successfully!");

            clearFields();
            loadProducts();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // LOAD PRODUCTS
    private void loadProducts() {

        model.setRowCount(0);

        String sql = "SELECT * FROM products ORDER BY product_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("stock")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Loading Error: " + e.getMessage());
        }
    }

    // UPDATE PRODUCT
    private void updateProduct() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select a product!");
            return;
        }

        String sql = "UPDATE products SET category=?, "
                + "product_name=?, stock=?, price=? "
                + "WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, categoryField.getText().trim());
            ps.setString(2, nameField.getText().trim());
            ps.setInt(3, Integer.parseInt(stockField.getText().trim()));
            ps.setDouble(4, Double.parseDouble(priceField.getText().trim()));
            ps.setInt(5, Integer.parseInt(idField.getText()));

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this,
                        "Product Updated Successfully!");
                clearFields();
                loadProducts();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }

    // DELETE PRODUCT
    private void deleteProduct() {

        if (idField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please select a product!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM products WHERE product_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(idField.getText()));

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this,
                        "Product Deleted Successfully!");
                clearFields();
                loadProducts();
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
        categoryField.setText("");
        priceField.setText("");
        stockField.setText("");

        table.clearSelection();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new ProductFrame());
    }
}
