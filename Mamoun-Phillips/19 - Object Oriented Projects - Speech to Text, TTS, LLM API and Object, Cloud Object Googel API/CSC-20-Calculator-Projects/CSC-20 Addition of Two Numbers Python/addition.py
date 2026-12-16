# This file contains the arithmetic functions shared by the console, GUI, and web apps.
# Run the console calculator with: python3 addition.py
#
# =====================================================================================
#  HOW TO RUN IN VS CODE
#    1. Install the "Python" extension (Microsoft) once.
#    2. File > Open Folder... -> pick "CSC-20 Addition of Two Numbers Python".
#    3. Open addition.py and click the Run (triangle) button at the top right,
#       then type the answers in the TERMINAL panel.
#  TERMINAL (in this folder):  python3 addition.py
#  Example: 7 <Enter> 3 <Enter> multiply <Enter>  ->  The product is: 21
#
#  additionGUI.py does "import addition" and calls these same functions.
#  Every function is O(1).
# =====================================================================================


# Return the sum of the two numbers.
def add(num1, num2):                                               # def = define a function with 2 parameters

    sum = num1 + num2                                              # add them (note: "sum" hides Python's built-in sum())

    return sum                                                     # send the answer back to the caller


# Return the first number minus the second number.
def substract(num1, num2):                                         # spelled "substract" - GUI calls this exact name

    sum = num1 - num2                                              # difference

    return sum


# Return the product of the two numbers.
def multiply(num1, num2):

    sum = num1 * num2                                              # product

    return sum


# Return the whole-number quotient, rounding toward zero for negative results.
# The caller must check that num2 is not zero before calling this function.
# Why not just num1 // num2?  Python's // rounds DOWN (-7 // 2 == -4), but Java rounds
# toward zero (-7 / 2 == -3). This matches the Java version.
def divide(num1, num2):

    quotient = abs(num1) // abs(num2)                              # divide the positive sizes: 7 // 2 = 3
    if (num1 < 0) != (num2 < 0):                                   # exactly one number negative -> answer is negative
        quotient = -quotient                                       # flip the sign: -3

    sum = quotient                                                 # store in "sum" (same style as the other functions)

    return sum


# Ask for two integers and an operation, then display the calculation.
def main():

    # Ask for the first number and store it in num1.
    print("Please input the first digit: ")
    num1 = int(input())                                            # input() returns text; int() converts it (ValueError if not a number)

    # Ask for the second number and store it in num2.
    print("Please input the second digit: ")
    num2 = int(input())

    # Ask the user to choose an operation using an lowercase word.
    print("Please input the operation you want to perform (add, subtract, multiply, divide): ")
    chosenOperation = input()                                      # e.g. "add"

    # Check which operation the user entered and call the matching method.
    if chosenOperation == "add":                                   # in Python, == compares string contents
        sum = add(num1, num2)
        print("The sum is: " + str(sum))                           # str() turns the number into text so it can be joined
    elif chosenOperation == "subtract":                            # elif = "else if"
        difference = substract(num1, num2)
        print("The difference is: " + str(difference))
    elif chosenOperation == "multiply":
        product = multiply(num1, num2)
        print("The product is: " + str(product))
    elif chosenOperation == "divide":
        quotient = divide(num1, num2)                              # ZeroDivisionError if num2 is 0
        print("The quotient is: " + str(quotient))


# Run the console interface only when this file is started directly.
# (When additionGUI.py does "import addition", __name__ is "addition", so main() is NOT run.)
if __name__ == "__main__":
    main()
