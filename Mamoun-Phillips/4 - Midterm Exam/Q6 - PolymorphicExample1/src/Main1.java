/*
 * Midterm Q6 - polymorphism with an interface.
 * One Animal variable first holds a Dog, then a Cat. The same call animal.sound() prints "Bark",
 * then "Meow": Java runs the method of the object it actually points to.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/4 - Midterm Exam/Q6 - PolymorphicExample1"
 *   javac -d out src/*.java
 *   java -cp out Main1
 */

interface Animal {                                             // interface: method names, no bodies
    void sound();
}

class Dog implements Animal {                                  // Dog follows the Animal contract
    public void sound() {
        System.out.println("Bark");
    }
}

class Cat implements Animal {
    public void sound() {
        System.out.println("Meow");
    }
}

public class Main1 {
    public static void main(String[] args) {
        Animal animal;                                         // can point to ANY Animal

        animal = new Dog();
        animal.sound();                                        // Bark (runs Dog.sound())

        animal = new Cat();
        animal.sound();                                        // Meow (same call, runs Cat.sound())
    }
}
