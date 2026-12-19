package other.dto.ordersummary;

import java.util.List;

/** Domain entity: references its customer only by id. */
public record Order(long id, long customerId, List<OrderLine> lines, String status) {
}
