import java.util.*;

class Box1<T> {                                 // Q1
    private T t;
    public void add(T t) { this.t = t; }
    public T getT() { return t; }
}

class Box2<T, S> {                              // Q2
    private T t; private S s;
    public void add(T t, S s) { this.t = t; this.s = s; }
    public T getFirst() { return t; }
    public S getSecond() { return s; }
}

public class Tutorial7 {
    static double sum(List<? extends Number> numberlist) {          // Q3
        double sum = 0.0;
        for (Number n : numberlist) sum += n.doubleValue();
        return sum;
    }
    static <T extends Number> double sumWithT(List<T> numberlist) { // the same with a named type parameter
        double sum = 0.0;
        for (T n : numberlist) sum += n.doubleValue();
        return sum;
    }

    public static void main(String[] args) {
        Box1<Integer> integerBox = new Box1<Integer>();
        Box1<String> stringBox = new Box1<String>();
        integerBox.add(10);                         // autoboxing; "new Integer(10)" is deprecated
        stringBox.add("Hello World");
        System.out.printf("Integer Value :%d\n", integerBox.getT());
        System.out.printf("String Value :%s\n", stringBox.getT());

        Random rand = new Random();
        Box2<Integer, List<Integer>> box = new Box2<>();
        List<Integer> messages = new ArrayList<>();
        for (int i = 1; i <= 10; i++) messages.add(1 + rand.nextInt(8));
        int prod = 1;
        for (int i = 0; i < 10; i++) prod *= messages.get(i);
        box.add(prod, messages);
        System.out.println("Integer Value :" + box.getFirst() + "   product check: " + (prod == messages.stream().reduce(1, (a, b) -> a * b)));
        System.out.println("largest possible product 8^10 = " + (long) Math.pow(8, 10) + " fits in int (max " + Integer.MAX_VALUE + ")");

        List<Integer> integerList = Arrays.asList(1, 2, 3);
        List<Double> doubleList = Arrays.asList(1.2, 2.3, 3.5);
        System.out.println("sum = " + sum(integerList));
        System.out.println("sum = " + sum(doubleList) + " ; with <T extends Number>: " + sumWithT(doubleList));
    }
}
