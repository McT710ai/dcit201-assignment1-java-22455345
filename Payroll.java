// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 3: Polymorphism

public class Payroll {

  // a) total payroll of all staff
  public static double totalPayroll(Employee[] staff) {
    double total = 0.0;
    for (Employee e : staff) {
      total += e.calculatePay(); // polymorphic call
    }
    return total;
  }

  // b) overloaded bonus methods
  public static double calculateBonus(Employee e) {
    return calculateBonus(e, 0.10); // 10% of pay
  }

  public static double calculateBonus(Employee e, double percent) {
    return e.calculatePay() * percent;
  }

  public static String describe(Employee e) {
    if (e instanceof HourlyEmployee h) {
      return h.getName() + " worked " + h.getHoursWorked() + " hours.";
    } else if (e instanceof CommissionEmployee c) {
      return c.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + ".";
    } else if (e instanceof Intern i) {
      return i.getName() + " is on a fixed amount.";
    } else {
      return e.getName() + " is on a fixed amount.";
    }
  }
}
