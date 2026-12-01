package Creational.Prototype.DeepCopyProto;

import java.util.ArrayList;
import java.util.Collections;

public class Account implements Cloneable{
    private String accountType;
    private String name;
    private String branchName;
    private String phone;
    private ArrayList<Integer> credit = new ArrayList<>(Collections.nCopies(3, 0));

    public Account(String accountType, String name, String branchName, String phone){
        this.accountType = accountType;
        this.name = name;
        this.branchName = branchName;
        this.phone = phone;
    }
    @Override 
    public Account clone(){
        try {
            Account account = (Account) super.clone();
            account.credit=new ArrayList<>(this.credit);
            return account;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public String getPhone(){
        return this.phone;
    }
    public void credit(int i){
        this.credit.add(i);
    }
    public void displayTransactions(){
        for (int ele : this.credit) {
            System.out.println(ele);
        }
        System.out.println("\n");
    }
    public void display(){
        System.out.println(this.accountType +"|"+this.branchName+"|"+this.name);
    }
}