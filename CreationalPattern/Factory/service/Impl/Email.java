package CreationalPattern.Factory.service.Impl;

import CreationalPattern.Factory.service.Notification;

public class Email implements Notification {
    @Override
    public String sendMsg(String msg){
        return("Email: "+msg);
    }
}
