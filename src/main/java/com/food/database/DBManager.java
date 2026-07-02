package com.food.database;

import com.food.models.FoodItem;

import java.sql.*;
import java.util.ArrayList;

public class DBManager {
    private static final String URL ="jdbc:mysql://localhost:3306/food_delivery";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    static {
        try {
            //ensure driver loaded
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ignored) {}
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static ArrayList<FoodItem> getAllFoodItems() {
        ArrayList<FoodItem> list = new ArrayList<>();
        String q = "SELECT id, name, price FROM food_items";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(q);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new FoodItem(rs.getInt("id"), rs.getString("name"), rs.getDouble("price")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static boolean insertOrder(String customerName, String orderDetails, double totalAmount) {
        String q = "INSERT INTO orders(customer_name, order_details, total_amount) VALUES (?, ?, ?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(q)) {
            ps.setString(1, customerName);
            ps.setString(2, orderDetails);
            ps.setDouble(3, totalAmount);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
