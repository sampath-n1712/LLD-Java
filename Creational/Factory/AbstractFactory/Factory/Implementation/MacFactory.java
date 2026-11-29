package Creational.Factory.AbstractFactory.Factory.Implementation;

import Creational.Factory.AbstractFactory.Factory.Interface.IFactory;
import Creational.Factory.AbstractFactory.Product.Implementation.MacButton;
import Creational.Factory.AbstractFactory.Product.Implementation.MacCheckbox;
import Creational.Factory.AbstractFactory.Product.Interface.IButton;
import Creational.Factory.AbstractFactory.Product.Interface.ICheckbox;

public class MacFactory implements IFactory{
    @Override 
    public IButton createButton(){
        return new MacButton();
    }
    @Override 
    public ICheckbox createCheckbox(){
        return new MacCheckbox();
    }
}
