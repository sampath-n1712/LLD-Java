package Creational.Prototype.DeepCopyProto;

public class Main {
    public static void main(String[] args){
        Account accountPrototype = new Account("Savings","Joe","Bengaluru","12345678901");

        Account account1 = accountPrototype.clone();
        account1.setName("Trump");
        account1.credit(100);
        account1.credit(200);

        Account account2 = accountPrototype.clone();
        account2.setPhone("389462389");
        account2.credit(80);
        account2.credit(120);

        account1.display();
        account1.displayTransactions();

        account2.display();
        account2.displayTransactions();
    }
}
