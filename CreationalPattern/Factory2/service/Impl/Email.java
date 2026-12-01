package CreationalPattern.Factory2.service.Impl;

import CreationalPattern.Factory2.service.Notification;

public class Email implements Notification {
    @Override
    public String sendMsg(String msg){
        return("Email: "+msg);
    }
}
