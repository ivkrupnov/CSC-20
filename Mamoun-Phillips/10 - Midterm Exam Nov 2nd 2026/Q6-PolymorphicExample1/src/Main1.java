/*
 * =====================================================================================
 *  Main1.java  -  POLYMORPHISM with an interface  (same file as Midterm Q6)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    One variable of type Animal first holds a Dog, then a Cat. Calling animal.sound()
 *    prints "Bark" and then "Meow" - the SAME method call does different things
 *    depending on the actual object. That is polymorphism ("many forms").
 *
 *  KEY IDEAS
 *    - interface Animal: a contract - any class that "implements Animal" MUST have sound().
 *    - Dog and Cat each give their own version of sound() (they "override" it).
 *    - The variable's TYPE is Animal, but the OBJECT is a Dog or a Cat. Java decides
 *      at run time which sound() to run (dynamic dispatch / late binding).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/10 - Midterm Exam Nov 2nd 2026/Q6-PolymorphicExample1"
 *    javac -d out src/*.java
 *    java -cp out Main1
 *  OUTPUT:  Bark
 *           Meow
 * =====================================================================================
 */
interface Animal {                                                 // interface = list of methods, no bodies
    void sound();                                                  // every Animal must be able to make a sound
}

class Dog implements Animal {                                      // Dog promises to follow the Animal contract
    public void sound() {                                          // Dog's own version of sound()
        System.out.println("Bark");
    }
}

class Cat implements Animal {                                      // Cat also follows the Animal contract
    public void sound() {                                          // Cat's own version of sound()
        System.out.println("Meow");
    }
}

public class Main1 {
    public static void main(String[] args) {
        Animal animal;                                             // a reference that can point to ANY Animal

        animal = new Dog();                                        // now it points to a Dog object
        animal.sound();  // Bark                                   // runs Dog.sound()

        animal = new Cat();                                        // now it points to a Cat object
        animal.sound();  // Meow                                   // same call, runs Cat.sound()
    }
}
