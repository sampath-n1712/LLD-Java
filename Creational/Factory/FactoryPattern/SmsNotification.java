package Creational.Factory.FactoryPattern;

public class SmsNotification implements Notification{
    @Override 
    public void send(){
        System.out.println("Sent sms.");
    }
}