package com.pizzacompany;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        order.addPizza(new Pizza(Size.MEDIUM, Arrays.asList(Topping.CHEESE, Topping.MUSHROOMS)));
        order.addPizza(new Pizza(Size.LARGE, Arrays.asList(Topping.PEPPERONI, Topping.OLIVES, Topping.CHEESE)));
        order.addPizza(new Pizza(Size.SMALL, Arrays.asList(Topping.PINEAPPLE)));

        order.printReceipt();

    }
}