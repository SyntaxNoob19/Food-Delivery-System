package com.food;

import com.food.ui.MenuScreen;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MenuScreen ms = new MenuScreen();
            ms.setVisible(true);
        });
    }
}
