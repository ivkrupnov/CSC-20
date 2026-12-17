# TypeScript + Node.js + Express REST Server

Requires Node.js.

Server: http://127.0.0.1:3000/

GET browser test:
http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello

POST: `http://127.0.0.1:3000/add`, JSON body:
```json
{"firstNumber":10,"secondNumber":20,"comment":"Hello from POST"}
```

<!-- vscode-run:start -->
## Run

Needs Node.js. In the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/TypeScript_Node_Express_Server"
npm install
npm start
```

Test from a second terminal: `curl "http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello"`
<!-- vscode-run:end -->
