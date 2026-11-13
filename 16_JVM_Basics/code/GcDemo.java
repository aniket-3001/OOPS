import java.lang.ref.WeakReference;

public class GcDemo {
    public static void main(String[] args) throws Exception {
        Object strong = new Object();
        WeakReference<Object> weak = new WeakReference<>(new Object());       // only weakly reachable
        WeakReference<Object> weakOfStrong = new WeakReference<>(strong);      // also strongly reachable via 'strong'
        System.gc();                                                           // a hint; HotSpot normally honours it
        Thread.sleep(100);
        System.out.println("weakly reachable object collected: " + (weak.get() == null));
        System.out.println("strongly reachable object kept:    " + (weakOfStrong.get() != null));
        Runtime rt = Runtime.getRuntime();
        System.out.println("max heap > 0: " + (rt.maxMemory() > 0) + ", processors > 0: " + (rt.availableProcessors() > 0));
        System.out.println(strong != null);                                    // keep 'strong' alive until here
    }
}
