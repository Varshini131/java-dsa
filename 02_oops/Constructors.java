/*
           CONSTRUCTORS IN JAVA
Definition:
A constructor is a special member of a class that is
automatically called when an object is created.
It is mainly used to initialize object data.
• Constructors initialize objects.
• Java provides a default constructor only if you don't create one.
• Constructors can be overloaded but not overridden.

Key Points:
✔ Same name as the class
✔ No return type
✔ Called automatically
✔ Can be overloaded
✔ Cannot be inherited
*/

class Student {
    String name;
    int age;
    // Default Constructor
    Student() {
        name = "Unknown";
        age = 0;
    }
    // Parameterized Constructor
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    void display() {
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);
    }
}
public class Constructors {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Varshini", 20);
        s1.display();
        System.out.println();
        s2.display();
    }
}
