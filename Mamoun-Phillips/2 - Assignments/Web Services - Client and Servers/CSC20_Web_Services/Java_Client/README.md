# Java HTTP Client (GET and POST)

Requires Java 11 or newer.

Before running the client, start **one** compatible server on `127.0.0.1:3000`:
- Python Flask server, or
- Java Spring Boot server.

The client calls `/add` using GET and POST and prints each response.

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open `JavaWebServiceClient.java`, and click **Run** above `main`. Or in the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/CSC20_Web_Services/Java_Client"
javac -d out *.java
java -cp out JavaWebServiceClient
```

Start one of the servers first (Python Flask, Spring Boot or TypeScript), all on port 3000.
<!-- vscode-run:end -->
