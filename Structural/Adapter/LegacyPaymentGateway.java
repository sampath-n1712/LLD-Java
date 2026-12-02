package Structural.Adapter;

public class LegacyPaymentGateway{
    public void makePayment(String amount){
        System.out.println("Amount paid " + amount);
    }
}