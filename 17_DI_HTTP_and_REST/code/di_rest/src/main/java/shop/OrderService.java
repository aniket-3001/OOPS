package shop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Business logic with its collaborators injected through the constructor (Dependency Inversion). */
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final InventoryRepository inventory;
    private final PaymentGateway payments;

    public OrderService(InventoryRepository inventory, PaymentGateway payments) {
        this.inventory = inventory;
        this.payments = payments;
    }

    /** @return the payment reference */
    public String placeOrder(String customerId, String sku, int quantity, long unitPriceCents) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive: " + quantity);
        int stock = inventory.stockOf(sku);
        if (stock < quantity) {
            log.warn("rejecting order: sku={} requested={} available={}", sku, quantity, stock);
            throw new IllegalStateException("insufficient stock for " + sku);
        }
        String ref = payments.charge(customerId, unitPriceCents * quantity);     // may throw PaymentException: nothing reserved yet
        inventory.reduce(sku, quantity);
        log.info("order placed: customer={} sku={} quantity={} ref={}", customerId, sku, quantity, ref);
        return ref;
    }
}
