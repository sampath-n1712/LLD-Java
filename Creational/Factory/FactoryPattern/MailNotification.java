package Creational.Factory.FactoryPattern;

public class MailNotification implements Notification {
    @Override 
    public void send(){
        System.out.println("Sent mail.");
    }
}
