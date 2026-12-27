// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
  private final List<Notification> notifications = new ArrayList<>();

  public void add(Notification n) {
    if (n == null) {
      System.out.println("Cannot add null notification.");
      return;
    }
    notifications.add(n);
  }

  public double sendAll() {
    double totalCost = 0.0;
    for (Notification n : notifications) {
      System.out.println(n.send());
      if (n.isValidRecipient()) {
        totalCost += n.getCost();
      }
    }
    return totalCost;
  }

  public void scheduleAll(String dateTime) {
    for (Notification n : notifications) {
      if (n instanceof Schedulable s && n.isValidRecipient()) {
        System.out.println(s.schedule(dateTime));
      }
    }
  }
}
