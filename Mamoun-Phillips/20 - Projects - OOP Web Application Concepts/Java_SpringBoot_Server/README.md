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
