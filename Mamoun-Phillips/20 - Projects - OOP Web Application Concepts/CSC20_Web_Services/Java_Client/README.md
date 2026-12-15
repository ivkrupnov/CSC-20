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
