# Java HTTP Client (GET and POST)

Requires Java 11 or newer.

## Compile
```bash
javac JavaWebServiceClient.java
```

## Run
```bash
java JavaWebServiceClient
```

Before running the client, start **one** compatible server on `127.0.0.1:3000`:
- Python Flask server, or
- Java Spring Boot server.

The client calls `/add` using GET and POST and prints each response.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Java_Client`. Open only this folder, not the folder above it.
3. Open `JavaWebServiceClient.java` and click **Run** above `public static void main` (or press **F5**).
4. The output appears in the **TERMINAL** panel (or the **DEBUG CONSOLE**). No input is needed.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out *.java
java -cp out JavaWebServiceClient
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
