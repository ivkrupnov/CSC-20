# Python Flask REST Server

## Browser tests
- Health check: http://127.0.0.1:3000/
- GET: http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello

## POST test (Postman)
POST `http://127.0.0.1:3000/add`, Body > raw > JSON:
```json
{
  "firstNumber": 10,
  "secondNumber": 20,
  "comment": "Hello from Postman"
}
```

<!-- vscode-run:start -->
## Run

After the one-time `.venv` setup in `requirements.txt` at the CSC-20 folder:

```sh
source .venv/bin/activate
cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/CSC20_Web_Services/Python_Flask_Server"
python app.py
```

Test from a second terminal: `curl "http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello"`
<!-- vscode-run:end -->
