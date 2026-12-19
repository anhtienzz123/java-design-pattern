package other.dto.ordersummary;

import java.util.List;

/** Assembler: copies data from several entities into one DTO. */
public class OrderAssembler {

    public OrderSummaryDto toDto(Order order, Customer customer) {
        List<String> items = order.lines().stream()
                .map(line -> line.quantity() + " x " + line.product())
                .toList();
        double total = order.lines().stream().mapToDouble(OrderLine::subtotal).sum();

        return new OrderSummaryDto(order.id(), customer.name(), items, total, order.status());
    }
}
