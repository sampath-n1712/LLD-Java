package CreationalPattern.Factory2.service;

import CreationalPattern.Factory2.service.Impl.Push;

public class PushFactory {
    public static Notification getMsg(){
        return new Push();
    }
}
