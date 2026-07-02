package com.food.models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private ArrayList<FoodItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public void addItem(FoodItem item) {

        items.add(item);
    }

    public ArrayList<FoodItem> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;
        for (FoodItem item : items) total += item.getPrice();
        return total;
    }

    public String getOrderDetails() {
        if (items.isEmpty()) return "";
        // return as "Burger x2, Pizza x1, ..."
        Map<String, Integer> counts = new HashMap<>();
        for (FoodItem f : items) counts.put(f.getName(), counts.getOrDefault(f.getName(), 0) + 1);

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            sb.append(e.getKey()).append(" x").append(e.getValue()).append(", ");
        }
        // trim trailing ", "
        if (sb.length() > 2) sb.setLength(sb.length() - 2);
        return sb.toString();
    }

    public void clear() {
        items.clear();
    }
}
