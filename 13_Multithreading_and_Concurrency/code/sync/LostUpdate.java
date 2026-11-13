/** A data race: two threads increment a shared counter. synchronized (or an atomic) makes it correct. */
public class LostUpdate {
    static int unsafe = 0, safe = 0;
    static final Object lock = new Object();
    static synchronized void incSafeMethod() { }

    public static void main(String[] args) throws InterruptedException {
        Runnable r = () -> { for (int i = 0; i < 200_000; i++) { unsafe++; synchronized (lock) { safe++; } } };
        Thread a = new Thread(r), b = new Thread(r);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("expected 400000; unsafe = " + unsafe + (unsafe == 400000 ? " (lucky run)" : " (updates were lost)") + "; synchronized = " + safe);
    }
}
