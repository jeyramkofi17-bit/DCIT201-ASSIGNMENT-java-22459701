# DCIT201-ASSIGNMENT-java-22459701
### for my assignment 1 in java.
### GEK-ADADZI JEFF EYRAM KOFI 22459701
### https://github.com/jeyramkofi17-bit/DCIT201-ASSIGNMENT-java-22459701.git


Transfer Failure Scenario: If the sender's withdrawal is successful but the receiver's deposit fails, the sender's balance will have already been deducted. The current implementation does not provide a rollback mechanism to reverse the deduction. In a real-world mobile money system, transaction atomicity would be necessary to ensure that either both operations succeed or neither takes effect.



//OUTPUT FOR QUESTION1-ENCAPSULATION
DEPOSIT SUCCESSFUL. NEW BALANCE: 1000.0
INVALID DEPOSIT AMOUNT.
INVALID PIN.
WITHDRAWAL SUCCESSFUL. NEW BALANCE: 700.0
WITHDRAWAL SUCCESSFUL. NEW BALANCE: 500.0
DEPOSIT SUCCESSFUL. NEW BALANCE: 200.0
TRANSACTION WAS SUCCESSFUL
INSUFFICIENT BALANCE.
DEPOSIT SUCCESSFUL. NEW BALANCE: 5500.0
DAILY LIMIT EXCEEDED.
PIN CHANGE SUCCESSFUL.
WITHDRAWAL SUCCESSFUL. NEW BALANCE: 5400.0
INVALID OLD PIN.
INVALID PIN.
MoMoWallet not found.
CANNOT TRANSFER TO THE SAME WALLET.
NEW PIN MUST BE A 4-DIGIT NUMBER.
INVALID DEPOSIT AMOUNT.
INVALID WITHDRAWAL AMOUNT.
INVALID WITHDRAWAL AMOUNT.
Invalid pin: PIN must be a 4-digit number.
Invalid phone number: Phone number must be 10-digit number starting with 0.
John Doe (024****567): GHS 5400.00
Jane Smith (024****321): GHS 200.00
Wallet1 Owner: John Doe
Wallet1 Balance: 5400.0
Wallet2 Owner: Jane Smith
Wallet2 Balance: 200.0
Wallet1 Phone Number: 0241234567
Wallet2 Phone Number: 0247654321
Wallet1 Transaction Count: 5
Wallet2 Transaction Count: 1
Wallet1 Masked Phone Number: 024****567
Wallet2 Masked Phone Number: 024****321
//COMMAND TO RUN THE CODE.
javac MoMoWallet.java MoMoWalletTest.java
java MoMoWalletTest

//OUTPUT FOR QUETIONS 2(INHERITANCE)

Reg: GN-2276-25 | Capacity: 4 | A/C: true
Fare for 20km: 42.0

Reg: GE-1113-24 | Capacity: 15 | Route: Kasoa - Madina
Fare for 20km: 19.0

Reg: GW-1256-24 | Capacity: 50 | Company: STC TRANSPORT
Fare for 20km: 40.0

Reg: GX-7890-24 | Capacity: 40 | Company: VVIP TRANSPORT | Wifi: true
Fare for 20km: 67.5

Reg: GN-1456-26 | Capacity: 4 | A/C: false
Fare for 20km: 34.0
// THE CODE NEEDED TO RUN IN TERMINAL.
javac Vehicle.java Trotro.java Taxi.java intercityBus.java VipBus.java Vehicletest.java
java VehicleTest

//OUTPUT FOR QUESTION 3
===== EMPLOYEE DETAILS =====
Employee Name: Joshua Konatey, Staff ID: 232432-75, Monthly Salary: 17345.0, Role: Salaried
Employee Name: Ivy Nana Yaa Acheampong, Staff ID: 223445-06, Monthly Salary: 12820.0, Role: Hourly
Employee Name: Johnson Jonathan Damba, Staff ID: 234443-i43, Monthly Salary: 1200.0, Role: Intern
Employee Name: Dr. Francis S.M duBois, Staff ID: 232323-56, Monthly Salary: 5515.2, Role: Commission

===== TOTAL PAYROLL =====
Total Payroll: GHS 36880.2

===== BONUS TESTS =====
Default 10% bonus: GHS 1734.5
15% bonus: GHS 2601.75

===== EMPLOYEE DESCRIPTIONS =====
Joshua Konatey is on a fixed amount.
Hourly employee worked 267.0 hours.
Johnson Jonathan Damba is on a fixed amount.
Commission employee's total sales: GHS256.0
// CODE TO RUN IT 
javac*.java
java Payrolltest



//output for question 4
 === SENDING NOTIFICATIONS ===
Channel: SMS, Recipient: 0241234567, Message: Your examination results are n..., Cost: GHS 0.05
Channel: Email, Recipient: student@gmail.com, Message: Please check your university e..., Cost: GHS 0.0
Channel: Push Notification, Recipient: tok_123456789, Message: You have received a new announ..., Cost: GHS 0.0
Total Cost: GHS 0.05

=== SCHEDULING NOTIFICATIONS ===
SMS scheduled for 2026-12-27 08:00
Email scheduled for 2026-12-27 08:00

### QUESTION 1.
## Encapsulation and Data Protection

### Why there is no setBalance()
There is no setBalance() method because the balance should not be changed directly from outside the class. It should only be modified through controlled methods such as deposit(), withdraw() and transfer(). This ensures that the wallet's rules, including transaction limits and valid amounts, are enforced.

### Why there is no getPin()
There is no getPin() method because the PIN is confidential information. Providing a getter would expose the user's PIN to other parts of the program, creating a security risk.

### What could go wrong if balance were public?
If the balance were public, any part of the program could modify it directly without following the wallet's rules. For example, someone could set the balance to a negative amount or increase it without making a deposit. This would compromise the security and reliability of the wallet.

Encapsulation protects sensitive data and ensures that changes are made through approved methods.

#### QUESTION 2
                  Vehicle
                 /   |    \
                /    |     \
            Trotro  Taxi  IntercityBus
                              |
                              |
                           VipBus
    Trotro, taxi anf IntercityBus extends Vehicle, and VipBus extends IntercityBus
    The error occurs because getRegistrationNumber() was declared final in the Vehicle class.
### 
Taxi.java:18: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error
In Java, a final method cannot be overridden by a subclass.

The purpose is to ensure that all subclasses inherit the original implementation of getRegistrationNumber() without changing its behaviour.

Therefore, Taxi can use the inherited method, but cannot provide its own implementation.


## Compile-Time and Run-Time Polymorphism

### 1. Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through **method overloading**, where multiple methods have the same name but different parameter lists.

In this assignment, it is demonstrated wherever methods or constructors with the same name accept different parameters. The compiler determines which version to use based on the arguments supplied.

### 2. Run-Time Polymorphism

Run-time polymorphism is demonstrated through **method overriding** in the employee subclasses, such as HourlyEmployee, CommissionEmployee and Intern.

Each subclass provides its own implementation of methods inherited from the Employee parent class.

### 3. Why Each Employee Prints the Correct Role Even Though the Array Type Is Employee[]

The array is declared as Employee[],but it can store objects of subclasses that inherit from Employee.

When the program loops through the array and calls an overridden method, Java determines which implementation to execute based on the actual object type at run time, not just the array's declared type.

For example:
- An HourlyEmployee object uses the HourlyEmployee implementation.
- A CommissionEmployee object uses the CommissionEmployee implementation.
- An Intern object uses the Intern implementation.

This behaviour is called **dynamic method dispatch**.

Therefore, even though all objects are stored in an Employee[] array, each employee displays the correct role because Java executes the overridden method belonging to the actual object.

## Abstract Classes and Interfaces

### 1. Attempting to Instantiate Notification

**Code tested:**

Notification test = new Notification("0241234567", "Test message");


**Compiler error:**
NotificationTest.java:22: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Test message");
                            ^
1 error


**Explanation:**

An abstract class cannot be instantiated directly. Notification contains abstract methods that must be implemented by its subclasses. Therefore, objects must be created using concrete subclasses such as SmsNotification, EmailNotification and PushNotification.

### 2. Why Notification Is an Abstract Class

Notification is an abstract class because SMS, Email and Push notifications share common fields and behaviours. It provides the recipient and message fields, getters, and the final send() method, while requiring subclasses to implement their own channel, validation and cost methods.

### 3. Why Schedulable Is an Interface

Schedulable is an interface because it represents a capability. It declares the schedule(String dateTime) method.

SmsNotification and EmailNotification implement it because they support scheduling. PushNotification does not.

### 4. Difference

- **Notification:** Defines what a notification is.
- **Schedulable:** Defines what a notification can do.
###     THE USE OF AI.
The instruction from the word description was given to an AI chatbot to seek clearer and deeper understand. The Chatbot was told not to directly give the answers of the question to me but to guide my decision making towards achieving what the questions demanded, the chat bot took the role of a senior developer and I a junior and if I didn't understand the way to solve the question I was open to ask for a more simpler explanation to the concept being tested in the question. A higher percentage of the work was done by me, and small percentage was only assisted by the AI chat bot.
