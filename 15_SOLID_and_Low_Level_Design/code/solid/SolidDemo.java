import java.util.*;

/** One small before/after example per SOLID principle. */
public class SolidDemo {

    // ---------- S: Single Responsibility ----------
    // BEFORE: one class that computes a total, formats a receipt AND saves it (three reasons to change).
    // AFTER: three classes, each with one reason to change.
    record Item(String name, int price) { }
    static class PriceCalculator { int total(List<Item> items) { return items.stream().mapToInt(Item::price).sum(); } }
    static class ReceiptFormatter { String format(List<Item> items, int total) { return items.size() + " items, total " + total; } }
    interface ReceiptStore { void save(String text); }
    static class ConsoleStore implements ReceiptStore { public void save(String text) { System.out.println("saved: " + text); } }

    // ---------- O: Open/Closed ----------
    // BEFORE: if (type.equals("student")) ... else if (type.equals("senior")) ... edited for every new discount.
    // AFTER: new discounts are new classes; the checkout code never changes.
    interface Discount { int apply(int price); }
    static class NoDiscount implements Discount { public int apply(int p) { return p; } }
    static class PercentDiscount implements Discount {
        private final int percent;
        PercentDiscount(int percent) { this.percent = percent; }
        public int apply(int p) { return p - p * percent / 100; }
    }
    static int checkout(int price, Discount d) { return d.apply(price); }

    // ---------- L: Liskov Substitution ----------
    // A Square that "is-a" Rectangle breaks code written against Rectangle.
    static class Rectangle {
        protected int w, h;
        void setWidth(int w) { this.w = w; }
        void setHeight(int h) { this.h = h; }
        int area() { return w * h; }
    }
    static class BadSquare extends Rectangle {
        @Override void setWidth(int w) { this.w = w; this.h = w; }
        @Override void setHeight(int h) { this.w = h; this.h = h; }
    }
    static int stretch(Rectangle r) { r.setWidth(5); r.setHeight(4); return r.area(); }   // a Rectangle client expects 20
    // FIX: do not inherit; share an abstraction that promises only what both can keep.
    interface Shape { int area(); }
    record Rect(int w, int h) implements Shape { public int area() { return w * h; } }
    record Sq(int side) implements Shape { public int area() { return side * side; } }

    // ---------- I: Interface Segregation ----------
    // BEFORE: interface Worker { void work(); void eat(); }  -> a Robot must implement eat().
    // AFTER: small role interfaces.
    interface Workable { void work(); }
    interface Eatable { void eat(); }
    static class Human implements Workable, Eatable { public void work() { System.out.println("human works"); } public void eat() { System.out.println("human eats"); } }
    static class Robot implements Workable { public void work() { System.out.println("robot works"); } }

    // ---------- D: Dependency Inversion ----------
    // BEFORE: class Notifier { private EmailSender s = new EmailSender(); }  (hard-wired, untestable)
    // AFTER: depend on an abstraction and receive it (constructor injection).
    interface MessageSender { void send(String to, String msg); }
    static class EmailSender implements MessageSender { public void send(String to, String msg) { System.out.println("email to " + to + ": " + msg); } }
    static class FakeSender implements MessageSender {
        final List<String> sent = new ArrayList<>();
        public void send(String to, String msg) { sent.add(to + ":" + msg); }
    }
    static class Notifier {
        private final MessageSender sender;
        Notifier(MessageSender sender) { this.sender = sender; }
        void welcome(String user) { sender.send(user, "welcome"); }
    }

    public static void main(String[] args) {
        List<Item> items = List.of(new Item("pen", 10), new Item("book", 90));
        int total = new PriceCalculator().total(items);
        new ConsoleStore().save(new ReceiptFormatter().format(items, total));

        System.out.println(checkout(200, new NoDiscount()) + " " + checkout(200, new PercentDiscount(10)) + " " + checkout(200, new PercentDiscount(20)));

        System.out.println(stretch(new Rectangle()) + " vs " + stretch(new BadSquare()));   // 20 vs 16
        List<Shape> shapes = List.of(new Rect(5, 4), new Sq(4));
        shapes.forEach(s -> System.out.print(s.area() + " ")); System.out.println();

        new Human().eat(); new Robot().work();

        new Notifier(new EmailSender()).welcome("ann");
        FakeSender fake = new FakeSender(); new Notifier(fake).welcome("bob");
        System.out.println(fake.sent);
    }
}
