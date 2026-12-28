// Ofei Sally Asor Nana Yaa - 22438791
// Question 4 - Abstraction


public abstract class Notification {
    private String recipient;
    private String message;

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

    public abstract void send();

    public String getDetails() {
        return "Recipient: " + recipient + " | Message: " + message;
    }
}
