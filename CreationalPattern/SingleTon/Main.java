package CreationalPattern.SingleTon;

public class Main {
    public static void main(String[] args) {
        SingleTon a = SingleTon.getInstance();
        SingleTon b = SingleTon.getInstance();

        if (a == b) {
            System.out.println("singleton");
        }
    }
}
