# Google Sheets Addition Logger

This [Flask application](app.py) adds two numbers, spells out the result, and appends the calculation to Google Sheets. Each row includes the time, date, inputs, result, result in words, and client IP address.

Copy [.env.example](.env.example) to `.env` and set the spreadsheet ID, worksheet name, and path to the service account credentials. Give the service account editor access to the sheet. Keep `.env` and the credentials file local.

[Course handout](../Python%20Application_%20Google%20Sheets%20Addition%20Logger.pdf) · [Original repository and setup guide](https://github.com/ivkrupnov/csc20-google-sheets-addition-logger)

<!-- vscode-run:start -->
## Run

After the one-time `.venv` setup in `requirements.txt` at the CSC-20 folder:

```sh
source .venv/bin/activate
cd "Mamoun-Phillips/19 - Object Oriented Projects - Speech to Text, TTS, LLM API and Object, Cloud Object Googel API/csc20-google-sheets-addition-logger"
cp .env.example .env
python app.py
```

Fill in `.env` and add the service-account JSON key before the first run. Never commit either; both are git-ignored.
<!-- vscode-run:end -->
