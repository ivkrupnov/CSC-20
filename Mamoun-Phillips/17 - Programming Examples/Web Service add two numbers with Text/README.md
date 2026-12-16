# Web Service add two numbers with Text

A Flask endpoint, `POST /add`, inside a notebook. It takes `number1`, `number2`, and `message` as JSON and returns their sum and a timestamped message. Invalid input returns HTTP 400. [request.json](request.json) holds a sample request. The same notebook is also in folder 20.

<!-- vscode-run:start -->
## Run in VS Code

1. Install the **Python** and **Jupyter** extensions, then run `pip install flask` in the terminal.
2. **File > Open Folder...** and open this folder.
3. Open `Adding2NumbersWith Message.ipynb`, choose a Python 3 kernel, and run the Flask cell. It keeps running and serves <http://127.0.0.1:5000>.
4. In a terminal in this folder, send the sample request:

   ```sh
   curl -i --json @request.json http://127.0.0.1:5000/add
   ```

   The reply is JSON with `number1` 7, `number2` 2, `answer` 9, and a timestamped `message`.
5. Stop the server with the notebook's **Interrupt** (square) button.

See also the [VS Code guide](../../VSCODE_GUIDE.md).
<!-- vscode-run:end -->
