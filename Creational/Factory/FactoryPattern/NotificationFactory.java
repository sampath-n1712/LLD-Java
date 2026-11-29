package Creational.Factory.FactoryPattern;

public abstract class NotificationFactory {
    //The Factory method
    protected abstract Notification createNotifcation();

    public void notifyUser() {
        Notification notification = createNotifcation();
        notification.send();
    }
}
