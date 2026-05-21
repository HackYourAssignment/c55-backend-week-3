package com.pizzacompany;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<Pizza> pizzas = new ArrayList<>();

    public void addPizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    public double getTotalPrice() {
        double totalOrderPrice = 0.0;
        for (Pizza pizza : pizzas) {
            totalOrderPrice += pizza.getTotalPrice();
        }
        return totalOrderPrice;
    }

    public void printReceipt() {
        System.out.println("=== Receipt ===");

        for (Pizza pizza : pizzas) {
            System.out.println(pizza);
        }

        System.out.println("---------------");
        System.out.println("Total: €" + String.format("%.2f", getTotalPrice()));
    }
}