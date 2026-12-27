# dcit201-assignment1-java-22477134-

Name: Kwabena Apea Essah
ID: 22477134

Public repository: https://github.com/K-Essah/dcit201-assignment1-java-22477134-

To run each code, open the folder containing the files in the terminal, and type java "testfilename.java". Use the test file's name in place of "testfilename"


Question Outputs
Q1:
true
false
false
true
true
false
false
true
invalid phone number
Yaw Frimpong (024****572): GHS 450.00
Kofi Adjei (055****158): GHS 50.00

=====================================================

Q2:
Reg: GR-1001 | Capacity: 12 | Route: Stone highway
Fare(20km): 19.0
Reg: GR-1002 | Capacity: 4 | A/C condition: false
Fare(20km): 36.0
Reg: GR-1003 | Capacity: 20 | Company: MTN
Fare(20km): 40.0
Reg: Gr-1004 | Capacity: 20 | Company: STS | Wifi Status: true
Fare(20km): 67.5

=====================================================

Q3:
Staff ID: EMP001 | Name: Yaw Frimpong | Role: Salaried | Pay: 1500.0
Staff ID: EMP002 | Name: Kofi Adjei | Role: Hourly | Pay: 4562.5
Staff ID: EMP003 | Name: Kweku Bonsam | Role: Commission | Pay: 3200.0
Staff ID: EMP004 | Name: Oliver Twist | Role: Intern | Pay: 1200.0

Total: GHS 10462.5

Default 10% bonus: GHS 150.0
Custom 15% bonus: GHS 225.0

Yaw Frimpong (Salaried): fixed monthly pay of 1500.0
Kofi Adjei (Hourly): worked 175.0 hours
Kweku Bonsam (Commission): sold 12000.0 total
Oliver Twist (Intern): fixed monthly pay of 1200.0

=====================================================

Q4:
Channel: SMS | Recipient: 0245681549 | Message: Hello friend | Cost: 0.05
Channel: Email | Recipient: kofiadjei@gmail.com | Message: I am available today | Cost: 0.0
Invalid Recipient
Invalid Recipient
Channel: SMS | Recipient: 0554123857 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: 0.1
Total valid cost : GHS 0.15000000000000002
Channel: SMS | Recipient: 0245681549 | Date and time: 28/12/2026 08:30
Channel: Email | Recipient: kofiadjei@gmail.com | Date and time: 28/12/2026 08:30
Channel: Email | Recipient: dsfbwiafb | Date and time: 28/12/2026 08:30
Channel: SMS | Recipient: 0554123857 | Date and time: 28/12/2026 08:30

=====================================================

Answers

Q1.
There is no setBalance() because if there was, users would be able to change the value of their balance with ease. Also, if there was a getPin() method, users would be able to retrieve the PINs of any other user without restrictions.


Q2.
        Vehicle
        /   |    \
   Trotro  Taxi   Intercity bus
                    \
	        	    VipBus


Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
Taxi.java:25: error: registrationNumber has private access in Vehicle
        return registrationNumber;
               ^
2 errors

For error 1, getRegistrationNumber() cannot be overridden because it is a final field in the vehicle class, meaning it cannot be changed.
For error 2, registrationNumber cannot directly be accessed from the Taxi class because it is a private field in the vehicle class. 


Q3.
Compile-time polymorphism:
- "Payroll.calculateBonus(Employee e)" and "Payroll.calculateBonus(Employee e, double percent)"

Run-time polymorphism:
- "Employee[] staff" in PayrollTest

Why each employee prints the correct role
Even though every element of staff is stored with a static type Employee, each object is instantiated as a concrete subclass. When system.out.println(e) calls Employee.toString(), the getRole() and calculatePay() are dynamically the subclass overrides, while Intern inherits calculatePay() from Employee using the 1200 stipend passed to super(...)


Q4.
notificationtest.java:22: error: Notification is abstract; cannot be instantiated


An abstract class can hold shared states, a constructor, concrete templates and abstract hooks, so the JVM cannot let callers construct a bare "Notification" without concrete rules


AI usage
Q1:
Explaining the concept of throwing IllegalArguementException
Explaining string comparison for PIN validation
Properly understanding the transfer method
For masked phonenumber assistance

Q2.
No AI usage

Q3.
Explaining instanceof
Help with the readme question on Employee[]

Q4.
Help implement Math.ceil
For help at the EmailNotification isValidRecepient block
To help generate string for an sms longer than 160 words 

