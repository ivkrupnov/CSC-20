# Python Flask REST Server

## Install
```bash
python -m pip install -r requirements.txt
```

## Run
```bash
python app.py
```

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
