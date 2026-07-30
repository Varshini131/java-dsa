/*
INHERITANCE
Definition:
Inheritance allows one class to acquire the properties
and methods of another class.
Inheritance represents an "IS-A" relationship.
Example:
Dog IS-A Animal

Syntax:
class Child extends Parent

Key Points:
• Promotes code reusability.
• Uses the 'extends' keyword.
• Child class can access public and protected members.
• Supports method overriding.
*/

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound(); // Inherited method
        dog.bark();  // Child class method
    }
}
