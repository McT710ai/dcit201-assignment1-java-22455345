// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {
  private double hourlyRate;
  private int hoursWorked;

  public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
    super(name, staffId, 0.0);
    this.hourlyRate = hourlyRate;
    this.hoursWorked = hoursWorked;
  }

  @Override
  public double calculatePay() {
    int normalHours = Math.min(hoursWorked, 160);
    int overtimeHours = Math.max(0, hoursWorked - 160);
    return normalHours * hourlyRate + overtimeHours * hourlyRate * 1.5;
  }

  @Override
  public String getRole() {
    return "Hourly";
  }

  public int getHoursWorked() {
    return hoursWorked;
  }

  public double getHourlyRate() {
    return hourlyRate;
  }
}
