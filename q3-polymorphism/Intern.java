//Kwabena Apea Essah - 22477134
//Q3

public class Intern extends Employee {
    public static final double stipend = 1200.00;

    public Intern(String name, String staffId) {
        super(name, staffId, 1200.00);
    }


    @Override
    public String getRole() {
        return "Intern";
    }
}