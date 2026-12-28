// Ofei Sally Asor Nana Yaa - 22438791
// Question 4 - Abstraction


import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications = new ArrayList<>();

    public void addNotification(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public void sendAll() {
        for (Notification notification : notifications) {
            notification.send();
            System.out.println("-----------------------");
        }
    }

    public void scheduleNotification(Notification notification, String dateTime) {
        if (notification instanceof Schedulable schedulable) {
            schedulable.schedule(dateTime);
        } else {
            System.out.println("This notification cannot be scheduled.");
        }
    }
}

