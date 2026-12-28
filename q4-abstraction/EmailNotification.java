// Ofei Sally Asor Nana Yaa - 22438791
// Question 4 - Abstraction


public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending Email to " + getRecipient());
        System.out.println("Message: " + getMessage());
    }

    @Override
    public void schedule(String dateTime) {
        System.out.println("Email scheduled for " + dateTime);
    }
}

