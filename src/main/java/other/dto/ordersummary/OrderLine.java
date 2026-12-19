package other.dto.ordersummary;

/** Domain entity: one product line inside an order. */
public record OrderLine(String product, int quantity, double unitPrice) {

    double subtotal() {
        return quantity * unitPrice;
    }
}
