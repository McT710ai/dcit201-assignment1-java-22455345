// Name: Gustav Tetteh Mac-Tetteh
// Student ID: 22455345
// Question 1: Encapsulation - Test Program

public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== Q1: Encapsulation - MoMoWallet Test ===\n");

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Owusu", "0209876543", "5678");
        System.out.println("Created wallets:");
        System.out.println("  " + ama);
        System.out.println("  " + kwame);
        System.out.println();

        // 1. Valid deposit
        System.out.println("--- 1. Valid deposit ---");
        ama.deposit(2000.0);
        kwame.deposit(1500.0);
        System.out.println();

        // 2. Invalid deposit (0 or negative)
        System.out.println("--- 2. Invalid deposit ---");
        ama.deposit(0);
        ama.deposit(-100);
        System.out.println();

        // 3. Withdrawal with wrong PIN
        System.out.println("--- 3. Withdrawal with wrong PIN ---");
        ama.withdraw(200.0, "9999");
        System.out.println();

        // 4. Successful withdrawal
        System.out.println("--- 4. Successful withdrawal ---");
        ama.withdraw(500.0, "1234");
        System.out.println();

        // 5. Transfer between wallets
        System.out.println("--- 5. Transfer between wallets ---");
        ama.transfer(kwame, 300.0, "1234");
        System.out.println();

        // 6. Withdrawal larger than the balance
        System.out.println("--- 6. Withdrawal larger than balance ---");
        ama.withdraw(100000.0, "1234");
        System.out.println();

        // 7. Withdrawal that breaks the daily limit
        System.out.println("--- 7. Withdrawal that breaks daily limit ---");
        ama.deposit(5000.0); // balance becomes 6200
        ama.withdraw(4500.0, "1234");
        System.out.println();

        // 8. PIN change (wrong old PIN, invalid new PIN, valid change)
        System.out.println("--- 8. PIN change ---");
        ama.changePin("0000", "4321");
        ama.changePin("1234", "12");
        ama.changePin("1234", "4321");
        // Verify new PIN works
        ama.withdraw(100.0, "4321");
        System.out.println();

        // 9. Invalid phone number caught
        System.out.println("--- 9. Invalid phone number ---");
        try {
            new MoMoWallet("Bad Phone", "241234567", "1234");
            System.out.println("ERROR: should have thrown!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Phone", "02412345678", "1234");
            System.out.println("ERROR: should have thrown!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241234567", "12");
            System.out.println("ERROR: should have thrown!");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
        System.out.println();

        // 10. Transfer edge cases: null receiver, same wallet
        System.out.println("--- 10. Transfer edge cases ---");
        ama.transfer(null, 50.0, "4321");
        ama.transfer(ama, 50.0, "4321");
        System.out.println();

        // Print both wallets at the end
        System.out.println("=== Final Wallet States ===");
        System.out.println(ama);
        System.out.println(kwame);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kwame transactions: " + kwame.getTransactionCount());
        System.out.println("\nNote: Fields are private; there is no setBalance() and no getPin().");
        System.out.println("All changes go through validated methods.");
    }
}
