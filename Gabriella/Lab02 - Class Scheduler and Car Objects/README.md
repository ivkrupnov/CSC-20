# Lab Practice 2 - Classes and Objects

## Resources

- [Building Java Programs lab: Chapter 8, Classes and Objects](https://www.buildingjavaprograms.com/labs/6ed/ch08-classes-objects.html)

## Option 1: Class Scheduler

Create a program that functions like Sacramento State's Class Scheduler.

Create several Objects of class that includes details such as room number, class section, class name, teaching Professor, student list, and class time (other details at your discretion).

Create a class that functions as the Class Scheduler and can contain several Class Objects. This class should have search and selection functionality.

The main method should generate at least 10 classes that the user can choose from (using Scanner). The user should be given the option to select courses based off the class name and section and to search based off the previous given fields.

If a class is selected, the user should be added to the given class's student list.

## Option 2: Car

Create a Class that represents a Car of some type (Truck, Van, RV). The user should be able to use its related methods to simulate driving the car.

Ex. When the user drives the car, the car's mileage should go up.

## Code

| File | What it does |
| --- | --- |
| [`Main/BankAccount.java`](src/Main/BankAccount.java) | Building Java Programs chapter 8 lab: a name, a balance and a transaction fee, with deposit() and withdraw(). A withdrawal only happens if the balance covers the amount plus the fee. |
| [`Main/Checkpoint1Exam.java`](src/Main/Checkpoint1Exam.java) | Checkpoint practice: sumAll() adds up the EVEN values of an int array (2 + 4 + 6 = 12 for {1, 2, 3, 4, 5, 6}). |
| [`Main/ClassScheduler.java`](src/Main/ClassScheduler.java) | Holds the Course objects and can search them by any field or select one by class name and section. No main() here: run LabPractice2. |
| [`Main/Course.java`](src/Main/Course.java) | One class in the scheduler: name, section, room, professor, time and its student list. No main() here: run LabPractice2. |
| [`Main/LabPractice2.java`](src/Main/LabPractice2.java) | Lab Practice 2, Option 1: a class scheduler like Sacramento State's. main() creates 10 classes; a Scanner menu lets you list them, search by name, section, room, professor or time, and select a class by name and section, which adds you to its student list. |
| [`Main1/Point.java`](src/Main1/Point.java) | "Lab2 Practice" version of the chapter 8 Point lab: an (x, y) point with distanceFromOrigin, distance, translate, quadrant, flip and toString. No main() here: run PointClient or PointMain in this folder. |
| [`Main1/PointClient.java`](src/Main1/PointClient.java) | "Lab2 Practice" version: makes two Point objects, moves them and prints them, using the Point class in this folder. |
| [`Main1/PointMain.java`](src/Main1/PointMain.java) | "Lab2 Practice" version: tests quadrant() and flip() on five points; the expected output is in the file's comment. |
| [`Main10/ClockTime.java`](src/Main10/ClockTime.java) | Building Java Programs chapter 8 exercise: an hour:minute AM/PM time. advance(minutes) moves it forward and prints it, e.g. 6:27 PM + 1 -> 6:28 PM, and wraps past midnight. |
| [`Main11/CheckPoint.java`](src/Main11/CheckPoint.java) | Checkpoint practice on int arrays (another version of Main3/Lab02.java): hasDifference (do two values differ by d?), countPairs (how many pairs MULTIPLY to the target) and closestPair (smallest gap between any two values). |
| [`Main13/Truck.java`](src/Main13/Truck.java) | Lab Practice 2, Option 2: a car of one type (a pickup truck) you can drive from a Scanner menu. Driving adds to the mileage and burns fuel (more with cargo), refueling fills the tank, and the truck refuses to drive farther than its fuel allows. |
| [`Main3/Lab02.java`](src/Main3/Lab02.java) | Checkpoint practice on int arrays: hasDifference (do two values differ by d?), countPairs (how many pairs MULTIPLY to the target) and closestPair (smallest gap between any two values). Same methods as Main11/CheckPoint.java. |
| [`Main4/Hotel.java`](src/Main4/Hotel.java) | A hotel that keeps a list of Room objects (floor, number, type, availability). checkIn(type) gives out the first free room of that type, checkOut(number) frees it again, and countAvailable(type) counts the free rooms. main() adds 18 rooms and tries a few check-ins. |
| [`Main4/Point.java`](src/Main4/Point.java) | Building Java Programs chapter 8 lab: an (x, y) point with distanceFromOrigin, distance, translate and toString. No main() here: run PointClient. |
| [`Main4/PointClient.java`](src/Main4/PointClient.java) | Building Java Programs chapter 8 lab client: makes two Point objects, moves them and prints them. |
| [`Main4/Room.java`](src/Main4/Room.java) | One hotel room: floor, number, type and availability, with getters and setAvailability(). No main() here: run Hotel. |
| [`Main5/Stock.java`](src/Main5/Stock.java) | Building Java Programs chapter 8 example: a stock's symbol, total shares and total cost, with purchase() and getProfit(). No main() here: run StockMain. |
| [`Main5/StockMain.java`](src/Main5/StockMain.java) | Reads stock purchases with a Scanner and prints the profit (Building Java Programs chapter 8 example). |
| [`Main6/BankAccount.java`](src/Main6/BankAccount.java) | Building Java Programs chapter 8: an account with a name and a balance, deposit(), withdraw() (only if the balance covers the amount plus the fee) and toString(). |
| [`Main7/Point.java`](src/Main7/Point.java) | Building Java Programs chapter 8 exercises: quadrant(), flip() and manhattanDistance() for an (x, y) point. No main() here: run PointMain. |
| [`Main7/PointMain.java`](src/Main7/PointMain.java) | Tests the Point exercises: quadrant, flip and manhattanDistance. |
| [`Main8/TimeSpan.java`](src/Main8/TimeSpan.java) | Reads two times like 9:30am 11:45pm (split with StringTokenizer) and prints the hours, then the minutes, from the first to the second: 14 and 15 for that example. If the second time is earlier, it is taken as the next day (11:00pm 1:30am -> 2 and 30). |
| [`Main9/Circle.java`](src/Main9/Circle.java) | Building Java Programs chapter 8 exercise: a circle with a center (centerX, centerY) and a radius, with getArea(), getCircumference(), contains(x, y) and toString(). |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
javac -d out $(find src -name "*.java")
java -cp out Main.BankAccount
java -cp out Main.Checkpoint1Exam
java -cp out Main.LabPractice2
java -cp out Main1.PointClient
java -cp out Main1.PointMain
java -cp out Main10.ClockTime
java -cp out Main11.CheckPoint
java -cp out Main13.Truck
java -cp out Main3.Lab02
java -cp out Main4.Hotel
java -cp out Main4.PointClient
java -cp out Main5.StockMain
java -cp out Main6.BankAccount
java -cp out Main7.PointMain
java -cp out Main8.TimeSpan
java -cp out Main9.Circle
```
<!-- vscode-run:end -->
