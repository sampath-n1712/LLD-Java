public class Main {
    public static void main(String[] args){
        PaymentService paymentService = new PaymentService();
        paymentService.pay("upi");
        paymentService.pay("card");
        paymentService.pay("paypal");
    }
}
