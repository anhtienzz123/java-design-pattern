package other.dto.ordersummary;

import java.io.Serializable;
import java.util.List;

/**
 * The Data Transfer Object.
 *
 * A flat, serializable bag of data shaped for the client screen.
 * No behavior, no references to entities, no sensitive fields.
 */
public record OrderSummaryDto(
        long orderId,
        String customerName,
        List<String> items,
        double total,
        String status) implements Serializable {
}
