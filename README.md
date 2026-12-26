# DCIT 201: Programming I, Assignment 1
**Name:** Agnes Offeibeah Danso-Agyei  
**Student ID:** 22443452  
**Repository:** https://github.com/offeibeahdansoagyei-jpg/dcit201-assignment1-java-22443452

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Ama breaks daily limit (4500): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 4321: true
Withdraw with old PIN: false
Withdraw with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7190.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README

There is no `setBalance()` because the balance should change only through `deposit`, `withdraw` and `transfer`, which check the rules first. A setter would let other code skip those checks. There is no `getPin()` because no outside code needs to read the PIN. The class checks a PIN that is passed in and never gives the stored one out.

If `balance` were public, any class could write `wallet.balance = 1000000;` or make it negative. That would bypass the amount check, the PIN, the daily limit and the transaction count.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GE-1357-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README

#### Class hierarchy

```
Vehicle
|-- Trotro
|-- Taxi
+-- IntercityBus
    +-- VipBus
```

#### Overriding `getRegistrationNumber()` in Taxi

I added this method to `Taxi`, compiled, then removed it:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

Compiler error:

```
Taxi.java:22: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`. A final method cannot be overridden by a subclass, so every vehicle reports its registration number in the same way.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Sam | Commission | GHS 3500.00
I004 | Kwame Asante | Intern | GHS 1200.00
Total payroll: GHS 12700.00
Default bonus for Akosua Owusu: GHS 450.00
15% bonus for Akosua Owusu: GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Sam sold GHS 30000.00
Kwame Asante is on a fixed amount
```

### In your README

**Compile-time polymorphism** is method overloading: `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)` in `Payroll`. The compiler picks one from the arguments.

**Run-time polymorphism** is method overriding: the subclasses override `calculatePay()` and `getRole()`. The calls in `toString()` and `totalPayroll()` run the version that belongs to the actual object.

Each employee prints the correct role although the array type is `Employee[]` because Java uses dynamic method dispatch. The array type decides which methods may be called, but the object's real class decides which version runs.

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lectures start on Monday. (cost GHS 0.05)
SMS to 0209876543: Reminder: registration closes ... (cost GHS 0.10)
Email to student@st.ug.edu.gh: Your exam timetable has been p... (cost GHS 0.00)
FAILED: invalid Email recipient: student.ug.edu.gh
Push to tok_a1b2c3d4e5: New grade posted. (cost GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 08:00
```

### In your README

I added `Notification n = new Notification("x", "y");` to `main`, compiled, then removed it:

```
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("x", "y");
                         ^
1 error
```

`Notification` is abstract. Its methods `getChannel()`, `isValidRecipient()` and `getCost()` have no body, so Java does not allow an object of the class itself. Only concrete subclasses can be created.

`Notification` is an abstract class because all notifications share state (`recipient`, `message`), a constructor and the finished `send()` method. `Schedulable` is an interface because it only describes an ability that some notifications have. SMS and email can be scheduled but push cannot, and a class can implement an interface while still extending `Notification`.

## Use of AI tools

I used Claude, an AI tool made by Anthropic. It wrote the Java code, the test programs and the draft of this README, and it ran the programs to get the output and compiler errors shown above.
