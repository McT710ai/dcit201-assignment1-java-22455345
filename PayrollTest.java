// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 3: Polymorphism - Test Program

public class PayrollTest {
  public static void main(String[] args) {
    System.out.println("=== Q3: Polymorphism - Staff Payroll Test ===\n");

    Employee[] staff = {
        new Employee("Ama Mensah", "S001", 4000.0),
        new HourlyEmployee("Kwame Owusu", "H002", 25.0, 180), // 160 normal + 20 overtime
        new CommissionEmployee("Esi Boateng", "C003", 2000.0, 50000.0, 0.05),
        new Intern("Yaw Asante", "I004")
    };

    System.out.println("--- Staff ---");
    for (Employee e : staff) {
      System.out.println(e);
    }

    System.out.printf("%n--- Total payroll ---%nTotal: GHS %.2f%n",
        Payroll.totalPayroll(staff));

    System.out.println("\n--- Bonus calculations (for Ama Mensah) ---");
    Employee target = staff[0];
    System.out.printf("Bonus (10%%, default): GHS %.2f%n",
        Payroll.calculateBonus(target));
    System.out.printf("Bonus (15%%):          GHS %.2f%n",
        Payroll.calculateBonus(target, 0.15));

    System.out.println("\n--- describe() for each employee ---");
    for (Employee e : staff) {
      System.out.println(Payroll.describe(e));
    }

    System.out.println("\nNote: The array type is Employee[], but each object's");
    System.out.println("getRole() and calculatePay() are resolved at run time.");
    System.out.println("\n=== Q3 Complete ===");
  }
}
