//Kwabena Apea Essah - 22477134
//Q4

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (isValidRecipient() == false) {
            return "Invalid Recipient";
        }
        String body = message;
        if (body.length() > 30) {
            body = body.substring(0, 30) + "...";
        } 
        return "Channel: " + getChannel() + " | Recipient: " + recipient + " | Message: " + body + " | Cost: " + getCost();

    }
}