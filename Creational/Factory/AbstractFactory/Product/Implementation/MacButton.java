package Creational.Factory.AbstractFactory.Product.Implementation;
import Creational.Factory.AbstractFactory.Product.Interface.IButton;

public class MacButton implements IButton{
    @Override 
    public void render(){
        System.out.println("Mac button rendered");
    }
}
