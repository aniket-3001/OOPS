/** Peer objects that must know each other: the second link is set after both objects exist. */
class TA {
    private Professor professor;
    void setProf(Professor p) { professor = p; }
    void report() { System.out.println("TA reports to " + (professor == null ? "nobody (NOT SET)" : professor.name())); }
    void runRefresherModule() { System.out.println("TA runs the refresher module"); }
}

class Professor {
    private final TA ta1, ta2;
    Professor(TA a, TA b) { ta1 = a; ta2 = b; }
    String name() { return "Prof"; }
    void remind() { ta1.runRefresherModule(); ta2.runRefresherModule(); }
}

public class ProfessorTA {
    public static void main(String[] args) {
        TA a = new TA(), b = new TA();
        Professor p = new Professor(a, b);          // Professor needs the TAs first ...
        a.report();                                  // setProf not called yet: the TA does not know the professor
        a.setProf(p); b.setProf(p);                  // ... so the TAs are told afterwards
        a.report();
        p.remind();
    }
}
