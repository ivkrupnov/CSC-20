# This file contains the arithmetic functions shared by the console, GUI, and web apps.
# Example: 7, 3, multiply -> The product is: 21. additionGUI.py imports these same functions.
#
# Run (from the CSC-20 folder):
#   source .venv/bin/activate
#   cd "Mamoun-Phillips/2 - Assignments/Add Two Numbers - Java and Python/CSC-20 Addition of Two Numbers Python"
#   python addition.py

# Return the sum of the two numbers.
def add(num1, num2):

    sum = num1 + num2

    return sum


# Return the first number minus the second number.
def substract(num1, num2):                                     # spelled "substract": the GUI calls this exact name

    sum = num1 - num2

    return sum


# Return the product of the two numbers.
def multiply(num1, num2):

    sum = num1 * num2

    return sum


# Return the whole-number quotient, rounding toward zero for negative results.
# The caller must check that num2 is not zero before calling this function.
# Not just num1 // num2: Python's // rounds down (-7 // 2 == -4), Java rounds toward zero (-3).
def divide(num1, num2):

    quotient = abs(num1) // abs(num2)
    if (num1 < 0) != (num2 < 0):                               # exactly one is negative -> negative answer
        quotient = -quotient

    sum = quotient

    return sum


# Ask for two integers and an operation, then display the calculation.
def main():

    # Ask for the first number and store it in num1.
    print("Please input the first digit: ")
    num1 = int(input())                                        # int("7") -> 7 (ValueError if not a number)

    # Ask for the second number and store it in num2.
    print("Please input the second digit: ")
    num2 = int(input())

    # Ask the user to choose an operation using an lowercase word.
    print("Please input the operation you want to perform (add, subtract, multiply, divide): ")
    chosenOperation = input()

    # Check which operation the user entered and call the matching method.
    if chosenOperation == "add":
        sum = add(num1, num2)
        print("The sum is: " + str(sum))
    elif chosenOperation == "subtract":
        difference = substract(num1, num2)
        print("The difference is: " + str(difference))
    elif chosenOperation == "multiply":
        product = multiply(num1, num2)
        print("The product is: " + str(product))
    elif chosenOperation == "divide":
        quotient = divide(num1, num2)
        print("The quotient is: " + str(quotient))


# Run the console interface only when this file is started directly.
# (import addition from the GUI does not run main())
if __name__ == "__main__":
    main()
