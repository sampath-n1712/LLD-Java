package CreationalPattern.Factory2.service;

import CreationalPattern.Factory2.service.Impl.Email;

public class EmailFactory {
    public static Notification getMsg(){
        return new Email();
    }
}
