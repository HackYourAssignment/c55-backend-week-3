package com.pizzacompany;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Order myOrder = new Order();

        Pizza pizza1 = new Pizza(Size.MEDIUM, List.of(Topping.CHEESE, Topping.MUSHROOMS));
        myOrder.addPizza(pizza1);


        Pizza pizza2 = new Pizza(Size.LARGE, List.of(Topping.PEPPERONI, Topping.OLIVES, Topping.CHEESE));
        myOrder.addPizza(pizza2);


        Pizza pizza3 = new Pizza(Size.SMALL, List.of(Topping.PINEAPPLE));
        myOrder.addPizza(pizza3);


        myOrder.printReceipt();
    }
}