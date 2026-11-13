class NoWaterException extends Exception {                    // checked: extends Exception
    public NoWaterException(String message) { super(message); }
}

class Wendy { Object getADrink() { return null; } }           // never has water

class Andy {
    private final Wendy wendy = new Wendy();
    void getWater() throws NoWaterException {                 // a checked exception MUST be declared
        Object water = wendy.getADrink();
        if (water == null) throw new NoWaterException("NO Water");
    }
    void drinkWater() {                                       // and every caller must catch or declare it
        try { getWater(); }
        catch (NoWaterException e) { System.out.println("handled: " + e.getMessage()); }
    }
}

public class NoWater {
    public static void main(String[] args) { new Andy().drinkWater(); }
}
