package CreationalPattern.Factory2.service;

import CreationalPattern.Factory2.service.Impl.Email;
import CreationalPattern.Factory2.service.Impl.Push;
import CreationalPattern.Factory2.service.Impl.SMS;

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
