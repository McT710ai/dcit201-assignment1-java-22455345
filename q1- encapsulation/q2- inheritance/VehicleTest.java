// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 2: Inheritance - Test Program

public class VehicleTest {
  public static void main(String[] args) {
    System.out.println("=== Q2: Inheritance - Vehicle Fare Test ===\n");

    Vehicle[] fleet = {
        new Trotro("GR-1234-24", 15, 2.50, "Accra–Madina"),
        new Taxi("GT-5678-23", 5.00, true),
        new Taxi("GT-9999-23", 5.00, false),
        new IntercityBus("GR-2222-22", 45, 10.00, "VIP Jeoun"),
        new VipBus("GR-3333-22", 30, 15.00, "VVIP Transport", true),
        new VipBus("GR-4444-22", 30, 15.00, "VVIP Transport", false)
    };

    for (Vehicle v : fleet) {
      System.out.println(v.getDetails());
      System.out.printf("  Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
    }

    // Show that getRegistrationNumber() is final
    System.out.println("=== Additional checks ===");
    System.out.println("Trotro reg (final getter): " + fleet[0].getRegistrationNumber());
    System.out.println("Taxi capacity is always 4: " + fleet[1].getCapacity());
    System.out.println("IntercityBus company: " + ((IntercityBus) fleet[3]).getCompany());

    System.out.println("\nNote: Vehicle.getRegistrationNumber() is final, so Taxi");
    System.out.println("cannot override it (see README for the compiler error).");
    System.out.println("\n=== Q2 Complete ===");
  }
}