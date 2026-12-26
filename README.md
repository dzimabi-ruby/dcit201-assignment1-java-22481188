## dcit201-assignment1-java-22481188
Name: DZIMABI RUBY
ID: 22481188
Repository:git@github.com:dzimabi-ruby/dcit201-assignment1-java-22481188.git
## q1-encapsulation

Run: `cd q1-encapsulation`, then `javac *.java` and `java WalletTest`

Output:

```
Deposit 10000: true
Deposit -50: false
Withdraw with wrong PIN: false
Withdraw 1000: true
Transfer 500 to Kofi: true
Kofi withdraws more than balance: false
Ama breaks daily limit: false
Transfer to null: false
Transfer to same wallet: false
Change PIN: true
Change PIN with wrong old PIN: false
Change PIN to 3 digits: false
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama Mensah (024****567): GHS 8500.00 | transactions: 3
Kofi Boateng (020****543): GHS 500.00 | transactions: 1
```

There is no setBalance() because any code could then set any amount and skip the rules. Money should only move through deposit, withdraw and transfer. There is no getPin() because the PIN is secret; the class checks it itself. If balance were public, code could make it negative, add money from nowhere, or avoid the PIN, daily limit and transaction count.
##q2-inheritance

Run: `cd q2-inheritance`, then `javac *.java` and `java VehicleTest`

Output:

```
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00
Reg: GT-2222-23 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-3333-22 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4444-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 60.00
Reg: GE-5555-25 | Capacity: 35 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
Compiler error from overriding getRegistrationNumber() in Taxi:

Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() { return "x"; }
^
overridden method is final
1 error

The method is declared final in Vehicle, so a subclass is not allowed to override it.

## q3-polymorphism

Run: `cd q3-polymorphism`, then `javac *.java` and `java PayrollTest`

Output:

```
S001 | Akua Owusu | Salaried | GHS 4000.00
H001 | Yaw Darko | Hourly | GHS 3500.00
C001 | Esi Appiah | Commission | GHS 2750.00
I001 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Default bonus: GHS 400.00
15% bonus: GHS 600.00
Akua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Esi Appiah sold GHS 15000.00
Kwame Asante is on a fixed amount
```

Compile-time polymorphism: the two overloaded calculateBonus methods. The compiler picks one from the arguments.

Run-time polymorphism: the overridden calculatePay() and getRole() methods. Java picks the version from the actual object while the program runs. So although the array type is Employee[], each object prints its own role.

## q4-abstraction

Run: `cd q4-abstraction`, then `javac *.java` and `java NotificationTest`

Output:

```
SMS to 0241234567: Lectures start on Monday. (GHS 0.05)
SMS to 0209876543: Reminder. Reminder. Reminder. ... (GHS 0.10)
Email to student@st.ug.edu.gh: Your results are now available... (GHS 0.00)
Push to tok_abc12345: Assignment 1 is due soon. (GHS 0.00)
FAILED: invalid SMS recipient 12345
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

Compiler error from new Notification(...):

NotificationTest.java:18: error: illegal start of type
new Notification("a", "b");
^
NotificationTest.java:18: error: invalid method declaration; return type required
new Notification("a", "b");
^
NotificationTest.java:18: error: illegal start of type
new Notification("a", "b");
^
3 errors


Notification is abstract: it has methods with no body, so Java will not create an object of it. It is an abstract class because all notifications share fields, a constructor and send(). Schedulable is an interface because it only describes an ability that some notifications have (SMS and email, but not push).

## AI use

I used Claude (an AI tool). It explained the assignment and Git/IntelliJ setup, reviewed my code 