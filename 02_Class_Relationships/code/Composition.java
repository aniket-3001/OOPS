/** Composition: the Manager creates and owns its Project ("has-a", the part cannot outlive the whole). */
class Project {
    private final String name;
    Project(String name) { this.name = name; }
    boolean status() { return true; }
    String getName() { return name; }
}

class Manager {
    private final Project project;                 // created inside, never handed in from outside
    Manager() { this.project = new Project("ABC"); }
    boolean projectCompleted() { return project.status(); }
}

public class Composition {
    public static void main(String[] args) {
        Manager m = new Manager();
        System.out.println("completed? " + m.projectCompleted());
    }
}
