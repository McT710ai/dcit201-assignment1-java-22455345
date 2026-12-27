// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {
  public static final double COST_PER_BLOCK = 0.05;
  public static final int BLOCK_SIZE = 160;

  public SmsNotification(String recipient, String message) {
    super(recipient, message);
  }

  @Override
  public String getChannel() {
    return "SMS";
  }

  @Override
  public boolean isValidRecipient() {
    // 10 digits starting with 0
    return getRecipient() != null && getRecipient().matches("0\\d{9}");
  }

  @Override
  public double getCost() {
    int blocks = (int) Math.ceil(getMessage().length() / (double) BLOCK_SIZE);
    return blocks * COST_PER_BLOCK;
  }

  @Override
  public String schedule(String dateTime) {
    return "SMS to " + getRecipient() + " scheduled for " + dateTime;
  }
}
