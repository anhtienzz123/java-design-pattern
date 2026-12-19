package other.privateclassdata.pizzaorder;

import java.util.ArrayList;
import java.util.List;

/**
 * Private Class Data demo.
 *
 * Pizza stores its attributes in a private, read-only PizzaData object.
 * After construction nothing can change them: not the caller, not Pizza's own methods.
 */
public class ZMain {

    public static void main(String[] args) {
        List<String> toppings = new ArrayList<>(List.of("cheese", "tomato"));
        Pizza margherita = new Pizza("M", 8, toppings);
        System.out.println("Ordered:  " + margherita);

        System.out.println("\n--- Caller changes its own list after ordering ---");
        toppings.add("pineapple");
        System.out.println("Caller's list: " + toppings);
        System.out.println("Pizza:         " + margherita + "  (unchanged)");

        System.out.println("\n--- Pizza's own method can only read the data ---");
        margherita.eatSlice();
        margherita.eatSlice();

        System.out.println("\n--- \"Changing\" a pizza creates a new one ---");
        Pizza withMushroom = margherita.withTopping("mushroom");
        System.out.println("Original: " + margherita);
        System.out.println("New:      " + withMushroom);
    }
}
