//Kwabena Apea Essah - 22477134
//Q3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee emp : staff) {
            total += emp.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String decribe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " (Hourly): worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " (Commission): sold " + c.getSales() + " total";
        } else {
            return e.getName() + " (" + e.getRole() + "): fixed monthly pay of " + e.calculatePay();
        }
    }
}