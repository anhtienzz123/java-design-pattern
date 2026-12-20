package other.identitymap.customerrepository;

import java.util.Map;

/** Fake database: every load is an "expensive" query that builds a NEW object. */
public class CustomerDatabase {

    private final Map<Integer, String> rows = Map.of(
            1, "Alice",
            2, "Bob");

    public Customer load(int id) {
        System.out.println("  [db] SELECT * FROM customer WHERE id = " + id);
        return new Customer(id, rows.get(id));
    }
}
