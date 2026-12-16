Java OOP: Student, Teacher, and CourseSection

Files:
- Student.java: Student class and constructor
- Teacher.java: Teacher class and constructor
- CourseSection.java: Course section, teacher reference, and ArrayList of students
- Main.java: Creates teacher, five students, section, and displays output

How to run:
1. Place all four .java files in the same folder.
2. Open a terminal/command prompt in that folder.
3. Compile:
   javac *.java
4. Run:
   java Main

Expected output:
================================
Course ID: CSC130
Course Name: Data Structures
================================
Teacher: Mamoun A. (ID: 101)

Students in this section:
ID: 1, Name: Ali Ahmad
ID: 2, Name: Sara Khalil
ID: 3, Name: Omar Hassan
ID: 4, Name: Lina Yousef
ID: 5, Name: Noor Salem

Total Students: 5

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Java_OOP_Student_Teacher_CourseSection`. Open only this folder, not the folder above it.
3. Open `Main.java` and click **Run** above `public static void main` (or press **F5**).
4. The output appears in the **TERMINAL** panel (or the **DEBUG CONSOLE**). No input is needed.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out *.java
java -cp out Main
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
