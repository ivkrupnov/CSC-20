# CSC-20 Addition of Two Numbers Python

- [`addition.py`](addition.py): console calculator. Type two whole numbers, then `add`, `subtract`, `multiply` or `divide`.
- [`additionGUI.py`](additionGUI.py): the same calculator in a Tkinter window. It reuses the functions in `addition.py`.
- [`app.py`](app.py): Flask web service. `/add` returns the sum of `num1` and `num2` as JSON (GET or POST).
- [`app_webpage.py`](app_webpage.py): the older Flask version with a calculator page at `/calculator` ([`templates/index.html`](templates/index.html)) and a JSON API at `/api/add`. Same port as `app.py`, so run one at a time.

<!-- vscode-run:start -->
## Run

Open a `.py` file in VS Code, pick the **.venv** interpreter (bottom right), and click the **Run** (play) button at the top right. Or in the terminal, from the CSC-20 folder:

```sh
source .venv/bin/activate
cd "Mamoun-Phillips/2 - Assignments/Add Two Numbers - Java and Python/CSC-20 Addition of Two Numbers Python"
python addition.py
python additionGUI.py
python app.py
python app_webpage.py
```

Test `app.py` from a second terminal: `curl "http://127.0.0.1:5000/add?num1=10&num2=20"`. Tkinter on Homebrew Python needs `brew install python-tk` once. One-time `.venv` setup, from the CSC-20 folder:

```sh
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```
<!-- vscode-run:end -->
