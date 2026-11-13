import java.util.*;

/** A small parking lot: enums for types, a strategy for pricing, a map for tickets. */
public class ParkingLotDemo {
    enum VehicleType { MOTORCYCLE, CAR, TRUCK }
    enum SpotSize { SMALL, MEDIUM, LARGE;
        boolean fits(VehicleType v) { return switch (v) { case MOTORCYCLE -> true; case CAR -> this != SMALL; case TRUCK -> this == LARGE; }; }
    }
    record Vehicle(String plate, VehicleType type) { }
    record Ticket(int id, Vehicle vehicle, int spotNumber, long entryMinute) { }

    interface PricingStrategy { long fee(VehicleType type, long minutes); }
    static class HourlyPricing implements PricingStrategy {
        public long fee(VehicleType type, long minutes) {
            long hours = Math.max(1, (minutes + 59) / 60);                // round up, minimum one hour
            int rate = switch (type) { case MOTORCYCLE -> 10; case CAR -> 20; case TRUCK -> 50; };
            return hours * rate;
        }
    }

    static class ParkingLot {
        private final SpotSize[] spots;
        private final Ticket[] occupant;                                  // by spot number
        private final Map<Integer, Ticket> active = new HashMap<>();
        private final PricingStrategy pricing;
        private int nextId = 1;
        ParkingLot(SpotSize[] spots, PricingStrategy pricing) { this.spots = spots; this.occupant = new Ticket[spots.length]; this.pricing = pricing; }

        Optional<Ticket> park(Vehicle v, long nowMinute) {
            int best = -1;                                                // smallest free spot that fits
            for (int i = 0; i < spots.length; i++)
                if (occupant[i] == null && spots[i].fits(v.type()) && (best < 0 || spots[i].ordinal() < spots[best].ordinal())) best = i;
            if (best < 0) return Optional.empty();
            Ticket t = new Ticket(nextId++, v, best, nowMinute);
            occupant[best] = t; active.put(t.id(), t);
            return Optional.of(t);
        }

        long leave(int ticketId, long nowMinute) {
            Ticket t = active.remove(ticketId);
            if (t == null) throw new IllegalArgumentException("unknown ticket " + ticketId);
            occupant[t.spotNumber()] = null;
            return pricing.fee(t.vehicle().type(), nowMinute - t.entryMinute());
        }
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(new SpotSize[]{SpotSize.SMALL, SpotSize.MEDIUM, SpotSize.LARGE}, new HourlyPricing());
        Ticket bike = lot.park(new Vehicle("B1", VehicleType.MOTORCYCLE), 0).get();
        Ticket car = lot.park(new Vehicle("C1", VehicleType.CAR), 0).get();
        Ticket truck = lot.park(new Vehicle("T1", VehicleType.TRUCK), 0).get();
        System.out.println("spots: bike " + bike.spotNumber() + ", car " + car.spotNumber() + ", truck " + truck.spotNumber());
        System.out.println("second car: " + lot.park(new Vehicle("C2", VehicleType.CAR), 5));   // MEDIUM and LARGE taken
        System.out.println("fee car 61 min: " + lot.leave(car.id(), 61));                       // 2 hours * 20
        System.out.println("fee bike 5 min: " + lot.leave(bike.id(), 5));                       // minimum 1 hour * 10
        System.out.println("second car now: " + lot.park(new Vehicle("C2", VehicleType.CAR), 70).map(t -> "spot " + t.spotNumber()).orElse("none"));
        try { lot.leave(99, 80); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
