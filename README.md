# DCIT 201 Assignment 1 — Object-Oriented Programming in Java

**Name:** Ernestina Opoku
**Student ID:** 22483309
**Repository:** https://github.com/Opoku-Tina/dcit201-assignment1-java-22483309

## How to run each question

Each question is self-contained (no package statements). Open a terminal in each folder and run:

```bash
cd q1-encapsulation && javac *.java && java WalletTest
cd q2-inheritance  && javac *.java && java VehicleTest
cd q3-polymorphism && javac *.java && java PayrollTest
cd q4-abstraction  && javac *.java && java NotificationTest
'''
## Q1 Output

```text
=== Valid deposit ===
Deposit 1500.00: true
=== Invalid deposit (negative) ===
Deposit -200.00: false
Deposit 0.00: false
=== Withdrawal with wrong PIN ===
Withdraw 100 with PIN 9999: false
=== Successful withdrawal ===
Withdraw 200 with PIN 1234: true
=== Transfer between wallets ===
Transfer 300 to Kofi: true
Transfer to self: false
Transfer to null: false
=== Withdrawal larger than balance ===
Withdraw 999999 with PIN 1234: false
=== Withdrawal that breaks daily limit ===
Deposit 6000 first: true
Withdraw 4500 with PIN 1234: true
Withdraw 100 more (would exceed limit): false
=== PIN change ===
Change PIN with wrong old PIN: false
Change PIN with bad new PIN (length): false
Change PIN correctly: true
Withdraw using new PIN: false
Withdraw using old PIN: false
=== Invalid phone number caught ===
Caught: Phone number must be 10 digits starting with 0
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must contain only digits
=== Final wallets ===
Ama Mensah (024****567): GHS 2500.00
Kofi Boateng (055****543): GHS 300.00
Ama transactions: 5
Kofi transactions: 1
```

## Q2 Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Legon-Circle
  Fare for 20 km: GHS 21.00
Reg: GE-5678-23 | Capacity: 4 | A/C: Yes
  Fare for 20 km: GHS 45.60
Reg: GT-9012-22 | Capacity: 45 | Company: STC
  Fare for 20 km: GHS 50.00
Reg: GV-3456-21 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare for 20 km: GHS 75.00
```

## Q3 Output

```text
=== Staff ===
S001 - Akosua Owusu (Salaried): GHS 4500.00
H002 - Kwame Asante (Hourly): GHS 4750.00
C003 - Adjoa Darko (Commission): GHS 4500.00
I004 - Yaw Mensah (Intern): GHS 1200.00

Total payroll: GHS 14950.00

=== Bonuses for first employee ===
10% bonus: GHS 450.00
15% bonus: GHS 675.00

=== Descriptions ===
Akosua Owusu is on a fixed amount.
Kwame Asante worked 180.0 hours.
Adjoa Darko sold GHS 50000.00.
Yaw Mensah is on a fixed amount.
```

## Q4 Output

```text
=== Sending all ===
[SMS] to 0241234567: "Your exam timetable is ready." (cost GHS 0.05)
[SMS] to 0559876543: "Dear student, please note that..." (cost GHS 0.10)
[Email] to student@ug.edu.gh: "Results are out on the portal." (cost GHS 0.00)
[Push] to tok_1234567890: "New notice posted." (cost GHS 0.00)
FAILED: invalid recipient for SMS -> 12345
FAILED: invalid recipient for Email -> not-an-email
FAILED: invalid recipient for Push -> invalidtoken
Total cost of valid notifications: GHS 0.15

=== Scheduling all valid Schedulable notifications ===
SMS scheduled for 2026-10-15 09:00
Email scheduled for 2026-10-15 09:00
```

## Q1 Explanation

The class has no `setBalance()` because the balance must only change through `deposit()`, `withdraw()` and `transfer()`, which enforce the rules (positive amounts, sufficient balance, daily limit) and keep `transactionCount` correct. There is no `getPin()` so the PIN can never be read from outside the class; it can only be verified internally and changed via `changePin()`. If `balance` were public, any code could set it to any value (including negative or an inflated amount), bypass the daily limit, and break the link between balance and transaction history.

## Q2 Explanation

Class hierarchy:

```text
        Vehicle
        /  |  \
    Trotro Taxi IntercityBus
                      |
                    VipBus
```

When trying to override `getRegistrationNumber()` in `Taxi`, the compiler error is:

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
```

Explanation: `getRegistrationNumber()` is declared `final` in `Vehicle`. A `final` method cannot be overridden by a subclass. This protects the registration number from being changed by any subclass.

## Q3 Explanation

Compile-time polymorphism is shown by the two overloaded `Payroll.calculateBonus` methods — the compiler chooses which one to call based on the arguments. Run-time polymorphism is shown by `calculatePay()` and `getRole()` being overridden in the subclasses and called through an `Employee` reference in the loop, in `toString()`, and in `totalPayroll()`. Each employee prints the correct role because `toString()` calls `getRole()` and `calculatePay()`, which are dynamically dispatched to the actual object's class at runtime, even though the array type is `Employee[]`.

## Q4 Explanation

Trying `new Notification("0241234567", "Hi")` gives:

```text
error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
```

Explanation: `Notification` is abstract because it represents a general idea with no channel, no way to validate a recipient and no cost on its own. Those are only meaningful for a concrete channel (SMS, email, push), so the abstract methods force every subclass to provide them. `Schedulable` is an interface because scheduling is an optional capability across different classes (SMS and email are schedulable, push is not); an interface lets a class implement it without being part of a single inheritance tree, and `NotificationService` can check for it with `instanceof`.

## AI Tools

I used ChatGPT to help me understand the assignment requirements, debug compilation errors, and guide me through setting up Java, VS Code and Git. I wrote and tested all code myself and can explain every line.