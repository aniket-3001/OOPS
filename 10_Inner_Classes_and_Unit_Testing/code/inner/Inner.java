/** Lecture 16: inner classes. */
class SamsungGalaxy {
    private int version = 2;
    private FixedBattery myBattery;

    public SamsungGalaxy() { myBattery = new FixedBattery(); }     // inside the outer class: just `new`

    public class FixedBattery {
        private int version = 3;
        public void print() {
            int version = 4;                                       // local variable
            System.out.println(version);                           // 4: the local variable
            System.out.println(this.version);                      // 3: the inner object's field
            System.out.println(SamsungGalaxy.this.version);        // 2: the OUTER object's field
        }
        public boolean runDiagnosis() { return version > 0; }
    }
    public FixedBattery getBattery() { return myBattery; }
}

/** The university example: an inner class can read the enclosing object's private fields. */
class University {
    private String name;
    public University(String name) { this.name = name; }

    public class Student {
        private String studentName;
        public Student(String studentName) { this.studentName = studentName; }
        public void displayStudentInfo() {
            System.out.println("University: " + name);             // direct access to the outer private field
            System.out.println("Student Name: " + studentName);
        }
    }
    static class Registry {                                        // static nested class: no outer instance needed
        String describe() { return "a static nested class has no enclosing University object"; }
    }
}

public class Inner {
    public static void main(String[] args) {
        SamsungGalaxy sg = new SamsungGalaxy();
        SamsungGalaxy.FixedBattery sgb = sg.new FixedBattery();    // the OUTER OBJECT is required to create an inner object
        sgb.print();
        System.out.println(sgb.runDiagnosis());

        University myUniversity = new University("My University");
        University.Student student1 = myUniversity.new Student("John Doe");
        student1.displayStudentInfo();
        University.Student student2 = myUniversity.new Student("Jane Smith");
        student2.displayStudentInfo();
        System.out.println(new University.Registry().describe());  // static nested: no outer instance
    }
}
