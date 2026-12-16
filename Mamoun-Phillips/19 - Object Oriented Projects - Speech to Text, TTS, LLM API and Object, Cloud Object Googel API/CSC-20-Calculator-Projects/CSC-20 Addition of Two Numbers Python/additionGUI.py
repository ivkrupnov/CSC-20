# This file builds the desktop calculator window with Tkinter.
# Run from this project folder with: /usr/bin/python3 additionGUI.py
#
# =====================================================================================
#  HOW TO RUN IN VS CODE
#    Open the "CSC-20 Addition of Two Numbers Python" folder, open additionGUI.py and
#    click Run (triangle, top right). addition.py must be in the same folder.
#  TERMINAL:  python3 additionGUI.py
#    (If you get "No module named _tkinter", use the system Python:  /usr/bin/python3 additionGUI.py
#     or install Python from python.org, which includes Tkinter.)
#
#  OOP: AdditionGUI is a class. __init__ builds the window and stores the widgets in
#  "self." attributes (the object's state). calculate() is the method that runs when the
#  Calculate button is clicked (command=self.calculate).
# =====================================================================================

import tkinter as tk                                               # Tkinter = Python's built-in GUI library
from tkinter import ttk                                            # ttk = themed widgets (used for the Combobox)

# Reuse the arithmetic functions from addition.py.
import addition                                                    # our own module: gives addition.add(), etc.


class AdditionGUI:                                                 # blueprint for the calculator window
    def __init__(self):                                            # constructor: runs on AdditionGUI()
        # Create the window and make it close the program when the X is clicked.
        self.frame = tk.Tk()                                       # the main window (stored on the object)
        self.frame.title("Addition Calculator")                    # text in the title bar

        # Arrange the labels and controls in five rows and two columns.
        for row in range(5):                                       # rows 0..4
            self.frame.grid_rowconfigure(row, pad=4)               # 4 px padding around each row
        self.frame.grid_columnconfigure(0, pad=4)                  # padding for column 0
        self.frame.grid_columnconfigure(1, pad=4)                  # padding for column 1

        # Give each row and column space to fit its controls.
        self.frame.grid_rowconfigure(0, weight=1)                  # weight=1: row grows when the window grows
        self.frame.grid_rowconfigure(1, weight=1)
        self.frame.grid_rowconfigure(2, weight=1)
        self.frame.grid_rowconfigure(3, weight=1)
        self.frame.grid_rowconfigure(4, weight=1)
        self.frame.grid_columnconfigure(0, weight=1)               # columns grow too
        self.frame.grid_columnconfigure(1, weight=1)

        # Create the labels, number inputs, and operation dropdown.
        tk.Label(self.frame, text="First number").grid(row=0, column=0)       # label at row 0, col 0
        self.firstNumberField = tk.Entry(self.frame)               # text box for number 1
        self.firstNumberField.grid(row=0, column=1)                # place it at row 0, col 1
        tk.Label(self.frame, text="Second number").grid(row=1, column=0)
        self.secondNumberField = tk.Entry(self.frame)              # text box for number 2
        self.secondNumberField.grid(row=1, column=1)
        tk.Label(self.frame, text="Operation").grid(row=2, column=0)
        self.operationBox = ttk.Combobox(                          # drop-down list
            self.frame,
            values=["Add", "Subtract", "Multiply", "Divide"],      # the 4 choices
            state="readonly",                                      # user can pick but not type
        )
        self.operationBox.set("Add")                               # default selection
        self.operationBox.grid(row=2, column=1)

        # Add the calculate button and the area that displays the answer.
        tk.Label(self.frame).grid(row=3, column=0)                 # empty spacer label
        self.calculateButton = tk.Button(
            self.frame, text="Calculate", command=self.calculate   # command = method to call when clicked
        )
        self.calculateButton.grid(row=3, column=1)
        tk.Label(self.frame, text="Answer").grid(row=4, column=0)
        self.resultLabel = tk.Label(self.frame, text="Result:")    # where the answer will be shown
        self.resultLabel.grid(row=4, column=1)

        # Size the window to fit its controls and center it on the screen.
        self.frame.update_idletasks()                              # let Tk compute the widget sizes now
        width = self.frame.winfo_width()                           # window width in pixels
        height = self.frame.winfo_height()                         # window height in pixels
        x = (self.frame.winfo_screenwidth() // 2) - (width // 2)   # left edge so the window is centred
        y = (self.frame.winfo_screenheight() // 2) - (height // 2) # top edge so the window is centred
        self.frame.geometry(f"{width}x{height}+{x}+{y}")           # e.g. "300x200+500+300"

    # EVENT HANDLER: runs every time the Calculate button is clicked.
    def calculate(self):
        try:
            # Convert the text entered in both fields into integers.
            firstNumber = int(self.firstNumberField.get().strip())   # .get() reads the box; .strip() removes spaces
            secondNumber = int(self.secondNumberField.get().strip())
            operation = self.operationBox.get()                    # selected choice, e.g. "Add"

            # Call the matching function from addition.py.
            if operation == "Add":
                result = addition.add(firstNumber, secondNumber)
            elif operation == "Subtract":
                result = addition.substract(firstNumber, secondNumber)
            elif operation == "Multiply":
                result = addition.multiply(firstNumber, secondNumber)
            else:                                                  # "Divide"
                # Division is not allowed when the second number is zero.
                if secondNumber == 0:                              # edge case
                    self.resultLabel.config(text="Cannot divide by zero")
                    return                                         # stop here
                result = addition.divide(firstNumber, secondNumber)

            # Display the calculated answer in the result label.
            self.resultLabel.config(text=str(result))              # update the label's text
        except ValueError:
            # This runs when the entered text is not a valid integer.
            self.resultLabel.config(text="Enter valid integers")

    def run(self):
        # Keep the window open and respond to user actions.
        self.frame.mainloop()                                      # event loop: waits for clicks/typing until closed


# Start the GUI only when this file is run directly.
if __name__ == "__main__":
    AdditionGUI().run()                                            # create the object, then start the event loop
