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

<!-- vscode-run:start -->
## Run in VS Code

1. Install Node.js. **File > Open Folder...** and open this folder (the one with `package.json`).
2. In the terminal, run each of these in order:

   ```sh
   npm install
   npm start
   ```

3. Leave it running. It serves <http://127.0.0.1:3000>. Test it with <http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello> or the Java client in `../CSC20_Web_Services/Java_Client`.
4. Stop it with Ctrl+C.

See also the [VS Code guide](../../VSCODE_GUIDE.md).
<!-- vscode-run:end -->
