# =====================================================================================
#  app.py  -  Python Flask web service (SERVER side) on port 3000
# =====================================================================================
#  WHAT THIS PROGRAM DOES
#    Listens on http://127.0.0.1:3000. The /add endpoint receives firstNumber,
#    secondNumber and comment (GET query string OR POST JSON body), adds the numbers,
#    and replies with JSON: {"firstNumber":..,"secondNumber":..,"sum":..,"comment":..}
#    ../Java_Client/JavaWebServiceClient.java calls this server.
#
#  HOW TO RUN IN VS CODE
#    Easiest: open ../CSC20.code-workspace, then Terminal > Run Task... >
#      "1. Set up Flask" (once) and "2. Start Flask".
#    Manual (Terminal in this folder):
#      python3 -m venv .venv
#      source .venv/bin/activate                  (Windows: .venv\Scripts\activate)
#      python -m pip install -r requirements.txt
#      python app.py
#    Test in a browser: http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello
#    Stop with Ctrl+C.
#
#  ERROR HANDLING: missing number -> 400, non-number -> 400, bad JSON -> 400. Each request is O(1).
# =====================================================================================
from flask import Flask, request, jsonify                          # Flask app, incoming request, JSON response helper

app = Flask(__name__)                                              # create the web application object

# ROOT PATH: browser health check
# GET http://127.0.0.1:3000/
@app.route("/", methods=["GET"])                                   # decorator: register home() for GET /
def home():
    return """
    Flask Web Service is Running!

    GET: /add?firstNumber=10&secondNumber=20&comment=Hello
    POST: /add (JSON body)
    """

# /add supports GET query parameters and POST JSON body
@app.route("/add", methods=["GET", "POST"])                        # one function handles both methods
def add_numbers():
    if request.method == "GET":                                    # data is in the URL after "?"
        firstNumber = request.args.get("firstNumber")              # text value, or None if missing
        secondNumber = request.args.get("secondNumber")
        comment = request.args.get("comment", "")                  # default "" if no comment given
    else:                                                          # POST: data is in the JSON body
        data = request.get_json(silent=True)                       # dict, or None if the body is not valid JSON
        if data is None:
            return jsonify({"error": "Please send valid JSON data."}), 400   # 400 Bad Request
        firstNumber = data.get("firstNumber")                      # dict.get -> None if the key is missing
        secondNumber = data.get("secondNumber")
        comment = data.get("comment", "")

    if firstNumber is None or secondNumber is None:                # edge case: a number was not sent
        return jsonify({"error": "Please provide firstNumber and secondNumber."}), 400

    try:
        firstNumber = float(firstNumber)                           # "10" -> 10.0
        secondNumber = float(secondNumber)
    except (ValueError, TypeError):                                # "abc" or a list/object -> not a number
        return jsonify({"error": "Both numbers must be valid numeric values."}), 400

    return jsonify({                                               # 200 OK with the result as JSON
        "firstNumber": firstNumber,
        "secondNumber": secondNumber,
        "sum": firstNumber + secondNumber,                         # THE ADDITION
        "comment": comment
    })

if __name__ == "__main__":                                         # only when run as "python app.py"
    # Development server; debug mode is not for production.
    app.run(host="127.0.0.1", port=3000, debug=True)               # same port the Java client uses
