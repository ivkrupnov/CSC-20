# Lab Practice 7 - Browser History with Stacks

## Resources

- Builds on the Stack program from Lab Practice 6

## Instructions

Based off the Stack program you developed, create a representation of the internet.

## Basic functionality

Users should be able to "visit" websites by typing in a basic website domain such as google.com, nasa.gov, or csus.edu.

Any domain that does not include a ".com", ".edu", or ".org" (or any other ending that's valid) should be rejected.

On successfully visiting a website, the previous page must be pushed onto the stack to allow the user to revisit it if they so desire. Upon revisiting a website, the website that was previously visited should be added to a separate stack representing "future" pages. If another website is visited, that future stack should be cleared of all history.

So far: History Stack, Future Stack, Current Website.

## Other functionality to include

- **Display History:** displays all previously visited websites
- **Display Future:** displays all future websites
- **Refresh Current:** displays the domain of the current website and clears the Future Stack
- **Delete History:** clears the History Stack contents

## Code

| File | What it does |
| --- | --- |
| [`Main17/LabPractice07.java`](src/Main17/LabPractice07.java) | Lab Practice 7: a pretend web browser built on two stacks. Visit a domain (google.com, nasa.gov, csus.edu; endings like .xyz123 are rejected), go Back and Forward, show the History and Future stacks, Refresh (shows the current site and clears Future) or Delete History. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab07 - Browser History with Stacks"
javac -d out $(find src -name "*.java")
java -cp out Main17.LabPractice07
```
<!-- vscode-run:end -->
