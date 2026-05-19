package pizzacompany.model;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<Pizza> pizzas = new ArrayList<>();

    public void addPizza(Pizza pizza) {
        pizzas.add(pizza);
    }

    public double getTotalPrice() {
        return pizzas.stream().mapToDouble(Pizza::getTotalPrice).sum();

    }

    public void printReceipt() {

        for (Pizza pizza : pizzas) {
            System.out.println(pizza);
        }

        System.out.printf("Total: €%.2f%n", getTotalPrice());
    }
}
