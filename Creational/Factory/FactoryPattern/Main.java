package Creational.Factory.FactoryPattern;

public class Main {
    public static void main(String[] args){
        NotificationFactory factory = new SmsFactory();
        factory.notifyUser();
        factory = new MailFactory();
        factory.notifyUser();
    }
}
