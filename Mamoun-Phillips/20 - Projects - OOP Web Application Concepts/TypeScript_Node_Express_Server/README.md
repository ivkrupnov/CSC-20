# TypeScript + Node.js + Express REST Server

Requires Node.js.

## Install and run
```bash
npm install
npm start
```
Server: http://127.0.0.1:3000/

GET browser test:
http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello

POST: `http://127.0.0.1:3000/add`, JSON body:
```json
{"firstNumber":10,"secondNumber":20,"comment":"Hello from POST"}
```
