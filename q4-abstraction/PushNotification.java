// Ofei Sally Asor Nana Yaa - 22438791
// Question 4 - Abstraction


public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending Push Notification to " + getRecipient());
        System.out.println("Message: " + getMessage());
    }
}

