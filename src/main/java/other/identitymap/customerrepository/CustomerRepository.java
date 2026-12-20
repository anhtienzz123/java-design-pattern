package other.identitymap.customerrepository;

import lombok.RequiredArgsConstructor;

/** Checks the Identity Map first; only goes to the database on a miss. */
@RequiredArgsConstructor
public class CustomerRepository {

    private final CustomerDatabase database;
    private final IdentityMap identityMap = new IdentityMap();

    public Customer findById(int id) {
        Customer customer = identityMap.get(id);
        if (customer != null) {
            System.out.println("  [map] customer " + id + " already loaded");
            return customer;
        }
        customer = database.load(id);
        identityMap.add(customer);
        return customer;
    }
}
