public interface Payment{
    void pay();
}

class Upipayment implements Payment{
    @Override 
    public void pay(){
        System.out.println("UPI Payment done");
    }
}

class CardPayment implements Payment{
    @Override 
    public void pay(){
        System.out.println("Card Payment done");
    }
}

class PaypalPayment implements Payment{
    @Override 
    public void pay(){
        System.out.println("Paypal Payment done");
    }
}