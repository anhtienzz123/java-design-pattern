package other.privateclassdata.pizzaorder;

import java.util.List;

/**
 * Private class data: all of Pizza's attributes, set once in the constructor.
 * No setters, so nobody (not even Pizza itself) can change them later.
 */
public record PizzaData(String size, int slices, List<String> toppings) {

    public PizzaData {
        toppings = List.copyOf(toppings); // read-only copy: callers can't change it either
    }
}
