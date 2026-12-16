/*
 * =====================================================================================
 *  Main2.java  -  POLYMORPHISM with an interface  (same file as Midterm Q6)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    One variable of type Animal1 first holds a Dog1, then a Cat1. Calling animal.sound()
 *    prints "Bark" and then "Meow" - the SAME method call does different things
 *    depending on the actual object. That is polymorphism ("many forms").
 *
 *  KEY IDEAS
 *    - interface Animal1: a contract - any class that "implements Animal1" MUST have sound().
 *    - Dog1 and Cat1 each give their own version of sound() (they "override" it).
 *    - The variable's TYPE is Animal1, but the OBJECT is a Dog1 or a Cat1. Java decides
 *      at run time which sound() to run (dynamic dispatch / late binding).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/12 - Projects and Exam Datapoints/PolymorphicExample1"
 *    javac -d out src/*.java
 *    java -cp out Main2
 *  OUTPUT:  Bark
 *           Meow
 * =====================================================================================
 */
interface Animal1 {                                                 // interface = list of methods, no bodies
    void sound();                                                  // every Animal1 must be able to make a sound
}

class Dog1 implements Animal1 {                                      // Dog1 promises to follow the Animal1 contract
    public void sound() {                                          // Dog1's own version of sound()
        System.out.println("Bark");
    }
}

class Cat1 implements Animal1 {                                      // Cat1 also follows the Animal1 contract
    public void sound() {                                          // Cat1's own version of sound()
        System.out.println("Meow");
    }
}

public class Main2 {
    public static void main(String[] args) {
        Animal1 animal;                                             // a reference that can point to ANY Animal1

        animal = new Dog1();                                        // now it points to a Dog1 object
        animal.sound();  // Bark                                   // runs Dog1.sound()

        animal = new Cat1();                                        // now it points to a Cat1 object
        animal.sound();  // Meow                                   // same call, runs Cat1.sound()
    }
}
