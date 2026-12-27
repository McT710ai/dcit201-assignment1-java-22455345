// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 4: Abstraction - Test Program

public class NotificationTest {
  public static void main(String[] args) {
    System.out.println("=== Q4: Abstraction - Notification Service Test ===\n");

    NotificationService service = new NotificationService();

    // At least one of each type
    service.add(new SmsNotification("0241234567", "Exam timetable is out."));
    service.add(new SmsNotification("0241234567",
        "This is a very long SMS message that is deliberately longer than one hundred and sixty characters so that the cost is charged for more than one block of one hundred and sixty characters. Please count the blocks."));
    service.add(new EmailNotification("ama.mensah@ug.edu.gh", "Welcome to the faculty."));
    service.add(new PushNotification("tok_ABC123456", "You have a new notice."));

    // One with an invalid recipient
    service.add(new SmsNotification("12345", "Bad number."));
    service.add(new EmailNotification("not-an-email", "Bad email."));
    service.add(new PushNotification("tok_short", "Bad token."));

    System.out.println("--- sendAll ---");
    double total = service.sendAll();
    System.out.printf("%nTotal cost of valid notifications: GHS %.2f%n", total);

    System.out.println("\n--- scheduleAll ---");
    service.scheduleAll("2025-12-01 09:00");

    System.out.println("\n=== Q4 Complete ===");
  }
}