/*
CLASSES AND OBJECTS

Definition:
A class is a blueprint for creating objects.
An object is an instance of a class.

Why is it used?
Classes help organize data and behavior into a
single unit, making programs modular and reusable.

Key Points:
1. Class is a user-defined data type.
2. Objects occupy memory.
3. Multiple objects can be created from one class.
4. Members of a class include variables and methods.

Syntax:

class ClassName {
    // variables
    // methods
}

ClassName obj = new ClassName();

Real-Life Example:
Class  -> Student
Object -> Varshini, Rahul, Priya

*/

class Student {

    String name;
    int age;

    void display() {
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }
}

public class ClassesAndObjects {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Varshini";
        s1.age = 20;

        s1.display();
    }
}