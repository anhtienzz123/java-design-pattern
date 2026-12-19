package other.privateclassdata.pizzaorder;

import java.util.ArrayList;
import java.util.List;

/**
 * Main class: keeps its attributes in one private, read-only PizzaData object.
 * Its methods can only read the data; a "change" means building a new Pizza.
 */
public class Pizza {

    private final PizzaData data;

    public Pizza(String size, int slices, List<String> toppings) {
        this.data = new PizzaData(size, slices, toppings);
    }

    public double price() {
        double base = switch (data.size()) {
            case "S" -> 6.0;
            case "M" -> 8.0;
            default -> 10.0;
        };
        return base + data.toppings().size() * 1.5;
    }

    public void eatSlice() {
        // data.slices--;        // does not compile: slices cannot be changed
        System.out.println("  Eating 1 of " + data.slices() + " slices of " + data.toppings());
    }

    public Pizza withTopping(String topping) {
        List<String> toppings = new ArrayList<>(data.toppings());
        toppings.add(topping);
        return new Pizza(data.size(), data.slices(), toppings);
    }

    @Override
    public String toString() {
        return "Pizza " + data.size() + " " + data.toppings() + " $" + price();
    }
}
