package com.food.ui;

import com.food.database.DBManager;
import com.food.models.Cart;
import com.food.models.FoodItem;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MenuScreen extends JFrame {

    private Cart cart;
    private JPanel cartPanel;
    private JLabel totalLabel;
    private Map<Integer, Integer> quantities = new HashMap<>();

    public MenuScreen() {
        cart = new Cart();

        setTitle("Food Delivery - Menu");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color bg = new Color(245, 245, 245);
        getContentPane().setBackground(bg);
        setLayout(new GridLayout(1, 2, 10, 10));

        // LEFT SIDE — MENU
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(bg);
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

        JScrollPane menuScroll = new JScrollPane(menuPanel);
        menuScroll.setBorder(BorderFactory.createEmptyBorder());
        add(menuScroll);

        JLabel menuTitle = new JLabel("Menu");
        menuTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        menuTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuPanel.add(menuTitle);
        menuPanel.add(Box.createVerticalStrut(10));

        loadMenuItems(menuPanel);

        // RIGHT SIDE — CART
        cartPanel = new JPanel();
        cartPanel.setBackground(bg);
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));

        JScrollPane cartScroll = new JScrollPane(cartPanel);
        cartScroll.setBorder(BorderFactory.createEmptyBorder());
        add(cartScroll);

        updateCartUI();
    }

    private void loadMenuItems(JPanel menuPanel) {
        List<FoodItem> items = DBManager.getAllFoodItems();

        for (FoodItem item : items) {
            JPanel row = new JPanel(new BorderLayout());
            row.setPreferredSize(new Dimension(350, 60));
            row.setMaximumSize(new Dimension(350, 60));
            row.setBackground(Color.WHITE);
            row.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210)));

            JLabel name = new JLabel(item.getName() + "  ₹" + item.getPrice());
            name.setFont(new Font("SansSerif", Font.PLAIN, 16));
            name.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            buttonPanel.setBackground(Color.WHITE);

            JButton addBtn = new JButton("+");
            JButton removeBtn = new JButton("-");

            addBtn.addActionListener(e -> {
                cart.addItem(item);
                quantities.put(item.getId(),
                        quantities.getOrDefault(item.getId(), 0) + 1);
                updateCartUI();
            });

            removeBtn.addActionListener(e -> {
                if (quantities.containsKey(item.getId()) &&
                        quantities.get(item.getId()) > 0) {

                    quantities.put(item.getId(),
                            quantities.get(item.getId()) - 1);

                    cart.getItems().remove(item);

                    if (quantities.get(item.getId()) == 0) {
                        quantities.remove(item.getId());
                    }
                    updateCartUI();
                }
            });

            buttonPanel.add(addBtn);
            buttonPanel.add(removeBtn);

            row.add(name, BorderLayout.WEST);
            row.add(buttonPanel, BorderLayout.EAST);

            menuPanel.add(row);
            menuPanel.add(Box.createVerticalStrut(10));
        }
    }

    private void updateCartUI() {
        cartPanel.removeAll();

        JLabel cartTitle = new JLabel("Your Cart");
        cartTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        cartTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        cartPanel.add(cartTitle);

        cartPanel.add(Box.createVerticalStrut(10));

        for (Map.Entry<Integer, Integer> e : quantities.entrySet()) {
            int id = e.getKey();
            int qty = e.getValue();

            FoodItem f = cart.getItems().stream()
                    .filter(x -> x.getId() == id)
                    .findFirst()
                    .orElse(null);

            if (f != null) {
                JLabel lbl = new JLabel(f.getName() + "  x" + qty);
                lbl.setFont(new Font("SansSerif", Font.PLAIN, 16));
                lbl.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                cartPanel.add(lbl);
            }
        }

        totalLabel = new JLabel("Total: ₹" + cart.getTotal());
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        cartPanel.add(Box.createVerticalStrut(10));
        cartPanel.add(totalLabel);

        JButton placeOrderBtn = new JButton("Place Order");
        placeOrderBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        placeOrderBtn.addActionListener(e -> {
            CartScreen cs = new CartScreen(cart, this);
            cs.setVisible(true);
        });

        cartPanel.add(Box.createVerticalStrut(10));
        cartPanel.add(placeOrderBtn);

        cartPanel.revalidate();
        cartPanel.repaint();
    }

    public void clearCartAfterOrder() {
        cart.clear();
        quantities.clear();
        updateCartUI();
    }
}
