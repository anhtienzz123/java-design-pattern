package other.dto.ordersummary;

import java.util.List;
import java.util.Map;

/**
 * Remote service (imagine it behind HTTP/RPC).
 * One coarse-grained call returns everything the client needs as a DTO.
 */
public class OrderService {

    private final Map<Long, Customer> customers = Map.of(
            7L, new Customer(7, "Alice", "alice@mail.com", "$2a$10$Xyz...hash"));

    private final Map<Long, Order> orders = Map.of(
            1001L, new Order(1001, 7, List.of(
                    new OrderLine("Keyboard", 1, 49.90),
                    new OrderLine("USB Cable", 2, 5.00)), "SHIPPED"));

    private final OrderAssembler assembler = new OrderAssembler();

    public OrderSummaryDto getOrderSummary(long orderId) {
        System.out.println("[server] remote call: getOrderSummary(" + orderId + ")");
        Order order = orders.get(orderId);
        Customer customer = customers.get(order.customerId());
        return assembler.toDto(order, customer);
    }
}
