package com.shopping.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardFrame extends JFrame {

    Color sage = new Color(126, 145, 119);
    Color darkSage = new Color(76, 91, 70);
    Color cream = new Color(249, 247, 241);
    Color champagne = new Color(237, 229, 215);
    Color gold = new Color(176, 148, 102);
    Color charcoal = new Color(67, 65, 58);

    public DashboardFrame() {

        setTitle("Shopping Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(cream);

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(sage);
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(35, 18, 25, 18));

        JLabel logo = new JLabel("  ✦  SHOPPING");
        logo.setFont(new Font("Serif", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("     MANAGEMENT SYSTEM");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 10));
        subtitle.setForeground(new Color(235, 235, 220));

        sidebar.add(logo);
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(55));

        JLabel menuLabel = new JLabel("  MENU");
        menuLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        menuLabel.setForeground(new Color(230, 235, 220));

        sidebar.add(menuLabel);
        sidebar.add(Box.createVerticalStrut(20));

        String[] names = {
            "Dashboard",
            "Manage Products",
            "Manage Customers",
            "Shopping Cart",
            "Billing",
            "Order History",
            "Logout"
        };

        String[] icons = {
            "⌂", "▤", "♙", "🛍", "₹", "◷", "↪"
        };

        for (int i = 0; i < names.length; i++) {

            String item = names[i];

            JButton button = new JButton(
                icons[i] + "     " + item
            );

            button.setFont(new Font("SansSerif", Font.PLAIN, 14));
            button.setForeground(Color.WHITE);
            button.setBackground(i == 0 ? darkSage : sage);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setPreferredSize(new Dimension(210, 48));
            button.setMaximumSize(new Dimension(210, 48));
            button.setBorder(new EmptyBorder(10, 15, 10, 5));
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            button.setAlignmentX(Component.LEFT_ALIGNMENT);

            button.addMouseListener(
                new java.awt.event.MouseAdapter() {
                    public void mouseEntered(
                        java.awt.event.MouseEvent e) {
                        button.setBackground(darkSage);
                    }

                    public void mouseExited(
                        java.awt.event.MouseEvent e) {
                        button.setBackground(
                            item.equals("Dashboard") ?
                            darkSage : sage
                        );
                    }
                }
            );

            button.addActionListener(e -> openPage(item));

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(9));
        }

        // RIGHT SIDE
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(cream);

        // TOP HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(cream);
        header.setBorder(new EmptyBorder(25, 35, 20, 35));

        JLabel welcome = new JLabel("Welcome Back ✨");
        welcome.setFont(new Font("Serif", Font.BOLD, 29));
        welcome.setForeground(charcoal);

        JLabel admin = new JLabel("ADMIN  |  MANAGER");
        admin.setFont(new Font("SansSerif", Font.BOLD, 12));
        admin.setForeground(sage);

        header.add(welcome, BorderLayout.WEST);
        header.add(admin, BorderLayout.EAST);

        // DASHBOARD CONTENT
        JPanel content = new JPanel();
        content.setBackground(cream);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(15, 35, 30, 35));

        // WELCOME BANNER
        RoundedPanel banner = new RoundedPanel(
            new Color(224, 230, 214), 25
        );

        banner.setLayout(new BorderLayout());
        banner.setBorder(new EmptyBorder(25, 30, 25, 30));
        banner.setMaximumSize(new Dimension(2000, 135));

        JPanel bannerText = new JPanel();
        bannerText.setOpaque(false);
        bannerText.setLayout(new BoxLayout(
            bannerText, BoxLayout.Y_AXIS
        ));

        JLabel bannerTitle = new JLabel(
            "A Beautiful Way to Manage Your Store"
        );
        bannerTitle.setFont(new Font("Serif", Font.BOLD, 24));
        bannerTitle.setForeground(darkSage);

        JLabel bannerSub = new JLabel(
            "Organise products, customers and orders with ease."
        );
        bannerSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        bannerSub.setForeground(charcoal);

        bannerText.add(bannerTitle);
        bannerText.add(Box.createVerticalStrut(10));
        bannerText.add(bannerSub);

        JLabel decoration = new JLabel("✿");
        decoration.setFont(new Font("Serif", Font.PLAIN, 65));
        decoration.setForeground(gold);

        banner.add(bannerText, BorderLayout.WEST);
        banner.add(decoration, BorderLayout.EAST);

        content.add(banner);
        content.add(Box.createVerticalStrut(30));

        JLabel overview = new JLabel("Store Overview");
        overview.setFont(new Font("Serif", Font.BOLD, 25));
        overview.setForeground(charcoal);

        content.add(overview);
        content.add(Box.createVerticalStrut(18));

        // STATISTIC CARDS
        JPanel cards = new JPanel(new GridLayout(2, 2, 20, 20));
        cards.setOpaque(false);
        cards.setMaximumSize(new Dimension(2000, 290));

        addCard(cards, "▤", "TOTAL PRODUCTS",
            "0", new Color(239, 232, 216));

        addCard(cards, "♙", "TOTAL CUSTOMERS",
            "0", new Color(226, 234, 219));

        addCard(cards, "◷", "TOTAL ORDERS",
            "0", new Color(242, 231, 220));

        addCard(cards, "₹", "TOTAL SALES",
            "₹ 0.00", new Color(231, 230, 216));

        content.add(cards);
        content.add(Box.createVerticalStrut(30));

        JLabel quickTitle = new JLabel("Quick Actions");
        quickTitle.setFont(new Font("Serif", Font.BOLD, 24));
        quickTitle.setForeground(charcoal);

        content.add(quickTitle);
        content.add(Box.createVerticalStrut(15));

        JPanel actions = new JPanel(new GridLayout(1, 3, 15, 0));
        actions.setOpaque(false);
        actions.setMaximumSize(new Dimension(2000, 55));

        addAction(actions, "+  Add Product",
            () -> new ProductFrame());

        addAction(actions, "+  Add Customer",
            () -> new CustomerFrame());

        addAction(actions, "🛍  Open Cart",
            () -> new CartFrame());

        content.add(actions);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(cream);
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        right.add(header, BorderLayout.NORTH);
        right.add(scroll, BorderLayout.CENTER);

        main.add(sidebar, BorderLayout.WEST);
        main.add(right, BorderLayout.CENTER);

        add(main);
        setVisible(true);
    }

    // PAGE NAVIGATION
    private void openPage(String item) {

        if (item.equals("Logout")) {
            dispose();
            new LoginFrame();

        } else if (item.equals("Manage Products")) {
            new ProductFrame();

        } else if (item.equals("Manage Customers")) {
            new CustomerFrame();

        } else if (item.equals("Shopping Cart")) {
            new CartFrame();

        } else if (item.equals("Billing")) {
            new BillingFrame();

        } else if (item.equals("Order History")) {
            new OrderHistoryFrame();

        } else if (item.equals("Dashboard")) {
            JOptionPane.showMessageDialog(
                this, "Welcome to Dashboard!"
            );
        }
    }

    // STATISTIC CARD
    private void addCard(JPanel panel, String icon,
                         String title, String value,
                         Color color) {

        RoundedPanel card = new RoundedPanel(color, 22);
        card.setLayout(new BorderLayout(10, 15));
        card.setBorder(new EmptyBorder(20, 22, 20, 22));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Serif", Font.BOLD, 30));
        iconLabel.setForeground(sage);

        JLabel name = new JLabel(title);
        name.setFont(new Font("SansSerif", Font.BOLD, 12));
        name.setForeground(new Color(105, 100, 88));

        JLabel number = new JLabel(value);
        number.setFont(new Font("Serif", Font.BOLD, 30));
        number.setForeground(charcoal);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(name, BorderLayout.WEST);
        top.add(iconLabel, BorderLayout.EAST);

        card.add(top, BorderLayout.NORTH);
        card.add(number, BorderLayout.CENTER);

        panel.add(card);
    }

    // QUICK ACTION BUTTON
    private void addAction(JPanel panel, String text,
                           Runnable action) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(darkSage);
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(champagne),
            new EmptyBorder(12, 10, 12, 10)
        ));

        button.addActionListener(e -> action.run());

        panel.add(button);
    }

    // ROUNDED PANEL
    class RoundedPanel extends JPanel {

        Color color;
        int radius;

        RoundedPanel(Color color, int radius) {
            this.color = color;
            this.radius = radius;
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(color);
            g2.fillRoundRect(
                0, 0, getWidth(), getHeight(),
                radius, radius
            );

            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new DashboardFrame()
        );
    }
}
