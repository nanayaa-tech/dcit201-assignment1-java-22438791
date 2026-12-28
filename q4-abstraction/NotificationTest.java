// Ofei Sally Asor Nana Yaa - 22438791
// Question 4 - Abstraction


public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SMSNotification(
                "0549845221",
                "Your MoMo transaction was successful."
        );

        Notification email = new EmailNotification(
                "student@example.com",
                "Your assignment has been submitted."
        );

        Notification push = new PushNotification(
                "Pinky34",
                "You have a new notification."
        );

        service.addNotification(sms);
        service.addNotification(email);
        service.addNotification(push);

        System.out.println("NOTIFICATION REPORT");
        System.out.println("===================");

        service.sendAll();

        System.out.println("SCHEDULING REPORT");
        System.out.println("=================");

        service.scheduleNotification(
                sms, "20 December 2026 at 10:00 PM"
        );

        service.scheduleNotification(
                email, "29 November 2026 at 2:00 AM"
        );

        service.scheduleNotification(
                push, "30 December 2026 at 9:00 AM"
        );
    }
}
