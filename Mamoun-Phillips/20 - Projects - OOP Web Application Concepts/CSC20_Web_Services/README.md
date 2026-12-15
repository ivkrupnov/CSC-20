# CSC 20 | Run the Java Client against any of the Servers for Web Services

The Java client sends `10`, `20`, and `Hello from Java client` to the Python Flask
server at `http://127.0.0.1:3000/add`. Flask adds the two numbers and returns the
inputs, their sum, and the comment as JSON.

| Request | How Java sends the inputs | HTTP status | Sum returned |
| --- | --- | --- | --- |
| GET /add | Query parameters in the URL | 200 | 30.0 |
| POST /add | JSON in the request body | 200 | 30.0 |

Both responses included the original comment. [View the captured terminal output](execution-output.txt)
for the Java responses and matching Flask request log. The local debugger PIN is omitted.

## Run in VS Code

Install Python 3 with `pip` and `venv`, and a JDK version 11 or newer with
`java` and `javac` on your PATH. Extract the ZIP before opening `CSC20.code-workspace`.
The workspace opens both project folders. If VS Code opens in Restricted Mode,
you can use the two-terminal instructions below in your system terminal.

Choose **Terminal → Run Task** for each step.

- **1. Set up Flask** creates a virtual environment and installs Flask. Wait for
   installation to finish. Do this once per extracted copy.
- **2. Start Flask** runs the server. Leave it running when you see
   `Running on http://127.0.0.1:3000`. You can also open [the home page](http://127.0.0.1:3000/)
   to check that Flask is ready.
- **3. Run Java client** compiles the client and sends both requests. Check for
   `HTTP 200` and `"sum": 30.0` in each response.

To stop the server, select its terminal and press **Ctrl+C**.

## Run from two terminals

Start both terminals in the extracted `CSC20_Web_Services` folder.

### Terminal 1 — Flask server

On macOS or Linux, run these commands.

```sh
cd Python_Flask_Server
python3 -m venv .venv
.venv/bin/python -m pip install -r requirements.txt
.venv/bin/python app.py
```

On Windows, use PowerShell.

```powershell
cd Python_Flask_Server
py -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe app.py
```

### Terminal 2 — Java client

Once the server is ready, run these commands on either platform.

```sh
cd Java_Client
javac JavaWebServiceClient.java
java JavaWebServiceClient
```

If the client reports a connection error, check that Flask is still running on
port 3000. If Flask says the port is in use, stop the previous server before
starting another copy.

## Source files

The two Canvas archives were `Java_Client.zip` and `Python_Flask_Server.zip`.
`JavaWebServiceClient.java`, `app.py`, and the two original project READMEs are
unchanged. In `requirements.txt`, the literal characters `\n` after `Flask` were
replaced with a line break so pip could install the package.
