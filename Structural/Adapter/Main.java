package Structural.Adapter;

public class Main{
    public static void main(String[] args){
        LegacyPaymentGateway gateway = new LegacyPaymentGateway();
        PaymentAdapter adapter = new PaymentAdapter(gateway);
        CheckoutService service = new CheckoutService(adapter);
        service.pay(100);
    }
}