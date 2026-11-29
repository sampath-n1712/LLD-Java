package Creational.Factory.AbstractFactory.Product.Implementation;

import Creational.Factory.AbstractFactory.Product.Interface.IButton;

public class WindowsButton implements IButton{
    @Override 
    public void render(){
        System.out.println("Windows button rendered");
    }
}
