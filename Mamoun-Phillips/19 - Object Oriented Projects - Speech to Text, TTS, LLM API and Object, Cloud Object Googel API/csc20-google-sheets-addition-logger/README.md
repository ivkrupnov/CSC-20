# Google Sheets Addition Logger

This [Flask application](app.py) adds two numbers, spells out the result, and appends the calculation to Google Sheets. Each row includes the time, date, inputs, result, result in words, and client IP address.

Install the [dependencies](requirements.txt) with `python3 -m pip install -r requirements.txt`. Copy [.env.example](.env.example) to `.env` and set the spreadsheet ID, worksheet name, and path to the service account credentials. Give the service account editor access to the sheet. Keep `.env` and the credentials file local.

Run `python3 app.py` and open the local URL printed by Flask.

[Course handout](../Python%20Application_%20Google%20Sheets%20Addition%20Logger.pdf) · [Original repository and setup guide](https://github.com/ivkrupnov/csc20-google-sheets-addition-logger)
