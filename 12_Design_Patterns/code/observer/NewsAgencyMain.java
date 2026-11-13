import java.util.ArrayList;
import java.util.List;

/** Observer: a one-to-many dependency; when the subject changes, all its observers are notified automatically. */
interface Observer { void update(String news); }

class NewsAgency {                                              // the subject
    private final List<Observer> observers = new ArrayList<>();
    private String latest;
    void attach(Observer o) { observers.add(o); }
    void detach(Observer o) { observers.remove(o); }
    void publish(String news) { latest = news; for (Observer o : observers) o.update(news); }
}
class Channel implements Observer {
    private final String name;
    Channel(String name) { this.name = name; }
    public void update(String news) { System.out.println(name + " received: " + news); }
}

public class NewsAgencyMain {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();
        Observer web = new Channel("Website"), tv = new Channel("TV");
        agency.attach(web); agency.attach(tv);
        agency.publish("Match won");
        agency.detach(tv);
        agency.publish("Rain tomorrow");                         // only the website is notified now
    }
}
