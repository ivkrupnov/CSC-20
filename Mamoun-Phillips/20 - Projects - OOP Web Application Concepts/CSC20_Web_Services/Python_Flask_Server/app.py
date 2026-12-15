from flask import Flask, request, jsonify

app = Flask(__name__)

# ROOT PATH: browser health check
# GET http://127.0.0.1:3000/
@app.route("/", methods=["GET"])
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
        firstNumber = request.args.get("firstNumber")
        secondNumber = request.args.get("secondNumber")
        comment = request.args.get("comment", "")
    else:
        data = request.get_json(silent=True)
        if data is None:
            return jsonify({"error": "Please send valid JSON data."}), 400
        firstNumber = data.get("firstNumber")
        secondNumber = data.get("secondNumber")
        comment = data.get("comment", "")

    if firstNumber is None or secondNumber is None:
        return jsonify({"error": "Please provide firstNumber and secondNumber."}), 400

    try:
        firstNumber = float(firstNumber)
        secondNumber = float(secondNumber)
    except (ValueError, TypeError):
        return jsonify({"error": "Both numbers must be valid numeric values."}), 400

    return jsonify({
        "firstNumber": firstNumber,
        "secondNumber": secondNumber,
        "sum": firstNumber + secondNumber,
        "comment": comment
    })

if __name__ == "__main__":
    # Development server; debug mode is not for production.
    app.run(host="127.0.0.1", port=3000, debug=True)
