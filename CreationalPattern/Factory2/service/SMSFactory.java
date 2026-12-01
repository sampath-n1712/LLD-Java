package CreationalPattern.Factory2.service;

import CreationalPattern.Factory2.service.Impl.SMS;

public class SMSFactory {
    public static Notification getMsg(){
        return new SMS();
    }
}
