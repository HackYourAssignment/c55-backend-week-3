package com.pizzacompany;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Pizza {
    private final Size size;
    private final List<Topping> toppings;

    public Pizza(Size size, List<Topping> toppings) {
        this.size = size;
        this.toppings = new ArrayList<>(toppings);
    }

    public double getTotalPrice() {
        double total = size.getBasePrice();
        for (Topping topping : toppings) {
            total += topping.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return size + " pizza with " + toppings + " - €" + formatPrice(getTotalPrice());
    }

    private static String formatPrice(double value) {
        return String.format(Locale.US, "%.2f", value);
    }
}