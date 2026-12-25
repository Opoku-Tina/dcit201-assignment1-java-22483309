// Name: Ernestina Opoku 
// Student ID: 22483309
// Question 2: Inheritance Test

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Legon-Circle"),
            new Taxi("GE-5678-23", 8.00, true),
            new IntercityBus("GT-9012-22", 45, 20.00, "STC"),
            new VipBus("GV-3456-21", 30, 40.00, "VIP Jeoun", true)
        };

        double km = 20.0;
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n", km, v.calculateFare(km));
        }
    }
}