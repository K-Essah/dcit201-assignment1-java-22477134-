//Kwabena Apea Essah - 22477134
//Q4

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public double getCost() {
        return 0.00;
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        if (recipient == null) {
            return false;
        }
        int atIndex = recipient.indexOf('@');
        int dotIndex = recipient.indexOf('.', atIndex);
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < recipient.length() - 1;

    }

    @Override
    public String schedule(String dateTime) {
        return "Channel: " + getChannel() + " | Recipient: " + getRecipient() + " | Date and time: " + dateTime;
    }
}