// DZIMABI RUBY
// 22481188
// QUESTION 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Vehicle("GR-1234-24", 15, 5),
                new Trotro("GT-2222-23", 15, 3, "Madina - Circle"),
                new Taxi("GW-3333-22", 10, true),
                new IntercityBus("AS-4444-24", 50, 30, "STC"),
                new VipBus("GE-5555-25", 35, 30, "VIP", true)
        };
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
    }
    }
}
