# Java Spring Boot REST Server

Requires Java 17+ and Maven (or run via an IDE with Maven support).

## Run
From this directory:
```bash
mvn spring-boot:run
```
Server: http://127.0.0.1:3000/

## GET browser test
http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello

## POST test (Postman)
POST `http://127.0.0.1:3000/add`, Body > raw > JSON:
```json
{
  "firstNumber": 100,
  "secondNumber": 250,
  "comment": "Hello from POST"
}
```

<!-- vscode-run:start -->
## Run in VS Code

1. Install a JDK 17+ and Maven, plus the **Extension Pack for Java** (optionally the **Spring Boot Extension Pack**).
2. **File > Open Folder...** and open this folder (the one with `pom.xml`). VS Code imports it as a Maven project, which can take a minute the first time.
3. Open `src/main/java/com/example/webservice/WebserviceApplication.java` and click **Run** above `main`, or run `mvn spring-boot:run` in the terminal.
4. When the log says the server started on port 3000, open <http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello> or run the Java client in `../CSC20_Web_Services/Java_Client`.
5. Stop it with the red square or Ctrl+C.

See also the [VS Code guide](../../VSCODE_GUIDE.md).
<!-- vscode-run:end -->
