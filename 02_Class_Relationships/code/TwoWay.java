/** Two-way association and the this reference: a Shop creates a Groomer and hands itself over. */
class Shop {
    private final Groomer groomer;
    private int customers = 3;
    Shop() { groomer = new Groomer(this); }          // composition one way ...
    int getCustomers() { return customers; }
    void setCustomers(int c) { customers = c; }
    Groomer getGroomer() { return groomer; }
}

class Groomer {
    private final Shop shop;                         // ... and an association back
    Groomer(Shop shop) { this.shop = shop; }
    void announce() {
        System.out.println("customers waiting: " + shop.getCustomers());
        shop.setCustomers(0);
    }
}

public class TwoWay {
    public static void main(String[] args) {
        Shop s = new Shop();
        s.getGroomer().announce();
        System.out.println("now: " + s.getCustomers());
    }
}
