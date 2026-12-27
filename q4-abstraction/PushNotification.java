//Kwabena Apea Essah - 22477134
//Q4

public class PushNotification extends Notification{
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public double getCost() {
        return 0.00;
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient().startsWith("tok_") && getRecipient().length() >= 12){
            return true;
        } else {
            return false;
        }
    }

}
