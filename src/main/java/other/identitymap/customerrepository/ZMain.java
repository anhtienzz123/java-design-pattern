package other.identitymap.customerrepository;

/**
 * Identity Map Pattern demo.
 *
 * Without the map, loading the same row twice gives two different objects
 * that can drift apart. With the map, each row is loaded once and every
 * caller shares the same object.
 */
public class ZMain {

    public static void main(String[] args) {
        CustomerDatabase database = new CustomerDatabase();

        System.out.println("--- Without Identity Map ---");
        Customer a1 = database.load(1);
        Customer a2 = database.load(1);
        a1.setName("Alice Smith");
        System.out.println("  same object? " + (a1 == a2));
        System.out.println("  a1 = " + a1.getName() + ", a2 = " + a2.getName() + "  <- out of sync!");

        System.out.println("\n--- With Identity Map ---");
        CustomerRepository repository = new CustomerRepository(database);
        Customer c1 = repository.findById(1);
        Customer c2 = repository.findById(1);
        c1.setName("Alice Smith");
        System.out.println("  same object? " + (c1 == c2));
        System.out.println("  c1 = " + c1.getName() + ", c2 = " + c2.getName());

        System.out.println("\n--- A different id is a different entry ---");
        Customer bob = repository.findById(2);
        System.out.println("  loaded " + bob.getName());
    }
}
