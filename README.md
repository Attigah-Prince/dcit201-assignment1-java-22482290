# DCIT 201 Assignment 1

// Name: Attigah Prince Yaw
// Student ID: 22482290
Repository: https://github.com/Attigah-Prince/dcit201-assignment1-java-22482290.git

Requires JDK 16 or later.

## q1-encapsulation

Run:

    cd q1-encapsulation
    javac *.java
    java WalletTest

Output:

```
Valid deposit: true
Invalid deposit (-50): false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Ama breaks daily limit (4500): false
Change PIN with wrong old PIN: false
Change PIN to 12: false
Change PIN: true
Ama's transactions: 3
Caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

### Explanation

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules. There is no getPin() because the PIN is secret: the class only needs to compare it, never hand it out.

If balance were public, any code could write `wallet.balance = 1000000;` or make it negative, skipping the PIN, the daily limit and the transaction count.

## q2-inheritance

Run:

    cd q2-inheritance
    javac *.java
    java VehicleTest

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-1357-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Explanation

```
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

Overriding getRegistrationNumber() in Taxi gives:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in Vehicle, so no subclass may override it. This guarantees every vehicle reports its real registration number.

## q3-polymorphism

Run:

    cd q3-polymorphism
    javac *.java
    java PayrollTest

Output:

```
E001 | Akua Owusu | Salaried | GHS 4000.00
E002 | Yaw Darko | Hourly | GHS 4375.00
E003 | Efua Asante | Commission | GHS 3500.00
E004 | Kojo Annan | Intern | GHS 1200.00
Total payroll: GHS 13075.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kojo Annan is on a fixed amount
```

### Explanation

Compile-time polymorphism: the two calculateBonus methods in Payroll have the same name but different parameters. The compiler picks one from the arguments.

Run-time polymorphism: the subclasses override calculatePay() and getRole(). Java picks the version when the program runs.

Each role is correct in an Employee[] array because the array type only limits which methods we may call. The method that runs depends on the actual object, so toString() calling getRole() on an Intern runs the Intern version.

## q4-abstraction

Run:

    cd q4-abstraction
    javac *.java
    java NotificationTest

Output:

```
SMS to 0241234567: Lectures start Monday. (cost: GHS 0.05)
SMS to 0209876543: Reminder: Reminder: Reminder: ... (cost: GHS 0.10)
Email to ama@st.ug.edu.gh: Your results have been publish... (cost: GHS 0.00)
Push to tok_abc123456: Lab moved to Room 3. (cost: GHS 0.00)
FAILED: invalid Email recipient kofi.example.com
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### Explanation

Trying `new Notification("a", "b")` gives:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

Notification is abstract: it has methods with no body, so Java will not create an object of it.

Notification is an abstract class because all channels share fields, a constructor and the send() method. Schedulable is an interface because it only describes an ability that some channels have (SMS and email) and others do not (push).

## Errors and fixes

### Deliberate errors (practice exercise)

I had an AI tool put one error into a copy of each question, record what Java reported, and fix it. These errors were planted on purpose. They were not in my original code.

**1. Q1, logic error: withdrawals were not counted** (`MoMoWallet.java`, `withdraw`)

Planted: the line `transactionCount++;` was removed. It compiles, but the test prints `Ama's transactions: 1` instead of `3`.

Fixed:

```java
balance -= amount;
withdrawnToday += amount;
transactionCount++;
```

**2. Q2, compile error: subclass cannot see a field** (`Vehicle.java`)

Planted: `private double baseFare;`

```
Trotro.java:15: error: baseFare has private access in Vehicle
```

Fixed, so that `Trotro` can use it:

```java
protected double baseFare;
```

**3. Q3, logic error: wrong overtime pay** (`HourlyEmployee.java`, `calculatePay`)

Planted: `return 160 * hourlyRate + hoursWorked * hourlyRate * 1.5;`

The first 160 hours were paid twice. Yaw Darko got GHS 10375.00 instead of GHS 4375.00, and total payroll became GHS 19075.00.

Fixed:

```java
return 160 * hourlyRate + (hoursWorked - 160) * hourlyRate * 1.5;
```

**4. Q4, compile error: missing method** (`PushNotification.java`)

Planted: `getCost()` was removed.

```
PushNotification.java:5: error: PushNotification is not abstract and does not override abstract method getCost() in Notification
```

Fixed:

```java
@Override
public double getCost() {
    return 0;
}
```

### A real bug found in the original code

**Q1: the wallet accepted values that are not real amounts.** `deposit(Double.NaN)` returned `true` and made the balance `NaN`. `deposit(Double.POSITIVE_INFINITY)` made it `Infinity`. `withdraw(Double.NaN, pin)` also returned `true`. This happened because every comparison with `NaN` is false, so `amount <= 0` did not reject it.

Fixed in `deposit`:

```java
if (!Double.isFinite(amount) || amount <= 0) {
```

The same `!Double.isFinite(amount)` check was added to the condition in `withdraw`.

## AI tool statement

I used Claude (an AI tool by Anthropic) to review my code,and fix the four practice errors above, fix the NaN and Infinity bug, rename the explanation headings, and write the "Errors and fixes" section.
