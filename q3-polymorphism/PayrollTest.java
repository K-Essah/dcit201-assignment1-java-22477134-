//Kwabena Apea Essah - 22477134
//Q3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];

        staff[0] = new Employee("Yaw Frimpong", "EMP001", 1500);
        staff[1] = new HourlyEmployee("Kofi Adjei", "EMP002", 0, 25, 175);
        staff[2] = new CommissionEmployee("Kweku Bonsam", "EMP003", 2000, 12000, 0.1);
        staff[3] = new Intern("Oliver Twist", "EMP004");

        //Staff list
        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println("");

        //Total payroll
        System.out.println("Total: GHS " + Payroll.totalPayroll(staff));
        System.out.println("");

        //Bonuses
        System.out.println("Default 10% bonus: GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("Custom 15% bonus: GHS " + Payroll.calculateBonus(staff[0], 15));
        System.out.println("");

        //Desccribe for employees
        for (Employee e : staff){
            System.out.println(Payroll.decribe(e));
        }
        

    }
}