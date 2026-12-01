package CreationalPattern.Factory.service.Impl;

import CreationalPattern.Factory.service.Notification;

public class Push implements Notification {
    @Override
    public String sendMsg(String msg){
        return("Push: "+msg);
    }
}
