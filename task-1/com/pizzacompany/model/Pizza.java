package pizzacompany.model;
import pizzacompany.enums.Size;
import pizzacompany.enums.Topping;
import java.util.List;

public class Pizza {
    private final Size size;
    private final List<Topping> toppings;

    public Pizza(Size size, List<Topping> toppings) {
        this.size = size;
        this.toppings = toppings;
    }


    public double getTotalPrice() {
        double total = size.getBasePrice();

        for(Topping topping : toppings) {
            total += topping.getPrice();
        }
        return total;
    }
    @Override
    public String toString() {
        return String.format(
                "%s pizza with %s - €%.2f",
                size,
                toppings,
                getTotalPrice()
        );
    }
}
