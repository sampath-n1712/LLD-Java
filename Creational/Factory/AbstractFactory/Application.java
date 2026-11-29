package Creational.Factory.AbstractFactory;

import Creational.Factory.AbstractFactory.Factory.Interface.IFactory;
import Creational.Factory.AbstractFactory.Product.Interface.IButton;
import Creational.Factory.AbstractFactory.Product.Interface.ICheckbox;

public class Application {

    private final IButton button;
    private final ICheckbox checkbox;

    public Application(IFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void render() {
        button.render();
        checkbox.render();
    }
}