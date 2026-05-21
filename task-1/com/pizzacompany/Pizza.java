package com.pizzacompany;

import java.util.ArrayList;
import java.util.List;

// Pizza order item with a specific size and a list of toppings.
public class Pizza {
    // Sizes of pizza, each have a base price.
    public enum Size {
        SMALL(6.0),
        MEDIUM(9.0),
        LARGE(12.0);
        private final double price;

        Size(double basePrice) {
            this.price = basePrice;
        }

        // Getter
        public double getBasePrice() {
            return price;
        }
    }

    // Available pizza toppings, each have an extra cost.
    public enum Topping {
        CHEESE(1.0),
        MUSHROOMS(1.5),
        PEPPERONI(2.0),
        OLIVES(1.0),
        PINEAPPLE(1.5);
        private final double price;
        Topping(double toppingPrice) {
            this.price = toppingPrice;
        }

        // Getter
        public double getPrice() {
            return price;
        }
    }

    private final Size size;
    private final List<Topping> toppings;

    public Pizza(Size size, List<Topping> toppings) {
        this.size = size;
        this.toppings = new ArrayList<>(toppings);
    }

    // Calculate the complete price of this single pizza.
    public double getTotalPrice() {
        double basePrice = size.getBasePrice();
        double toppingsTotal = toppings.stream()
                .mapToDouble(topping -> topping.getPrice())
                .sum();
        return basePrice + toppingsTotal;
    }

    @Override
    // Converting pizza details into a readable string.
    public String toString() {
        return size + " pizza with " + toppings + " - €" + String.format("%.2f", getTotalPrice());
    }
}

// Manages a collection of pizzas and calculates the final receipt totals.
class Order {
    private final List<Pizza> pizzas = new ArrayList<>();

    //Adds a completed pizza object into the current order list.
    public void addPizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    // Getter
    // Calculates the entire cost of the current order.
    public double getTotalPrice() {
        double orderTotal = pizzas.stream()
                .mapToDouble(pizza -> pizza.getTotalPrice())
                .sum();
        return orderTotal;
    }

    public void printReceipt() {
        System.out.println("=== Receipt ===");
        for (Pizza pizza : pizzas) {
            System.out.println(pizza);
        }
        System.out.printf("---------------\nTotal: €%.2f\n", getTotalPrice());
    }
}