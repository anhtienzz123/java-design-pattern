package other.identitymap.customerrepository;

import java.util.HashMap;
import java.util.Map;

/** The Identity Map: remembers every object already loaded, keyed by its id. */
public class IdentityMap {

    private final Map<Integer, Customer> customers = new HashMap<>();

    public Customer get(int id) {
        return customers.get(id);
    }

    public void add(Customer customer) {
        customers.put(customer.getId(), customer);
    }
}
