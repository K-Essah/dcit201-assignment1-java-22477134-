//Kwabena Apea Essah - 22477134
//Q4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        //Valid notifications
        service.add(new SmsNotification("0245681549", "Hello friend"));
        service.add(new EmailNotification("kofiadjei@gmail.com", "I am available today"));
        service.add(new PushNotification("tok_123456", "New update available"));

        //Invalid recipient
        service.add(new EmailNotification("dsfbwiafb", "taking a walk"));

        //SMS longer than 160
        String longSmsBody = "A".repeat(200);
        service.add(new SmsNotification("0554123857", longSmsBody));

        double totalCost = service.sendAll();
        System.out.println("Total valid cost : GHS " + totalCost);

        service.scheduleAll("28/12/2026 08:30");

    }
    
}