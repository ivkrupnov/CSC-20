# Google Sheets Addition Logger

A [Flask web page](app.py) that adds two numbers, writes the result in words (60 -> "Sixty"), and appends the calculation to a Google Sheet, logging in with a Google Cloud service account. Each row has the time, date, both numbers, the result, the result in words, and the client IP. The math uses `Decimal`, and times are Pacific (`America/Los_Angeles`).

[Course handout](Python%20Application_%20Google%20Sheets%20Addition%20Logger.pdf) · [Submission PDF](docs/CSC20_Google_Sheets_Addition_Logger_Submission.pdf) · Screenshots: [the app](docs/screenshots/application.png), [the spreadsheet](docs/screenshots/spreadsheet.png)

## One-time Google setup

1. Create a Google Cloud service account and enable the Google Sheets API for its project.
2. Download a JSON key for that service account and save it in this folder as `credentials.json`.
3. Create or choose a Google spreadsheet and share it with the service account's email address as an **Editor**.
4. Copy `.env.example` to `.env` and put the ID from the spreadsheet's URL in `SPREADSHEET_ID`.

| Variable | Purpose | Default |
| --- | --- | --- |
| `SPREADSHEET_ID` | Spreadsheet ID from its URL | required |
| `WORKSHEET_NAME` | Worksheet (tab) name; created if missing | `Addition Log` |
| `GOOGLE_APPLICATION_CREDENTIALS` | Path to the service-account JSON key | `credentials.json` |

<!-- vscode-run:start -->
## Run

After the one-time `.venv` setup in `requirements.txt` at the CSC-20 folder:

```sh
source .venv/bin/activate
cd "Mamoun-Phillips/2 - Assignments/Google Sheets Addition Logger"
cp .env.example .env
python app.py
```

Fill in `.env` and add the service-account JSON key before the first run. Never commit either; both are git-ignored.
<!-- vscode-run:end -->
