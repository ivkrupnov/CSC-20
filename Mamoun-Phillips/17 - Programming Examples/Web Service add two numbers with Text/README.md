# Web Service add two numbers with Text

A Flask endpoint, `POST /add`, inside a notebook. It takes `number1`, `number2`, and `message` as JSON and returns their sum and a timestamped message. Invalid input returns HTTP 400. [request.json](request.json) holds a sample request. The same notebook is also in folder 20.

<!-- vscode-run:start -->
## Run

Open the notebook, pick the **.venv** kernel, and run the Flask cell (it keeps running). Then test it from a second terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/17 - Programming Examples/Web Service add two numbers with Text"
curl -i --json @request.json http://127.0.0.1:5000/add
```

One-time Python setup, in the terminal from the CSC-20 folder:

```sh
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```
<!-- vscode-run:end -->
