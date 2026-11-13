/** Association: a Contractor knows about a Project that is NOT one of its components. */
class WorkItem {
    private final String name;
    WorkItem(String name) { this.name = name; }
    public String toString() { return name; }
}

class Contractor {
    private WorkItem currentProject;               // a reference to an independently living object
    Contractor(WorkItem p) { this.currentProject = p; }
    void setProject(WorkItem p) { this.currentProject = p; }   // the association can change over time
    public String toString() { return "Contractor works on " + currentProject; }
}

public class Association {
    public static void main(String[] args) {
        WorkItem a = new WorkItem("Bridge"), b = new WorkItem("Tunnel");
        Contractor c = new Contractor(a);
        System.out.println(c);
        c.setProject(b);                           // the Bridge project still exists without the contractor
        System.out.println(c + " ; " + a + " still exists");
    }
}
