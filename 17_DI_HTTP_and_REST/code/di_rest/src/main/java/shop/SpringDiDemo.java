package shop;

import org.springframework.context.annotation.*;
import org.springframework.stereotype.Component;

/** Spring creates the objects and injects them: you only declare the dependencies. */
public class SpringDiDemo {
    @Component static class StaticInventory implements InventoryRepository {
        public int stockOf(String sku) { return 10; }
        public void reduce(String sku, int quantity) { System.out.println("  inventory: reduced " + sku + " by " + quantity); }
    }
    @Component static class LoggingGateway implements PaymentGateway {
        public String charge(String customerId, long cents) { System.out.println("  payment: charged " + customerId + " " + cents); return "ref-42"; }
    }
    @Component static class Checkout {
        private final OrderService orders;
        Checkout(InventoryRepository inventory, PaymentGateway payments) { this.orders = new OrderService(inventory, payments); }   // constructor injection
        String run() { return orders.placeOrder("ann", "book", 2, 500); }
    }

    @Configuration @ComponentScan(basePackageClasses = SpringDiDemo.class, useDefaultFilters = true)
    static class Config { }

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(Config.class)) {
            Checkout checkout = ctx.getBean(Checkout.class);
            System.out.println("result: " + checkout.run());
            System.out.println("singleton scope: " + (ctx.getBean(StaticInventory.class) == ctx.getBean(InventoryRepository.class)));
        }
    }
}
