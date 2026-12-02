# Adapter pattern
The Adapter Pattern is a structural design pattern that allows two incompatible interfaces to work together by converting one interface into another that the client expects.

The adapter implements the interface expected by the client and delegates the actual work to the incompatible class.

What did we achieve? The Central idea here in the example..
- CheckoutService remains unchanged.
- LegacyPaymentGateway remains unchanged.
- PaymentAdapter translates between their interfaces.
- The client depends on the abstraction PaymentProcessor, not the legacy implementation.
 
 You can use Object Adapter pattern like that is loosely coupled and more flexible. Otherwise there is an other option to use class adapter where the The adapter inherits from the adaptee and implements the target interface. This is less flexible as a class can extend only another class, and the adaptee has to extendible.