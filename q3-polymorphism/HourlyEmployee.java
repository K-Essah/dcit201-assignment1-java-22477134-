//Kwabena Apea Essah - 22477134
//Q3

public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double monthlySalary, double hourlyRate, double hoursWorked) {
        super(name, staffId, monthlySalary);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculatePay() {
        

        if (hoursWorked > 160) {
            return hourlyRate * 160 + (1.5 * (hoursWorked - 160) * hourlyRate);
        } else{
            return hourlyRate * hoursWorked;
        }
        
        
    }

    @Override 
    public String getRole() {
        return "Hourly";
    }


}