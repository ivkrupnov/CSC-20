# CSC 20 Calculator Assignments

Three versions of the two-number assignment (merged here from the CSC-20-Calculator-Projects repos): Java, Python, and a Flask web service.

## Console

The [Java](CSC-20%20Addition%20of%20Two%20Numbers%20Java/addition.java) and [Python](CSC-20%20Addition%20of%20Two%20Numbers%20Python/addition.py) calculators take two integers and an operation. Choose `add`, `subtract`, `multiply`, or `divide`. Division returns a whole-number quotient.

## Desktop

The [Swing](CSC-20%20Addition%20of%20Two%20Numbers%20Java/additionGUI.java) and [Tkinter](CSC-20%20Addition%20of%20Two%20Numbers%20Python/additionGUI.py) versions use two input fields and a menu of operations. Each uses the arithmetic functions in its language’s console program.

## Flask JSON microservice

[app.py](CSC-20%20Addition%20of%20Two%20Numbers%20Python/app.py) accepts `num1` and `num2` as GET parameters or a JSON POST body at `/add`. It returns the sum as JSON. Missing or invalid inputs produce HTTP 400.

**Older web page version:** [app_webpage.py](CSC-20%20Addition%20of%20Two%20Numbers%20Python/app_webpage.py) has the same `/add` routes plus a calculator page at `/calculator` ([templates/index.html](CSC-20%20Addition%20of%20Two%20Numbers%20Python/templates/index.html)) and a JSON API at `/api/add` that can add, subtract, multiply or divide. Run it instead of `app.py`, then open http://127.0.0.1:5000/calculator.

<!-- vscode-run:start -->
## Run

Java (or open the file in VS Code and click **Run**). In the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/2 - Assignments/Add Two Numbers - Java and Python/CSC-20 Addition of Two Numbers Java"
javac -d out *.java
java -cp out addition
java -cp out additionGUI
```

Python (after the one-time `.venv` setup in `requirements.txt` at the CSC-20 folder):

```sh
source .venv/bin/activate
cd "Mamoun-Phillips/2 - Assignments/Add Two Numbers - Java and Python/CSC-20 Addition of Two Numbers Python"
python addition.py
python additionGUI.py
python app.py
python app_webpage.py
```

Test `app.py` from a second terminal: `curl "http://127.0.0.1:5000/add?num1=10&num2=20"`. Tkinter on Homebrew Python needs `brew install python-tk` once.
<!-- vscode-run:end -->
