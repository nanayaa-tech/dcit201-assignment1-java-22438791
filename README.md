Ofei Sally Asor Nana Yaa - 22438791
Link to public repository:https://github.com/nanayaa-tech/dcit201-assignment1-java-22438791.git

*Question 1 - Encapsulation (Mobile Money Wallet)*

How To Run Mobile Money Wallet
Right click in the file 'WallletTest.java', and then click "Run 'WalletTest.main()' " .
Click on the green triangle beside the code: "public static void main(String[] args) {}" to run.


Output
DEPOSIT TESTS
Deposit GHS 2500: true
Deposit GHS 0: false
Deposit GHS -600: false
Clara's balance: GHS 2500.0

WITHDRAWAL TESTS
Withdraw GHS 600 with correct PIN: true
Withdraw with incorrect PIN: false
Withdraw GHS 4000: false
Withdraw GHS 6000: false
Clara's remaining balance: GHS 1900.0

TRANSFER TESTS
Transfer GHS 400 to Ryan: true
Transfer with incorrect PIN: false
Transfer to own wallet: false
Clara's balance: GHS 1500.0
Ryan's balance: GHS 400.0

PIN CHANGE TESTS
Change PIN from 7635 to 9141: true
Change PIN using incorrect old PIN: false
Change PIN to an invalid PIN: false
Withdraw GHS 150 using new PIN: true

INVALID PHONE NUMBER TEST
Invalid phone number rejected: Invalid phone number

FINAL WALLET INFORMATION
Clara Agyemang (020****591): GHS 1350.00
Ryan Nelson (056****542): GHS 400.00
Clara's transactions: 4
Ryan's transactions: 1

DAILY WITHDRAWAL LIMIT TEST
Withdraw GHS 4500: true
Withdraw another GHS 1000: false
Remaining balance: GHS 1500.0

Process finished with exit code 0

Why are setBalance() and getPin() not provided?
A setBalance() method is not provided because it would allow other classes to change the wallet balance directly, which could lead to unauthorized or incorrect balance modifications.

A getPin() method is not provided because exposing the PIN would create a security risk. The PIN should remain private to protect the wallet owner's account.

What could happen if balance were public?

If the balance field were public, other classes could modify it directly without following the wallet's rules. For example, someone could increase the balance without making a deposit or set it to a negative value.

Keeping the balance private ensures that all changes happen through controlled methods.

Testing
The WalletTest class tests successful and unsuccessful deposits, withdrawals, transfers, PIN changes, invalid phone numbers, and the daily withdrawal limit.



*Question 2 - Inheritance (Transport Fares)*

How To Run Transport Fares
Right click in the file "VehicleTest.java", click "Run 'VehicleTest.main()' "

Output
TRANSPORT FARE REPORT
=====================
Reg: GA-3345-26 | Capacity: 15 | Route: Madina - Tema
Fare for 20 km: GHS 21.00
---------------------
Reg: GS-5417-25 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
---------------------
Reg: AS-1995-25 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
---------------------
Reg: BA-2546-25 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Available
Fare for 20 km: GHS 90.00
---------------------

Process finished with exit code 0


Class Hierarchy
          Vehicle
        /    |   \
    Trotro  Taxi  IntercityBus
                    |
                    VipBus

Compiler Error:
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final

Explanation:
The `getRegistrationNumber()` method in `Vehicle` is declared using the `final` keyword.

When I attempted to override this method (getregistrationNumber()) in `Taxi`, the compiler produced an error because a final method cannot be overridden by a subclass.



*Question 3 - Polymorphism (Staff Payroll)*

How To Run Staff Payroll
Right click inside the 'PayrollTest.java' file, then click on "Run 'PayrollTest.main()'"

Output
EMPLOYEE PAYROLL REPORT
=======================
Staff ID: EMP001 | Name: Benjamin Crownson | Role: Salaried | Pay: GHS 5000.00
Benjamin Crownson is a salaried employee.
Default Bonus: GHS 500.00
-----------------------
Staff ID: EMP002 | Name: Miranda Johnson | Role: Hourly | Pay: GHS 4750.00
Miranda Johnson worked 180.0 hours.
Default Bonus: GHS 475.00
-----------------------
Staff ID: EMP003 | Name: Liya Asamoah | Role: Commission | Pay: GHS 3000.00
Liya Asamoah made sales worth GHS 10000.00.
Default Bonus: GHS 300.00
-----------------------
Staff ID: EMP004 | Name: Kyle Afrani | Role: Intern | Pay: GHS 1200.00
Kyle Afrani receives a fixed monthly stipend.
Default Bonus: GHS 120.00
-----------------------
Custom Bonus (15%) for Benjamin: GHS 750.00

Total Payroll: GHS 13950.00

Process finished with exit code 0

Method Overloading demonstrates compile-time.
The calculateBonus() method in the Payroll class is overloaded.
One version accepts an Employee object and calculates a default bonus of 10%.
And the other version accepts an Employee object and a percentage, allowing a custom bonus to be calculated.

Method Overriding demonstrates run-time.
HourlyEmployee and CommissionEmployee override calculatePay() to provide their own payment calculations.
The subclasses also override getRole() to identify their employee types.
Intern overrides getRole() but inherits the calculatePay() method from Employee.

### Why Each Employee Prints the Correct Role

Although the employee array is declared as Employee[], it can store objects of different subclasses because they inherit from the Employee class.

When the getRole() method is called, Java uses runtime polymorphism (dynamic method dispatch) to execute the overridden method belonging to the actual object.

For example, an HourlyEmployee object returns "Hourly", a CommissionEmployee object returns "Commission", and an Intern object returns "Intern".

Therefore, each employee displays the correct role even though all the objects are stored in an Employee[] array. This demonstrates runtime polymorphism.




Question 4 - Abstraction (Student Notification Service)

How To Run Student Notification Service
Right click inside the '' file, and then click on " Run 'NotificationTest.main()' "

Output
NOTIFICATION REPORT
===================
Sending SMS to 0549845221
Message: Your MoMo transaction was successful.
-----------------------
Sending Email to student@example.com
Message: Your assignment has been submitted.
-----------------------
Sending Push Notification to Pinky34
Message: You have a new notification.
-----------------------
SCHEDULING REPORT
=================
SMS scheduled for 20 December 2026 at 10:00 PM
Email scheduled for 29 November 2026 at 2:00 AM
This notification cannot be scheduled.

Process finished with exit code 0

Compiler error:
Notification is abstract; cannot be instantiated

Explanation:
The Notification class is declared as an abstract class. When I attempted to create an object using new Notification(), the compiler produced an error stating that Notification is abstract and cannot be instantiated.
This happens because an abstract class cannot be used to create objects directly. It serves as a blueprint for its subclasses.

The Notification class contains an abstract send() method that must be implemented by its subclasses, such as SMSNotification, EmailNotification and PushNotification.
Therefore, objects should be created from the concrete subclasses instead of the abstract Notification class.

Difference between an abstract class and an interface:
An abstract class can contain instance variables, constructors, concrete methods and abstract methods while An interface defines a contract that implementing classes must follow.


Why Notification is an abstract class while Schedulable is an interface? 
Notification is an abstract class because all notification types share common properties and behaviour, such as recipient, message and getDetails(). It provides a common foundation for SMSNotification, EmailNotification and PushNotification.

Schedulable is an interface because it defines a specific behaviour that only certain notification types support. It declares the schedule() method, which must be implemented by classes that implement the interface.

SMSNotification and EmailNotification implement Schedulable because they support scheduling, while PushNotification does not.

Therefore, the abstract class provides shared data and behaviour, while the interface defines a contract for optional scheduling functionality.

I used an AI tool, ChatGPT, to help explain the codes to use and how to use them, and checked if some codes i used were correct.
