package other.dto.ordersummary;

/**
 * Data Transfer Object Pattern demo.
 *
 * The client screen needs data from Order, OrderLine and Customer.
 * Instead of one remote call per entity, the server assembles a single
 * OrderSummaryDto and returns it in one call - without internal fields
 * like the customer's password hash.
 */
public class ZMain {

    public static void main(String[] args) {
        OrderService service = new OrderService();

        System.out.println("--- Client asks for order 1001 ---");
        OrderSummaryDto dto = service.getOrderSummary(1001);

        System.out.println("\n--- Client renders the DTO ---");
        System.out.println("Order    : #" + dto.orderId());
        System.out.println("Customer : " + dto.customerName());
        System.out.println("Items    : " + dto.items());
        System.out.printf("Total    : $%.2f%n", dto.total());
        System.out.println("Status   : " + dto.status());

        System.out.println("\nWhole DTO sent over the wire:\n" + dto);
    }
}
