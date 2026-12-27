// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 2: Inheritance

public class VipBus extends IntercityBus {
  private boolean hasWifi;

  public VipBus(String registrationNumber, int capacity, double baseFare,
      String company, boolean hasWifi) {
    super(registrationNumber, capacity, baseFare, company);
    this.hasWifi = hasWifi;
  }

  @Override
  public double calculateFare(double km) {
    return super.calculateFare(km) * 1.5; // 1.5 × IntercityBus fare
  }

  @Override
  public String getDetails() {
    return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
  }

  public boolean hasWifi() {
    return hasWifi;
  }
}
