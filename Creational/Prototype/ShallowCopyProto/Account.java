package Creational.Prototype.ShallowCopyProto;

public class Account implements Cloneable{
    private String accountType;
    private String name;
    private String branchName;
    private String phone;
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
    public void display(){
        System.out.println(this.accountType +"|"+this.branchName+"|"+this.name);
    }
}