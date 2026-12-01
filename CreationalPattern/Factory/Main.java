package CreationalPattern.Factory;

import CreationalPattern.Factory.service.FactoryMsg;
import CreationalPattern.Factory.service.Notification;

public class Main {
    public static void main(String [] args){
        Notification email = FactoryMsg.getMsg("Email");

        System.out.println(email.sendMsg("hi"));
    }
}
