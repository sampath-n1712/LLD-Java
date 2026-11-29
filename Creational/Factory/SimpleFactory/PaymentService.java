public class PaymentService {
    public void pay(String type){
        Payment payment = PaymentFactory.getPayment(type);
        payment.pay();
    }
}
