// dcit201-assignment1-java-22481188
Name: DZIMABI RUBY
ID: 22481188
Repository:git@github.com:dzimabi-ruby/dcit201-assignment1-java-22481188.git
// q1-encapsulation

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
//q2-inheritance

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