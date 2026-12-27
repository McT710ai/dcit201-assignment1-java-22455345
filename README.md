# dcit201-assignment1-java-22455345
**Full name:** Gustav Tetteh Mac-Tetteh
**Student ID:** 22455345
https://github.com/McT710ai/dcit201-assignment1-java-22455345
## How to run each question

```bash
# Q1 – Encapsulation
cd q1-encapsulation
javac *.java
java WalletTest

# Q2 - Inheritance
cd q2-inheritance
javac *.java
java VehicleTest
```
## Q1 – Encapsulation (Mobile Money Wallet)
### Output

```
=== Q1: Encapsulation - MoMoWallet Test ===

Created wallets:
  Ama Mensah (024****567): GHS 0.00
  Kwame Owusu (020****543): GHS 0.00

--- 1. Valid deposit ---
Deposited GHS 2000.00 to 024****567. New balance: GHS 2000.00
Deposited GHS 1500.00 to 020****543. New balance: GHS 1500.00

--- 2. Invalid deposit ---
Deposit rejected: amount must be greater than 0.
Deposit rejected: amount must be greater than 0.

--- 3. Withdrawal with wrong PIN ---
Withdrawal rejected: wrong PIN.

--- 4. Successful withdrawal ---
Withdrew GHS 500.00 from 024****567. New balance: GHS 1500.00

--- 5. Transfer between wallets ---
Withdrew GHS 300.00 from 024****567. New balance: GHS 1200.00
Deposited GHS 300.00 to 020****543. New balance: GHS 1800.00
Transfer of GHS 300.00 from 024****567 to 020****543 completed.

--- 6. Withdrawal larger than balance ---
Withdrawal rejected: insufficient balance (1200.00).

--- 7. Withdrawal that breaks daily limit ---
Deposited GHS 5000.00 to 024****567. New balance: GHS 6200.00
Withdrawal rejected: daily limit of 5000.00 would be exceeded (already withdrawn 800.00 today).

--- 8. PIN change ---
PIN change rejected: old PIN is incorrect.
PIN change rejected: new PIN must be exactly 4 digits.
PIN changed successfully.
Withdrew GHS 100.00 from 024****567. New balance: GHS 6100.00

--- 9. Invalid phone number ---
Caught expected exception: Invalid phone number. Must be 10 digits starting with 0.
Caught expected exception: Invalid phone number. Must be 10 digits starting with 0.
Caught expected exception: Invalid PIN. Must be exactly 4 digits.

--- 10. Transfer edge cases ---
Transfer rejected: receiver wallet is null.
Transfer rejected: cannot transfer to the same wallet.

=== Final Wallet States ===
Ama Mensah (024****567): GHS 6100.00
Kwame Owusu (020****543): GHS 1800.00
Ama transactions: 5
Kwame transactions: 2

Note: Fields are private; there is no setBalance() and no getPin().
All changes go through validated methods. 
```

## Q2 – Inheritance (Vehicle Fare Test)
### Output
```

=== Q2: Inheritance - Vehicle Fare Test ===

Reg: GR-1234-24 | Capacity: 15 | Route: Accra–Madina
  Fare for 20 km: GHS 18.50

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 42.00

Reg: GT-9999-23 | Capacity: 4 | A/C: No
  Fare for 20 km: GHS 35.00

Reg: GR-2222-22 | Capacity: 45 | Company: VIP Jeoun
  Fare for 20 km: GHS 40.00

Reg: GR-3333-22 | Capacity: 30 | Company: VVIP Transport | Wi-Fi: Yes
  Fare for 20 km: GHS 67.50

Reg: GR-4444-22 | Capacity: 30 | Company: VVIP Transport | Wi-Fi: No
  Fare for 20 km: GHS 67.50

=== Additional checks ===
Trotro reg (final getter): GR-1234-24
Taxi capacity is always 4: 4
IntercityBus company: VIP Jeoun

Note: Vehicle.getRegistrationNumber() is final, so Taxi
cannot override it (see README for the compiler error).

=== Q2 Complete ===

```
### In your README (Q1)
**Why there is no `setBalance()`:**
The balance is the most sensitive piece of state in a wallet. If it could be set
directly, any code could overwrite it with any value, bypassing every rule the
wallet is supposed to enforce. Instead, the balance can only change through
`deposit()`, `withdraw()` and `transfer()`, which each validate the amount,
check the PIN where required, enforce the daily limit, and update the
transaction count. This is the core idea of encapsulation: the object protects
its own invariants and exposes only safe operations.

**Why there is no `getPin()`:**
A PIN is a secret credential, not data the outside world should ever read.
If a `getPin()` existed, any caller could read the PIN and then call
`withdraw()` or `changePin()` as if they were the owner, which defeats the
purpose of the PIN entirely. The PIN is only ever compared internally
(`this.pin.equals(pin)`) inside `withdraw()` and `changePin()`; it is never
returned. The masked phone number (`getMaskedPhone()`) follows the same
principle: it exposes just enough to identify the wallet (`024****567`)
without revealing the full number.

**What could go wrong if `balance` were `public`:**
1. **Arbitrary tampering:** any code could do `ama.balance = 999999;` and
   create money out of nothing, or `ama.balance = 0;` and erase a customer's
   savings.
2. **Bypassing the daily limit:** setting `balance` directly does not update
   `withdrawnToday`, so the `DAILY_LIMIT` check in `withdraw()` could be
   avoided or corrupted.
3. **Bypassing the PIN:** the PIN check lives in `withdraw()`; direct field
   access would let anyone move money without knowing the PIN.
4. **Broken transaction count:** `transactionCount` would no longer reflect
   reality, so auditing and statements would be wrong.
5. **Negative balances:** nothing would stop `ama.balance = -500;`, which is
   meaningless for a wallet.
6. **No single source of truth:** if many parts of a program write to the
   field directly, the rules are scattered and easy to forget, and bugs become
   very hard to trace.

Keeping `balance` private and exposing only validated methods means the wallet
can never enter an invalid state through its public interface.

### In your README (Q2)
### Class hierarchy

```
                    Vehicle
        (registrationNumber, capacity, baseFare)
        calculateFare(km)  |  getDetails()
                    |
        +-----------+-----------+
        |           |           |
     Trotro       Taxi     IntercityBus
   (+ route)   (+ A/C,     (+ company)
               capacity=4)      |
                            VipBus
                          (+ hasWifi)
```

- `Vehicle` is the base class. It holds `registrationNumber` (private final),
  `capacity` (private final) and `baseFare` (protected).
- `Trotro`, `Taxi` and `IntercityBus` extend `Vehicle`.
- `VipBus` extends `IntercityBus` (two-level inheritance).
- `getRegistrationNumber()` is `final` in `Vehicle`, so no subclass can override it.

**Attempting to override `getRegistrationNumber()` in `Taxi`:**

I added this method to `Taxi.java`:

```java
@Override
public String getRegistrationNumber() {
    return "hacked";
}
```

**Compiler error:**

```
Taxi.java:15: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:**

`Vehicle.getRegistrationNumber()` is declared `final`. In Java, a `final`
method cannot be overridden by a subclass — the compiler enforces this at
compile time. The `final` keyword on this getter protects the vehicle's
identity: the registration number is a `private final` field, and making its
getter `final` ensures no subclass (such as `Taxi`) can replace or fake the
registration number. If a subclass could override the getter, it could lie
about its own identity, which would break the design. The compiler error is
therefore a safety feature, not a bug.


