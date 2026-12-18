# app_webpage.py - the older Flask version of the calculator (from the CSC-20-Calculator-Projects-archive repo).
# Besides the /add JSON routes it serves a calculator web page at /calculator, and a JSON API at /api/add
# that can add, subtract, multiply or divide. It reuses the functions in addition.py and the page in
# templates/index.html. It uses port 5000 like app.py, so run only one of them at a time.
#
# Run (from the CSC-20 folder):
#   source .venv/bin/activate
#   cd "Mamoun-Phillips/2 - Assignments/Add Two Numbers - Java and Python/CSC-20 Addition of Two Numbers Python"
#   python app_webpage.py
# Then open http://127.0.0.1:5000/calculator

# This Flask app provides assignment status routes, an addition API, and a calculator webpage/API.
from flask import Flask, jsonify, render_template, request

# Share the same arithmetic functions with the other calculator programs.
from addition import add, divide, multiply, substract as subtract


# Create the Flask application.
app = Flask(__name__)


# Perform the requested operation using the shared calculator functions.
def calculate(number1, number2, operation):
    if operation == "add":
        return add(number1, number2)
    if operation == "subtract":
        return subtract(number1, number2)
    if operation == "multiply":
        return multiply(number1, number2)
    if operation == "divide":
        if number2 == 0:
            raise ZeroDivisionError
        return divide(number1, number2)
    raise ValueError("Choose add, subtract, multiply, or divide.")


# Return a simple status message at the assignment's root URL.
@app.route("/", methods=["GET"])
def home():
    return "Flask Microservice is Running Successfully!"


# Let the assignment verify the service with a separate test route.
@app.route("/test", methods=["GET"])
def test():
    return "API Test Successful! Flask is Ready."


# Provide the assignment's GET and POST addition API using decimal numbers.
@app.route("/add", methods=["GET", "POST"])
def add_numbers():
    try:
        if request.method == "GET":
            # Read numbers from URL query parameters, such as /add?num1=10&num2=20.
            number1 = float(request.args.get("num1"))
            number2 = float(request.args.get("num2"))
        else:
            # Read num1 and num2 from the JSON request body.
            data = request.get_json(silent=True)
            number1 = float(data["num1"])
            number2 = float(data["num2"])
    except (TypeError, ValueError, KeyError):
        return jsonify(error="Please provide valid num1 and num2."), 400

    return jsonify(
        num1=number1,
        num2=number2,
        result=number1 + number2,
    )


# Serve the HTML calculator separately from the assignment's status root page.
@app.route("/calculator", methods=["GET", "POST"])
def index():
    # Start with no result; a submitted form will set a result or an error message.
    result = ""

    if request.method == "POST":
        # Read the values submitted by the HTML form.
        number1 = request.form.get("number1")
        number2 = request.form.get("number2")
        operation = request.form.get("operation", "add")

        if number1 is None or number1.strip() == "":
            result = "Please enter two numbers."
        elif number2 is None or number2.strip() == "":
            result = "Please enter two numbers."
        else:
            # Form values arrive as text, so convert them to integers first.
            try:
                number1 = int(number1)
                number2 = int(number2)
            except ValueError:
                result = "Please enter valid whole numbers."
            else:
                # Calculate only after both values have been validated.
                try:
                    result = str(calculate(number1, number2, operation))
                except ZeroDivisionError:
                    result = "Cannot divide by zero."
                except ValueError:
                    result = "Please choose a valid operation."

    # Render the HTML template and pass it the result to display.
    return render_template("index.html", result=result)


# Accept JSON requests at /api/add and return a JSON result or error.
@app.route("/api/add", methods=["POST"])
def api_add():
    # Parse the request body as JSON; invalid or missing JSON becomes None.
    data = request.get_json(silent=True)

    if not isinstance(data, dict):
        return jsonify(error="Send a JSON object with number1 and number2."), 400

    number1 = data.get("number1")
    number2 = data.get("number2")

    # Reject missing values, non-integers, and booleans.
    if (
        not isinstance(number1, int)
        or isinstance(number1, bool)
        or not isinstance(number2, int)
        or isinstance(number2, bool)
    ):
        return jsonify(error="number1 and number2 must be whole numbers."), 400

    # Keep older requests working by using addition when no operation is given.
    operation = data.get("operation", "add")
    if not isinstance(operation, str):
        return jsonify(error="operation must be add, subtract, multiply, or divide."), 400

    # Convert division-by-zero and unknown-operation cases into HTTP 400 errors.
    try:
        result = calculate(number1, number2, operation.lower())
    except ZeroDivisionError:
        return jsonify(error="Cannot divide by zero."), 400
    except ValueError:
        return jsonify(error="operation must be add, subtract, multiply, or divide."), 400

    return jsonify(result=result)


# Start the local development server on the assignment's address and port.
if __name__ == "__main__":
    app.run(host="127.0.0.1", port=5000, debug=True)
