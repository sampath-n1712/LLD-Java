package CreationalPattern.Factory.service.Impl;

import CreationalPattern.Factory.service.Notification;

public class SMS implements Notification {
    @Override
    public String sendMsg(String msg){
        return("SMS: "+msg);
    }
}
