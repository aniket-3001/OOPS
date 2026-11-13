/** Tutorial: the movie-ticket race condition and its fix with synchronized. */
class Counter {
    private int availSeats = 3;
    private final boolean safe;
    Counter(boolean safe) { this.safe = safe; }

    public void bookTicket(String name, int seats) {
        if (safe) synchronizedBook(name, seats); else unsafeBook(name, seats);
    }
    private void unsafeBook(String name, int seats) {
        if (seats <= availSeats && seats > 0) {                     // check ...
            pause();                                                // (widens the window so the race is reproducible)
            System.out.println("Hello " + name + ": " + seats + " seats booked successfully.");
            availSeats -= seats;                                    // ... then act: another thread may have acted in between
        } else System.out.println("Sorry " + name + ": we do not have the requested number of seats any more.");
    }
    private synchronized void synchronizedBook(String name, int seats) { unsafeBook(name, seats); }   // one thread at a time
    private static void pause() { try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }
    int getAvailSeats() { return availSeats; }
}

class BookingThread extends Thread {
    private final Counter counter; private final String name; private final int seats;
    BookingThread(Counter c, String n, int s) { counter = c; name = n; seats = s; }
    @Override public void run() { counter.bookTicket(name, seats); }
}

public class TicketCounter {
    public static void main(String[] args) throws InterruptedException {
        for (boolean safe : new boolean[] {false, true}) {
            System.out.println(safe ? "== with synchronized ==" : "== without synchronization ==");
            Counter c = new Counter(safe);
            Thread t1 = new BookingThread(c, "Arya", 2), t2 = new BookingThread(c, "Mayank", 2);
            t1.start(); t2.start(); t1.join(); t2.join();
            System.out.println("seats left: " + c.getAvailSeats());
        }
    }
}
