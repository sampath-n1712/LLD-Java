package Creational.Factory.AbstractFactory.Factory.Interface;

import Creational.Factory.AbstractFactory.Product.Interface.IButton;
import Creational.Factory.AbstractFactory.Product.Interface.ICheckbox;

public interface IFactory {
    IButton createButton();
    ICheckbox createCheckbox();
}
