package Creational.Factory.FactoryPattern;

public class SmsFactory extends NotificationFactory{
    @Override
    public Notification createNotifcation(){
        return new SmsNotification();
    }
}
