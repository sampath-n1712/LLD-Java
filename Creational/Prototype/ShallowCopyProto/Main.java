package Creational.Prototype.ShallowCopyProto;

public class Main {
    public static void main(String[] args){
        Account accountPrototype = new Account("Savings","Joe","Bengaluru","12345678901");

        Account account1 = accountPrototype.clone();
        account1.setName("Trump");
        Account account2 = accountPrototype.clone();
        account2.setPhone("389462389");

        account1.display();
        account2.display();
    }
}
