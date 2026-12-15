# CSC 20 Calculator Assignments

The [original calculator projects](https://github.com/ivkrupnov/CSC-20-Calculator-Projects) cover three versions of the two-number assignment.

## Console

The [Java](CSC-20%20Addition%20of%20Two%20Numbers%20Java/addition.java) and [Python](CSC-20%20Addition%20of%20Two%20Numbers%20Python/addition.py) calculators take two integers and an operation. Choose `add`, `subtract`, `multiply`, or `divide`. Division returns a whole-number quotient.

## Desktop

The [Swing](CSC-20%20Addition%20of%20Two%20Numbers%20Java/additionGUI.java) and [Tkinter](CSC-20%20Addition%20of%20Two%20Numbers%20Python/additionGUI.py) versions use two input fields and a menu of operations. Each uses the arithmetic functions in its language’s console program.

## Flask JSON microservice

[app.py](CSC-20%20Addition%20of%20Two%20Numbers%20Python/app.py) accepts `num1` and `num2` as GET parameters or a JSON POST body at `/add`. It returns the sum as JSON. Missing or invalid inputs produce HTTP 400.

Run the service from the [Python folder](CSC-20%20Addition%20of%20Two%20Numbers%20Python/).

```sh
python3 -m pip install -r requirements.txt
python3 app.py
```
