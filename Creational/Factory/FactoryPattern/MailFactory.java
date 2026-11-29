package Creational.Factory.FactoryPattern;

public class MailFactory extends NotificationFactory{
    @Override
    public Notification createNotifcation(){
        return new MailNotification();
    }
}
