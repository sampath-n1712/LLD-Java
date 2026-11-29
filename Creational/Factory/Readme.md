# Factory Pattern

Imagine creating multiple objects in the client/service class.
Say multiple payment types are supported.
- credit card
- upi
- paypal
without a factory the code might look messy, say like,
```
public class PaymentService {

    public void pay(String type, double amount) {
        Payment payment;

        if (type.equals("UPI")) {
            payment = new UpiPayment();
        } else if (type.equals("CARD")) {
            payment = new CardPayment();
        } else if (type.equals("PAYPAL")) {
            payment = new PayPalPayment();
        } else {
            throw new IllegalArgumentException(
                "Invalid payment type"
            );
        }

        payment.pay(amount);
    }
}
``` 
Problem?
- Service needs to know every payment class.
- Frequent modification of the service everytime we add a payment method.
- Object creation and business logic are coupled and mixed.
- Hard to maintain and test code.

Solution? seperate object creation from object usage.

So we could solve this problem using,

## Simple Factory
PaymentService i.e. Client requests a factory and the PaymentFactory decides and creates an object.
Here the client asks for the payment and the factory handes the payment object creation.

How to achieve it? Abstract an interface instead of using multiple payment object types.
```
public interface Payment {
    void pay(double amount);
}
```
Then implement them
```
public class UpiPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " through UPI");
    }
}

public class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " through Card");
    }
}

public class PayPalPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " through PayPal");
    }
}
```
Create a Factory
```
public class PaymentFactory {

    public static Payment getPayment(String type) {

        if (type == null) {
            throw new IllegalArgumentException(
                "Payment type cannot be null"
            );
        }

        switch (type.toUpperCase()) {
            case "UPI":
                return new UpiPayment();

            case "CARD":
                return new CardPayment();

            case "PAYPAL":
                return new PayPalPayment();

            default:
                throw new IllegalArgumentException(
                    "Unsupported payment type: " + type
                );
        }
    }
}
```
Now use the factory from the client,
```
public class PaymentService {

    public void pay(String type, double amount) {
        Payment payment = PaymentFactory.getPayment(type);
        payment.pay(amount);
    }
}

public class Main {

    public static void main(String[] args) {
        PaymentService service = new PaymentService();

        service.pay("UPI", 500);
        service.pay("CARD", 1000);
        service.pay("PAYPAL", 2000);
    }
}
```

### What changed?
|Without Factory|	With Factory|
|----|----|
|Client creates concrete objects|	Factory creates concrete objects|
|Creation logic is inside business logic|	Creation logic is centralized|
|Client knows implementation classes|	Client can work through an interface|
|Adding implementations may affect the client|	Client code can remain unchanged|

Benefits : Loose Coupling, Polymorphism, Extensibility

## Factory Pattern

What if we have to increase payment modes? What if we need to add multiple other payment modes?
Then we will have to modify the factory switch every time we make a change.  
The Factory Method Pattern takes a different approach: let subclasses decide which product to create.

#### How to implement?
1. Define Product Interface, say lets create an interface Notification.
2. Concrete Products, SmsNotification, MailNotification.
3. Creator(abstract) with the __factory__ method.
4. Concrete creators.
5. Client calls the factory.  


The parent class controls the overall workflow, while the subclasses control object creation.  

#### Use it when:
- A base class needs to perform common work using a product.
- Different subclasses need to choose different product implementations.
- You want to extend product creation by adding new creator subclasses.

## Abstract Factory Pattern
Imagine you're developing a UI application that supports two themes or platforms: Windows and macOS.

Each platform needs a matching family of UI components:
- A button
- A checkbox
You don't want a Windows button accidentally paired with a macOS checkbox.

Abstract Factory creates families of related objects that are designed to work together.

#### How to implement?
1. Product interfaces
2. Concrete products
3. Abstract factory interface
4. Concrete factories
5. Client

#### Use it when:
- You need multiple related objects that should be compatible.
- You want to switch entire product families.
- You want clients to remain independent of concrete product classes.


| Feature | Simple Factory | Factory Method | Abstract Factory |
| :--- | :--- | :--- | :--- |
| **Main purpose** | Select one product | Delegate creation to subclasses | Create related product families |
| **Main mechanism** | Conditional logic | Method overriding | Factory interface |
| **Typical structure** | One factory class | Creator hierarchy | Factory hierarchy |
| **Add a new product type** | Often modify factory | Often add a creator subclass | Often add a factory and products |
| **Example** | Payment selection | Email/SMS creators | Windows/macOS UI families |


#### Does Factory follow SOLID principles?

Yes, it can support several SOLID principles.

##### Single Responsibility Principle (SRP)

The business service handles payment processing, while the factory handles object selection.

##### Open/Closed Principle (OCP)

Factory Method allows new creators to be introduced without modifying the existing creator workflow.

However, the Simple Factory example still needs modification whenever a new payment type is added. Centralizing a switch statement does not automatically make a design open for extension.

##### Dependency Inversion Principle (DIP)

The client depends on Payment, an abstraction, rather than directly constructing and depending on a specific implementation.

A subtle but important point: the original client still directly references the concrete PaymentFactory class. If you want to swap factories more easily, you could introduce a factory interface and inject it into PaymentService.