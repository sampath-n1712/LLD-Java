package CreationalPattern.Factory2;

import CreationalPattern.Factory2.service.EmailFactory;
import CreationalPattern.Factory2.service.Notification;

public class Main {
    public static void main(String[] args){
        Notification email = EmailFactory.getMsg();

        System.out.println(email.sendMsg("hi"));
    }
}
