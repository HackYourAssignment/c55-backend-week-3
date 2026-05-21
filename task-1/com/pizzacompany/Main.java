package com.pizzacompany;
import com.pizzacompany.Pizza.*;
import java.util.List;

// Main entry point to pizza orders and printing a receipt.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Pizza!");
        Order order = new Order();

        // Creating an order with 4 pizzas and outputs the final bill.
        order.addPizza(new Pizza(Pizza.Size.MEDIUM, List.of(Topping.CHEESE, Pizza.Topping.MUSHROOMS)));
        order.addPizza(new Pizza(Pizza.Size.LARGE, List.of(Topping.PEPPERONI, Topping.OLIVES, Topping.CHEESE)));
        order.addPizza(new Pizza(Pizza.Size.SMALL, List.of(Topping.PINEAPPLE)));
        order.addPizza(new Pizza(Pizza.Size.LARGE, List.of(Topping.PINEAPPLE)));

        order.printReceipt();

    }
}