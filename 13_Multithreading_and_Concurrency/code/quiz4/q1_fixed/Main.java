import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        try {
            int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            Odd oddThread = new Odd(array);
            Even evenRunnable = new Even(array);
            Thread evenThread = new Thread(evenRunnable);
            oddThread.start();
            evenThread.start();
            oddThread.join();
            evenThread.join();
            long oddSum = oddThread.getOddSum();
            long evenSum = evenRunnable.getEvenSum();
            System.out.println("Array: " + Arrays.toString(array));
            System.out.println("Sum of odd-indexed elements: " + oddSum);
            System.out.println("Sum of even-indexed elements: " + evenSum);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
class Odd extends Thread {
    private int[] array; private long oddSum;
    public Odd(int[] array) { this.array = array; this.oddSum = 0; }
    public long getOddSum() { return oddSum; }
    @Override public void run() { for (int i = 1; i < array.length; i += 2) { oddSum += array[i]; } }
}
class Even implements Runnable {
    private int[] array; private long evenSum;
    public Even(int[] array) { this.array = array; this.evenSum = 0; }
    public long getEvenSum() { return evenSum; }
    @Override public void run() { for (int i = 0; i < array.length; i += 2) { evenSum += array[i]; } }
}
