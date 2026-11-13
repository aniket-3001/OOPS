/** Facade: one simple entry point in front of a set of complicated subsystems. */
class NetworkTeam { void handleNetwork() { System.out.println("network team handles the issue"); } }
class BillingTeam { void handleBilling() { System.out.println("billing team handles the issue"); } }
class RoamingTeam { void handleRoaming() { System.out.println("roaming team handles the issue"); } }
class AccountTeam { void handleAccount() { System.out.println("account team handles the issue"); } }

class CallCenter {                                              // the facade
    private final NetworkTeam net = new NetworkTeam(); private final BillingTeam bill = new BillingTeam();
    private final RoamingTeam roam = new RoamingTeam(); private final AccountTeam account = new AccountTeam();
    public void handleCalls(int option) {
        switch (option) {
            case 1: net.handleNetwork(); break;
            case 2: bill.handleBilling(); break;
            case 3: roam.handleRoaming(); break;
            case 4: account.handleAccount(); break;
            default: System.out.println("unknown option");
        }
    }
}

public class Client {
    public static void main(String[] args) {
        CallCenter c = new CallCenter();
        c.handleCalls(1);                                       // the client does not know the four teams exist
        c.handleCalls(2);
    }
}
