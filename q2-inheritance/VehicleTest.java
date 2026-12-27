//Kwabena Apea Essah - 22477134
//Q2

public class VehicleTest {
    public static void main(String [] args) {
        Vehicle[] vehicle = new Vehicle[4];
        vehicle[0] = new Trotro("GR-1001", 12, 3, "Stone highway");
        vehicle[1] = new Taxi("GR-1002", 6, false);
        vehicle[2] = new IntercityBus("GR-1003", 20, 10, "MTN");
        vehicle[3] = new VipBus("Gr-1004", 20, 15, "STS", true);


        for(Vehicle v : vehicle) {
            System.out.println(v.getDetails());
            System.out.println("Fare(20km): " + v.calculateFare(20));
        }
    }
}