class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Q04_NotificationMethodOverriding {
    static void notifyUser(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {
        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();
        Notification n3 = new PushNotification();

        notifyUser(n1, "Meeting at 10 AM");
        notifyUser(n2, "Your OTP is 4567");
        notifyUser(n3, "You have a new message");

        System.out.println("\\nChanging String parameter to Object does not override the method.");
        System.out.println("It creates an overloaded method because the parameter list differs.");
        System.out.println("@Override makes the compiler verify that a valid override exists.");
    }
}
