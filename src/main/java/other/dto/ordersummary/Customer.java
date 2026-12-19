package other.dto.ordersummary;

/** Domain entity on the server. Holds data the client must never see (passwordHash). */
public record Customer(long id, String name, String email, String passwordHash) {
}
