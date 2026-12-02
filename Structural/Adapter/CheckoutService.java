package Structural.Adapter;

public class CheckoutService{
    private final PaymentProcessor paymentProcessor;
    public CheckoutService(PaymentProcessor paymentProcessor){
        this.paymentProcessor = paymentProcessor;
    }
    public void pay(int amount){
        paymentProcessor.pay(amount);
    }
}