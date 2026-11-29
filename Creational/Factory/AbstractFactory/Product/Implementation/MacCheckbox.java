package Creational.Factory.AbstractFactory.Product.Implementation;

import Creational.Factory.AbstractFactory.Product.Interface.ICheckbox;

public class MacCheckbox implements ICheckbox{
    @Override 
    public void render(){
        System.out.println("Mac checkbox rendered");
    }
}
