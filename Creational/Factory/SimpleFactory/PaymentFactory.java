public class PaymentFactory {
    public static Payment getPayment(String type){
        if(type==null){
            throw new IllegalArgumentException("Null type.");
        }
        switch(type.toUpperCase()){
            case "UPI": return new Upipayment();
            case "CARD": return new CardPayment();
            case "PAYPAL": return new PaypalPayment();
            default: throw new IllegalArgumentException("Unsupported Payment type.");
        }
    }
}
