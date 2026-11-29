package Creational.Factory.AbstractFactory;

import Creational.Factory.AbstractFactory.Factory.Implementation.MacFactory;
import Creational.Factory.AbstractFactory.Factory.Implementation.WindowsFactory;
import Creational.Factory.AbstractFactory.Factory.Interface.IFactory;


public class Main {

    public static void main(String[] args) {
        IFactory factory = new MacFactory();

        Application app = new Application(factory);
        app.render();
    }
}
