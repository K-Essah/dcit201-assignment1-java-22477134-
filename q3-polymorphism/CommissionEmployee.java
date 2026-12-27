//Kwabena Apea Essah - 22477134
//Q3

public class CommissionEmployee extends Employee {
    private double sales;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double monthlySalary, double sales, double commissionRate) {
        super(name, staffId, monthlySalary);
        this.sales = sales;
        this.commissionRate = commissionRate;

    }

    public double getSales() {
        return sales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + sales * commissionRate;
    }

    @Override 
    public String getRole() {
        return "Commission";
    }
}