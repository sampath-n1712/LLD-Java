package CreationalPattern.Factory.service;

import CreationalPattern.Factory.service.Impl.Email;
import CreationalPattern.Factory.service.Impl.Push;
import CreationalPattern.Factory.service.Impl.SMS;

public class FactoryMsg {
    public static Notification getMsg(String mode){
        if(mode.equalsIgnoreCase("Email")){
            return new Email();
        } else if (mode.equalsIgnoreCase("SMS")) {
            return new SMS();
        } else if (mode.equalsIgnoreCase("Push")) {
            return new Push();
        }
        else{
            throw new IllegalArgumentException("Give correct");
        }
    }
}
