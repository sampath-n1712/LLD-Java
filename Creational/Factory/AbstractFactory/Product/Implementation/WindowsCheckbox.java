package Creational.Factory.AbstractFactory.Product.Implementation;

import Creational.Factory.AbstractFactory.Product.Interface.ICheckbox;

public class WindowsCheckbox implements ICheckbox{
    @Override 
    public void render(){
        System.out.println("Windows checkbox rendered");
    }
}
