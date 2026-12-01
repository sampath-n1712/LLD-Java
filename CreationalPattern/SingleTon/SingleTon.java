package CreationalPattern.SingleTon;

public class SingleTon {
    private static final SingleTon Instance = new SingleTon();

    private SingleTon(){
    }

    public static SingleTon getInstance(){
        return Instance;
    }
}
