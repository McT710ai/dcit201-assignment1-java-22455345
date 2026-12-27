// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 1: Encapsulation - Mobile Money Wallet

public class MoMoWallet {

  // Constant: daily withdrawal/transfer limit
  public static final double DAILY_LIMIT = 5000.0;

  // Private fields - no direct access from outside
  private String ownerName;
  private final String phoneNumber;
  private String pin;
  private double balance;
  private double withdrawnToday;
  private int transactionCount;

  // Constructor: balance always starts at 0
  public MoMoWallet(String ownerName, String phoneNumber, String pin) {
    // Validate phone number: exactly 10 digits, starting with 0
    if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
      throw new IllegalArgumentException(
          "Invalid phone number. Must be 10 digits starting with 0.");
    }
    // Validate PIN: exactly 4 digits
    if (pin == null || !pin.matches("\\d{4}")) {
      throw new IllegalArgumentException(
          "Invalid PIN. Must be exactly 4 digits.");
    }
    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0;
    this.withdrawnToday = 0.0;
    this.transactionCount = 0;
  }

  // Deposit: rejects amounts of 0 or less
  public boolean deposit(double amount) {
    if (amount <= 0) {
      System.out.println("Deposit rejected: amount must be greater than 0.");
      return false;
    }
    balance += amount;
    transactionCount++;
    System.out.printf("Deposited GHS %.2f to %s. New balance: GHS %.2f%n",
        amount, getMaskedPhone(), balance);
    return true;
  }

  // Withdraw: fails if PIN wrong, amount <= 0, amount > balance,
  // or would take withdrawnToday above DAILY_LIMIT
  public boolean withdraw(double amount, String pin) {
    if (pin == null || !this.pin.equals(pin)) {
      System.out.println("Withdrawal rejected: wrong PIN.");
      return false;
    }
    if (amount <= 0) {
      System.out.println("Withdrawal rejected: amount must be greater than 0.");
      return false;
    }
    if (amount > balance) {
      System.out.printf("Withdrawal rejected: insufficient balance (%.2f).%n", balance);
      return false;
    }
    if (withdrawnToday + amount > DAILY_LIMIT) {
      System.out.printf("Withdrawal rejected: daily limit of %.2f would be exceeded " +
          "(already withdrawn %.2f today).%n", DAILY_LIMIT, withdrawnToday);
      return false;
    }
    balance -= amount;
    withdrawnToday += amount;
    transactionCount++;
    System.out.printf("Withdrew GHS %.2f from %s. New balance: GHS %.2f%n",
        amount, getMaskedPhone(), balance);
    return true;
  }

  // Transfer: uses own withdraw() and receiver's deposit()
  public boolean transfer(MoMoWallet to, double amount, String pin) {
    if (to == null) {
      System.out.println("Transfer rejected: receiver wallet is null.");
      return false;
    }
    if (to == this) {
      System.out.println("Transfer rejected: cannot transfer to the same wallet.");
      return false;
    }
    // Use our own withdraw (checks PIN, balance, daily limit)
    // Note: withdraw() increments transactionCount by 1 on success.
    if (!withdraw(amount, pin)) {
      return false;
    }
    // Deposit into receiver (does not require receiver's PIN)
    to.deposit(amount);
    // withdraw() already counted 1 transaction for sender;
    // deposit() counted 1 for receiver. That is correct per requirement 7:
    // "Each successful deposit, withdrawal or transfer counts as one transaction."
    // We count the transfer as one transaction on the sender side (already done
    // inside withdraw()). To avoid double-counting, we do not increment again.
    System.out.printf("Transfer of GHS %.2f from %s to %s completed.%n",
        amount, getMaskedPhone(), to.getMaskedPhone());
    return true;
  }

  // Change PIN: old PIN must be correct, new PIN must be 4 digits
  public boolean changePin(String oldPin, String newPin) {
    if (oldPin == null || !this.pin.equals(oldPin)) {
      System.out.println("PIN change rejected: old PIN is incorrect.");
      return false;
    }
    if (newPin == null || !newPin.matches("\\d{4}")) {
      System.out.println("PIN change rejected: new PIN must be exactly 4 digits.");
      return false;
    }
    this.pin = newPin;
    System.out.println("PIN changed successfully.");
    return true;
  }

  // Getters only - NO setBalance(), NO getPin()
  public String getOwnerName() {
    return ownerName;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public double getBalance() {
    return balance;
  }

  public int getTransactionCount() {
    return transactionCount;
  }

  // Masked phone: 024****567 (first 3 digits + **** + last 3 digits)
  public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
  }

  @Override
  public String toString() {
    return String.format("%s (%s): GHS %.2f",
        ownerName, getMaskedPhone(), balance);
  }
}
