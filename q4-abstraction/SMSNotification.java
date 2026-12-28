// Ofei Sally Asor Nana Yaa - 22438791
// Question 4 - Abstraction


public class SMSNotification extends Notification implements Schedulable {

    public SMSNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending SMS to " + getRecipient());
        System.out.println("Message: " + getMessage());
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("SMS scheduled for " + dateTime);
    }
}

