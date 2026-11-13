import java.util.*;
import java.util.stream.*;

public class StreamsDemo {
    record Employee(String name, String dept, int salary) { }

    public static void main(String[] args) {
        List<Employee> emps = List.of(
            new Employee("Asha", "ENG", 120), new Employee("Ben", "ENG", 100),
            new Employee("Chen", "OPS", 90), new Employee("Dia", "OPS", 95), new Employee("Eli", "HR", 70));

        // filter -> map -> collect
        System.out.println(emps.stream().filter(e -> e.salary() >= 95).map(Employee::name).toList());

        // group by, count, average
        Map<String, Long> count = emps.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.counting()));
        System.out.println(count);
        Map<String, Double> avg = emps.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.averagingInt(Employee::salary)));
        System.out.println(avg);

        // max, sorted, joining
        System.out.println(emps.stream().max(Comparator.comparingInt(Employee::salary)).get().name());
        System.out.println(emps.stream().sorted(Comparator.comparingInt(Employee::salary).reversed()).map(Employee::name).collect(Collectors.joining(", ", "[", "]")));

        // partitioningBy, toMap
        System.out.println(emps.stream().collect(Collectors.partitioningBy(e -> e.salary() > 96, Collectors.mapping(Employee::name, Collectors.toList()))));
        System.out.println(new TreeMap<>(emps.stream().collect(Collectors.toMap(Employee::name, Employee::salary))));

        // reduce, primitive streams
        System.out.println(emps.stream().map(Employee::salary).reduce(0, Integer::sum));
        System.out.println(IntStream.rangeClosed(1, 5).map(x -> x * x).sum());
        System.out.println(emps.stream().mapToInt(Employee::salary).summaryStatistics());

        // flatMap
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3), List.of());
        System.out.println(nested.stream().flatMap(List::stream).map(x -> x * 10).toList());

        // streams are lazy: nothing runs until a terminal operation; short-circuiting
        Stream<Integer> s = Stream.of(1, 2, 3, 4, 5).peek(x -> System.out.print("saw " + x + "; ")).filter(x -> x % 2 == 0);
        System.out.println("(nothing printed yet)");
        System.out.println(s.findFirst().get());

        // a stream can be consumed only once
        Stream<String> once = Stream.of("a", "b");
        once.count();
        try { once.count(); } catch (IllegalStateException e) { System.out.println("IllegalStateException: " + e.getMessage()); }

        // the stream does not modify the source
        List<Integer> src = List.of(3, 1, 2);
        System.out.println(src.stream().sorted().toList() + " source still " + src);
    }
}
