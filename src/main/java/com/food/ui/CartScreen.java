package com.food.ui;

import com.food.database.DBManager;
import com.food.models.Cart;

import javax.swing.*;
import java.awt.*;

public class CartScreen extends JFrame {

    private Cart cart;
    private MenuScreen menuScreen;
    private JTextArea orderArea;
    private JTextField nameField;

    public CartScreen(Cart cart, MenuScreen menuScreen) {
        this.cart = cart;
        this.menuScreen = menuScreen;

        setTitle("Place Order");
        setSize(400, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel("Order Summary", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(header, BorderLayout.NORTH);

        orderArea = new JTextArea();
        orderArea.setEditable(false);
        orderArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
        orderArea.setText(cart.getOrderDetails().replace(",", "\n"));

        JScrollPane scroll = new JScrollPane(orderArea);
        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));

        JPanel namePanel = new JPanel(new FlowLayout());
        namePanel.add(new JLabel("Customer Name:"));
        nameField = new JTextField(15);
        namePanel.add(nameField);
        bottom.add(namePanel);

        JButton placeOrderBtn = new JButton("Confirm Order");
        placeOrderBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        placeOrderBtn.addActionListener(e -> placeOrder());

        bottom.add(placeOrderBtn);
        add(bottom, BorderLayout.SOUTH);
    }

    private void placeOrder() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name.");
            return;
        }

        boolean ok = DBManager.insertOrder(
                name,
                cart.getOrderDetails(),
                cart.getTotal()
        );

        if (ok) {
            JOptionPane.showMessageDialog(this, "Order placed successfully!");
            menuScreen.clearCartAfterOrder();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to save order.");
        }
    }
}
