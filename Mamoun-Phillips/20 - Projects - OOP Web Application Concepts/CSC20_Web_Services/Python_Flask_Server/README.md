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

<!-- vscode-run:start -->
## Run in VS Code

1. **File > Open Folder...** and open this folder. Install the **Python** extension.
2. In the terminal, run each of these in order:

   ```sh
   python3 -m venv .venv
   source .venv/bin/activate
   pip install -r requirements.txt
   ```

3. Select the `.venv` interpreter, open `app.py`, and click **Run Python File**. Leave it running. It serves <http://127.0.0.1:3000>.
4. Test it in a browser with <http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello>, or run the Java client in `../Java_Client`.

To run the server and client together, open `../CSC20.code-workspace` and use **Terminal > Run Task**.

See also the [VS Code guide](../../../VSCODE_GUIDE.md).
<!-- vscode-run:end -->
