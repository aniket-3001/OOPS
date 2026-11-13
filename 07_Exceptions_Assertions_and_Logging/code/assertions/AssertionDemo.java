public class AssertionDemo {
    public static void main(String[] args) {
        int i; int sum = 0;
        for (i = 0; i < 10; i++) sum += i;
        assert i == 10;                                       // passes
        assert sum > 10 && sum < 5 * 10 : "sum is " + sum;    // sum is 45: passes
        System.out.println("finished (assertions " + (AssertionDemo.class.desiredAssertionStatus() ? "enabled" : "disabled") + ")");
        assert i != 10 : "deliberate failure: i = " + i;      // fails only when run with -ea
        System.out.println("reached after the failing assert");
    }
}
