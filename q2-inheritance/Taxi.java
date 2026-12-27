//Kwabena Apea Essah - 22477134
//Q2

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        if (airConditioned == true) {
            return super.calculateFare(km) * 1.2;
        } else {
            return super.calculateFare(km);
        }
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C condition: " + airConditioned;
    }
}