
# =====================================================================================
#  app.py  -  Google Sheets Addition Logger (Flask web app + Google Sheets API)
# =====================================================================================
#  WHAT THIS PROGRAM DOES
#    Serves a web page with a form for two numbers. When the form is submitted (POST),
#    it adds the numbers, spells the result in English words, and appends one row
#    (time, date, first, second, result, words, client IP) to a Google Sheet.
#    Authentication uses a Google *service account* key file (credentials.json). Under
#    the hood the gspread library signs a JSON Web Token (JWT) with that key to prove
#    who it is to Google - see "JSON Web Token (JWT).pdf" in the parent folder.
#
#  HOW TO RUN IN VS CODE
#    1. Open the csc20-google-sheets-addition-logger folder.
#    2. Terminal > New Terminal:
#         python3 -m venv .venv  &&  source .venv/bin/activate     (Windows: .venv\Scripts\activate)
#         python -m pip install -r requirements.txt
#    3. Copy .env.example to .env and fill in SPREADSHEET_ID (the long id in the sheet URL).
#    4. Put your service-account key file here as credentials.json, and share the sheet
#       with the service account's e-mail as an Editor. NEVER commit .env or credentials.json.
#    5. Select the .venv interpreter (Cmd/Ctrl+Shift+P > Python: Select Interpreter),
#       then run:  python app.py   and open http://127.0.0.1:5000
#
#  OOP / WEB TALKING POINTS
#    - "app" is a Flask OBJECT; @app.route registers home() as the handler for "/".
#    - When the user clicks the submit button, the browser sends POST "/", Flask calls
#      home(), which reads request.form, computes, saves to the sheet, and re-renders the page.
#    - gspread objects: gc (client) -> spreadsheet -> worksheet; worksheet.append_row(...)
#      changes the remote sheet's state by adding a row.
# =====================================================================================

import os                                                          # read environment variables (os.getenv)
from datetime import datetime                                      # current date and time
from decimal import Decimal, InvalidOperation                      # exact decimal math (0.1 + 0.2 == 0.3)
from zoneinfo import ZoneInfo                                      # time zones (America/Los_Angeles)

import gspread                                                     # Google Sheets client library
from flask import Flask, request, render_template_string           # web framework pieces
from num2words import num2words                                    # 42 -> "forty-two"
from dotenv import load_dotenv                                     # loads KEY=value lines from the .env file

load_dotenv()                                                      # put .env values into the environment

app = Flask(__name__)                                              # create the web application object

SPREADSHEET_ID = os.getenv("SPREADSHEET_ID")                       # which spreadsheet to write to (None if missing)
WORKSHEET_NAME = os.getenv("WORKSHEET_NAME", "Addition Log")       # tab name; default "Addition Log"
CREDENTIALS_FILE = os.getenv(                                      # path to the service-account key file
    "GOOGLE_APPLICATION_CREDENTIALS",
    "credentials.json"                                             # default file name
)

TIME_ZONE = ZoneInfo("America/Los_Angeles")                        # log times in Pacific time


# Convert numbers into English words
# Input: a number (Decimal).  Returns: e.g. "Forty-two" or "Three point one four".
def number_to_words(number):
    number = Decimal(str(number))                                  # make sure we have an exact Decimal

    if number == number.to_integral_value():                       # is it a whole number (e.g. 42.0)?
        return num2words(int(number), lang="en").capitalize()      # "forty-two" -> "Forty-two"

    sign = "negative " if number < 0 else ""                       # remember the sign separately

    absolute_number = abs(number)                                  # work with the positive value
    integer_part = int(absolute_number)                            # 3.14 -> 3
    decimal_part = format(absolute_number, "f").split(".")[1]      # "3.14" -> ["3", "14"] -> "14"

    integer_words = num2words(integer_part, lang="en")             # 3 -> "three"

    decimal_words = " ".join(                                      # read each decimal digit separately:
        num2words(int(digit), lang="en")                           # "1" -> "one", "4" -> "four"
        for digit in decimal_part                                  # generator over the characters of "14"
    )                                                              # -> "one four"

    return (
        sign + integer_words + " point " + decimal_words           # "three point one four"
    ).capitalize()                                                 # first letter upper-case


# Connect to Google Sheets
# Returns: the worksheet object to append rows to. Creates the tab and header row if needed.
def connect_to_google_sheet():
    if not SPREADSHEET_ID:                                         # .env was not set up
        raise ValueError("SPREADSHEET_ID is missing in .env")

    gc = gspread.service_account(filename=CREDENTIALS_FILE)        # log in with the service-account key (JWT under the hood)

    spreadsheet = gc.open_by_key(SPREADSHEET_ID)                   # open the spreadsheet by its id

    try:
        worksheet = spreadsheet.worksheet(WORKSHEET_NAME)          # find the tab by name

    except gspread.WorksheetNotFound:                              # tab does not exist yet
        worksheet = spreadsheet.add_worksheet(                     # create it
            title=WORKSHEET_NAME,
            rows=1000,
            cols=7
        )

    if not worksheet.acell("A1").value:                            # cell A1 empty -> no header row yet
        worksheet.append_row([                                     # write the column headings
            "Time",
            "Date",
            "First Number",
            "Second Number",
            "Addition Result",
            "Result in Words",
            "Client IP Address"
        ])

    return worksheet                                               # ready to use


# Get client IP address
def get_client_ip():
    return request.remote_addr or "Unknown"                        # IP of the browser that sent the request


# HTML application interface
# This string is the whole web page. Parts to know:
#   <style> ... </style>       CSS: colours, spacing, button look
#   <form method="POST">        the two number inputs (name="first", name="second") + submit button;
#                               submitting sends POST "/" which runs home() below
#   {% if result is not none %} Jinja template block: only shown after a successful calculation;
#                               {{ first }}, {{ result }} ... are filled in by render_template_string
#   {% if error %}              shows the red error box when something went wrong
HTML_PAGE = """
<!DOCTYPE html>
<html>
<head>
    <title>Google Addition Logger</title>

    <style>
        body {
            font-family: Arial;
            background: #f0f2f5;
            padding: 40px;
        }

        .container {
            max-width: 500px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 12px #ccc;
        }

        h2 {
            text-align: center;
            color: #174ea6;
        }

        input {
            width: 95%;
            padding: 12px;
            margin: 10px 0 20px;
            font-size: 16px;
        }

        button {
            width: 100%;
            padding: 14px;
            background: #174ea6;
            color: white;
            border: none;
            font-size: 17px;
            cursor: pointer;
        }

        .message {
            margin-top: 20px;
            padding: 15px;
            background: #e8f5e9;
            border-radius: 6px;
        }

        .error {
            background: #ffebee;
        }
    </style>
</head>

<body>

<div class="container">
    <h2>Python Addition Logger</h2>

    <form method="POST">

        <label>First Number:</label>
        <input type="number" step="any"
               name="first" required>

        <label>Second Number:</label>
        <input type="number" step="any"
               name="second" required>

        <button type="submit">
            Calculate and Save to Google Sheets
        </button>

    </form>

    {% if result is not none %}

    <div class="message">

        <h3>Calculation Result</h3>

        <p>First Number: {{ first }}</p>
        <p>Second Number: {{ second }}</p>
        <p>Result: <strong>{{ result }}</strong></p>
        <p>Result in Words: {{ words }}</p>
        <p>Client IP: {{ ip }}</p>
        <p>{{ message }}</p>

    </div>

    {% endif %}

    {% if error %}

    <div class="message error">
        {{ error }}
    </div>

    {% endif %}

</div>

</body>
</html>
"""


# Main application route
# GET  "/" -> just show the empty form.
# POST "/" -> (form submitted) calculate, save to Google Sheets, show the result.
@app.route("/", methods=["GET", "POST"])
def home():

    result = None                                                  # start with nothing to show
    first = None
    second = None
    words = None
    ip = None
    message = None
    error = None

    if request.method == "POST":                                   # the user clicked the submit button

        try:
            first = Decimal(request.form["first"])                 # form field "first" (text) -> Decimal
            second = Decimal(request.form["second"])               # form field "second" -> Decimal

            if not first.is_finite() or not second.is_finite():    # reject "Infinity" / "NaN"
                raise ValueError("Please enter finite numbers.")

            result = first + second                                # THE ADDITION

            words = number_to_words(result)                        # e.g. "Thirty"

            now = datetime.now(TIME_ZONE)                          # current Pacific time

            current_time = now.strftime("%H:%M:%S")                # e.g. "14:05:09"
            current_date = now.strftime("%Y-%m-%d")                # e.g. "2026-12-15"

            ip = get_client_ip()                                   # who submitted the form

            worksheet = connect_to_google_sheet()                  # log in and open the tab

            row = [                                                # one row = 7 cells, in header order
                current_time,
                current_date,
                str(first),
                str(second),
                str(result),
                words,
                ip
            ]

            worksheet.append_row(                                  # add the row under the last one
                row,
                value_input_option="RAW"                           # store exactly as given (no formula parsing)
            )

            message = "Successfully saved to Google Sheets!"

        except (InvalidOperation, ValueError) as e:                # bad number or missing SPREADSHEET_ID
            error = str(e)

        except Exception as e:                                     # anything else (network, permissions, bad key file)
            app.logger.exception("Failed to save calculation")     # full details go to the terminal log
            error = "Unable to save to Google Sheets. Check configuration."

    return render_template_string(                                 # fill the {{ }} placeholders and send the page
        HTML_PAGE,
        result=result,
        first=first,
        second=second,
        words=words,
        ip=ip,
        message=message,
        error=error
    )


# Run Flask application
if __name__ == "__main__":                                         # only when started with "python app.py"
    app.run(
        host="127.0.0.1",                                          # only reachable from this computer
        port=5000,                                                 # http://127.0.0.1:5000
        debug=False
    )
