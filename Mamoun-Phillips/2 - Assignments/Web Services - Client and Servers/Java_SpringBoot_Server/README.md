# Java Spring Boot REST Server

Requires Java 17+ and Maven (or run via an IDE with Maven support).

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
## Run

Needs Maven once: `brew install maven`. In the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/Java_SpringBoot_Server"
mvn spring-boot:run
```

Test from a second terminal: `curl "http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello"`
<!-- vscode-run:end -->
