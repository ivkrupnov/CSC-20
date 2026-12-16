"""Flask JSON microservice for Iteration 3.

Setup and run from the repository root:
    cd "CSC-20 Addition of Two Numbers Python"
    python3 -m venv .venv
    source .venv/bin/activate
    python -m pip install -r requirements.txt
    python app.py

Test from a second Terminal window while the server is running:
    curl http://127.0.0.1:5000/
    curl http://127.0.0.1:5000/test
    curl "http://127.0.0.1:5000/add?num1=10&num2=20"
    curl -X POST http://127.0.0.1:5000/add -H "Content-Type: application/json" -d '{"num1":10,"num2":20}'
"""

# =====================================================================================
#  HOW TO RUN IN VS CODE
#    1. Open the "CSC-20 Addition of Two Numbers Python" folder.
#    2. Terminal > New Terminal, then:
#         python3 -m venv .venv            (once - makes a private Python environment)
#         source .venv/bin/activate        (macOS/Linux;  Windows: .venv\Scripts\activate)
#         python -m pip install -r requirements.txt   (once - installs Flask)
#    3. Ctrl/Cmd+Shift+P > "Python: Select Interpreter" > pick the .venv one.
#    4. Open app.py and click Run, or type:  python app.py
#    5. Open http://127.0.0.1:5000/add?num1=10&num2=20 in a browser -> {"num1":10.0,"num2":20.0,"result":30.0}
#    Stop the server with Ctrl+C in the terminal.
#
#  WEB CONCEPTS
#    - A "route" maps a URL path to a Python function (@app.route).
#    - GET sends data in the URL (?num1=10&num2=20); POST sends it in the request body (JSON).
#    - jsonify() turns Python values into a JSON response. 400 = client error, 500 = server error.
# =====================================================================================

from flask import Flask, jsonify, request                          # Flask = web framework; request = the incoming HTTP request

# Create the web app. Keep unexpected errors as HTTP responses so the JSON 500 handler runs.
app = Flask(__name__)                                              # the application OBJECT; __name__ tells Flask where this file is
app.config["PROPAGATE_EXCEPTIONS"] = False                         # send crashes to the 500 handler below instead of raising


# A quick browser check that confirms the local service is running.
@app.route("/", methods=["GET"])                                   # decorator: GET http://127.0.0.1:5000/ calls home()
def home():
    return "Flask Microservice is Running Successfully!"           # plain-text response


# A separate status route for the assignment's API test.
@app.route("/test", methods=["GET"])                               # GET /test
def test():
    return "API Test Successful! Flask is Ready."


# Accept two numbers from a URL query string (GET) or a JSON body (POST).
@app.route("/add", methods=["GET", "POST"])                        # /add accepts both GET and POST
def add_numbers():
    try:
        if request.method == "GET":                                # which HTTP method was used?
            # Example: /add?num1=10&num2=20
            num1 = float(request.args.get("num1"))                 # request.args = query-string values (text); float() converts
            num2 = float(request.args.get("num2"))                 # missing -> None -> float(None) raises TypeError
        else:                                                      # POST
            # Example JSON body: {"num1": 10, "num2": 20}
            data = request.get_json(silent=True)                   # parse the JSON body into a dict (None if invalid)
            num1 = float(data["num1"])                             # KeyError if the key is missing
            num2 = float(data["num2"])                             # ValueError if the value is not a number
    except (TypeError, ValueError, KeyError):
        # Missing fields, invalid JSON, and non-numeric values are client errors.
        return jsonify(error="Please provide valid num1 and num2."), 400   # (body, status code)

    # Return both inputs and their sum as a JSON response.
    return jsonify(num1=num1, num2=num2, result=num1 + num2)       # e.g. {"num1": 10.0, "num2": 20.0, "result": 30.0}


# Keep unexpected server failures in the JSON format used by this API.
@app.errorhandler(500)                                             # runs for any unhandled server error
def internal_server_error(_error):                                 # leading _ = parameter is not used
    return jsonify(error="An unexpected error occurred."), 500


if __name__ == "__main__":                                         # only when run directly (python app.py)
    # Start the local service at http://127.0.0.1:5000 for the tests above.
    app.run(host="127.0.0.1", port=5000, debug=True)               # debug=True: auto-reload on save + detailed errors
