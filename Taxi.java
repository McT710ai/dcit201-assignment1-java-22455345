// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 2: Inheritance

public class Taxi extends Vehicle {
  private boolean airConditioned;

  // Taxi always has capacity 4
  public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
    super(registrationNumber, 4, baseFare);
    this.airConditioned = airConditioned;
  }

  @Override
  public double calculateFare(double km) {
    double fare = super.calculateFare(km);
    if (airConditioned) {
      fare = fare * 1.20; // +20% for A/C
    }
    return fare;
  }

  @Override
  public String getDetails() {
    return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
  }

  public boolean isAirConditioned() {
    return airConditioned;
  }

  @Override
  public String getRegistrationNumber() {
    return "hacked";
  }
}
