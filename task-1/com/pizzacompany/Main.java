package pizzacompany;
import pizzacompany.model.Pizza;
import pizzacompany.enums.Size;
import pizzacompany.enums.Topping;
import pizzacompany.model.Order;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Pizza pizza1 = new Pizza(
                Size.MEDIUM,
                List.of(Topping.CHEESE, Topping.MUSHROOMS)
        );

        Pizza pizza2 = new Pizza(
                Size.SMALL,
                List.of(Topping.PEPPERONI)
        );
        Pizza pizza3 = new Pizza(
                Size.LARGE,
                List.of(Topping.OLIVES, Topping.PINEAPPLE, Topping.MUSHROOMS));
        Order order = new Order();

        order.addPizza(pizza1);
        order.addPizza(pizza2);
        order.addPizza(pizza3);

        order.printReceipt();
    }

}