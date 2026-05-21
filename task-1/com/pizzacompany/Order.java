package com.pizzacompany;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Order {
    private final List<Pizza> pizzas = new ArrayList<Pizza>();

    public void addPizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (Pizza pizza : pizzas) {
            total += pizza.getTotalPrice();
        }
        return total;
    }

    public void printReceipt() {
        System.out.println("=== Receipt ===");
        for (Pizza pizza : pizzas) {
            System.out.println(pizza);
        }
        System.out.println("---------------");
        System.out.println("Total: €" + String.format(Locale.US, "%.2f", getTotalPrice()));
    }
}