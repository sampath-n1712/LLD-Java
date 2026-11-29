package Creational.Factory.AbstractFactory.Factory.Implementation;

import Creational.Factory.AbstractFactory.Factory.Interface.IFactory;
import Creational.Factory.AbstractFactory.Product.Implementation.WindowsButton;
import Creational.Factory.AbstractFactory.Product.Implementation.WindowsCheckbox;
import Creational.Factory.AbstractFactory.Product.Interface.IButton;
import Creational.Factory.AbstractFactory.Product.Interface.ICheckbox;

public class WindowsFactory implements IFactory {
    @Override 
    public IButton createButton(){
        return new WindowsButton();
    }
    @Override 
    public ICheckbox createCheckbox(){
        return new WindowsCheckbox();
    }
}
