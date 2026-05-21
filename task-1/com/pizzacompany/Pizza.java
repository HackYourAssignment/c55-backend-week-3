package com.pizzacompany;

import java.util.List;

public class Pizza {
    private Size size;
    private List<Topping> toppings;

    public Pizza (Size size, List<Topping> toppings) {
        this.size = size;
        this.toppings = toppings;
    }

    public double getTotalPrice(){
        double total = size.getBasePrice();
        for (Topping topping : toppings){
            total += topping.getPrice();
        }
        return total;
    }
    @Override
    public String toString(){
        return size + " pizza with " + toppings + " -$" + String.format("%.2f", getTotalPrice());
    }
}