# Flask SERVER on port 3000: /add takes firstNumber, secondNumber and comment (GET query string
# or POST JSON body) and replies with JSON that includes their sum. Java_Client calls this server.
#
# Run (from the CSC-20 folder):
#   source .venv/bin/activate
#   cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/CSC20_Web_Services/Python_Flask_Server"
#   python app.py
# Test (in a second terminal):
#   curl "http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello"

from flask import Flask, request, jsonify

app = Flask(__name__)

# ROOT PATH: browser health check
# GET http://127.0.0.1:3000/
@app.route("/", methods=["GET"])                               # register home() for GET /
def home():
    return """
    Flask Web Service is Running!

    GET: /add?firstNumber=10&secondNumber=20&comment=Hello
    POST: /add (JSON body)
    """

# /add supports GET query parameters and POST JSON body
@app.route("/add", methods=["GET", "POST"])
def add_numbers():
    if request.method == "GET":
        firstNumber = request.args.get("firstNumber")          # text, or None if missing
        secondNumber = request.args.get("secondNumber")
        comment = request.args.get("comment", "")
    else:
        data = request.get_json(silent=True)                   # dict, or None if not valid JSON
        if data is None:
            return jsonify({"error": "Please send valid JSON data."}), 400  # 400 Bad Request
        firstNumber = data.get("firstNumber")
        secondNumber = data.get("secondNumber")
        comment = data.get("comment", "")

    if firstNumber is None or secondNumber is None:
        return jsonify({"error": "Please provide firstNumber and secondNumber."}), 400

    try:
        firstNumber = float(firstNumber)                       # "10" -> 10.0
        secondNumber = float(secondNumber)
    except (ValueError, TypeError):                            # not a number
        return jsonify({"error": "Both numbers must be valid numeric values."}), 400

    return jsonify({
        "firstNumber": firstNumber,
        "secondNumber": secondNumber,
        "sum": firstNumber + secondNumber,                     # the addition
        "comment": comment
    })

if __name__ == "__main__":
    # Development server; debug mode is not for production.
    app.run(host="127.0.0.1", port=3000, debug=True)           # same port the Java client uses
