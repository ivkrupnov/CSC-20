# Google Sheets Addition Logger

This [Flask application](app.py) adds two numbers, spells out the result, and appends the calculation to Google Sheets. Each row includes the time, date, inputs, result, result in words, and client IP address.

Install the [dependencies](requirements.txt) with `python3 -m pip install -r requirements.txt`. Copy [.env.example](.env.example) to `.env` and set the spreadsheet ID, worksheet name, and path to the service account credentials. Give the service account editor access to the sheet. Keep `.env` and the credentials file local.

Run `python3 app.py` and open the local URL printed by Flask.

[Course handout](../Python%20Application_%20Google%20Sheets%20Addition%20Logger.pdf) · [Original repository and setup guide](https://github.com/ivkrupnov/csc20-google-sheets-addition-logger)

<!-- vscode-run:start -->
## Run in VS Code

1. **File > Open Folder...** and open this folder. Install the **Python** extension.
2. In the terminal, run each of these in order:

   ```sh
   python3 -m venv .venv
   source .venv/bin/activate
   pip install -r requirements.txt
   cp .env.example .env
   ```

3. Fill in `.env` (spreadsheet ID, worksheet name, credentials path) and place your service-account JSON key where `.env` points. Never commit `.env` or the key. Both are git-ignored.
4. Select the `.venv` interpreter, open `app.py`, and click **Run Python File**. Then open the URL Flask prints (for example <http://127.0.0.1:5000>).

See also the [VS Code guide](../../VSCODE_GUIDE.md).
<!-- vscode-run:end -->
