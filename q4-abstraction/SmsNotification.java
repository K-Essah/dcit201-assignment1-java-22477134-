//Kwabena Apea Essah - 22477134
//Q4

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient().length() == 10 && getRecipient().startsWith("0")) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public double getCost() {
        double block = getMessage().length() / 160.0;
        int roundup = (int) Math.ceil(block);
        return roundup * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Channel: " + getChannel() + " | Recipient: " + getRecipient() + " | Date and time: " + dateTime;
        
    }
    
}