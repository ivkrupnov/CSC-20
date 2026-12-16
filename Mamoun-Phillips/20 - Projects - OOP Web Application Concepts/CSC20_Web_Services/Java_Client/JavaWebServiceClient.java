/*
 * =====================================================================================
 *  JavaWebServiceClient.java  -  Java program that CALLS a web service (client side)
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Sends the numbers 10 and 20 plus a comment to a server's /add endpoint twice:
 *      1) as a GET request  (data in the URL query string)
 *      2) as a POST request (data in a JSON body)
 *    and prints each HTTP status code and response body. The server (Flask, Spring Boot,
 *    or TypeScript/Express) does the adding and replies with JSON.
 *
 *  HOW TO RUN IN VS CODE  (a server must be running first!)
 *    Easiest: File > Open Workspace from File... -> CSC20_Web_Services/CSC20.code-workspace
 *      Terminal > Run Task... -> "1. Set up Flask" (once), then "2. Start Flask",
 *      then "3. Run Java client".
 *    Manual: start ../Python_Flask_Server/app.py (port 3000), then open this folder,
 *      open JavaWebServiceClient.java and click "Run" above main().
 *    TERMINAL (this folder):  javac JavaWebServiceClient.java   then   java JavaWebServiceClient
 *    No server running -> you will see "GET error: ..." and "POST error: ..." (connection refused).
 *
 *  WEB CONCEPTS
 *    GET  http://127.0.0.1:3000/add?firstNumber=10.0&secondNumber=20.0&comment=Hello+from+Java+client
 *    POST http://127.0.0.1:3000/add   body: {"firstNumber":10.0,"secondNumber":20.0,"comment":"Hello from Java client"}
 *    Expected reply: {"comment":"...","firstNumber":10.0,"secondNumber":20.0,"sum":30.0}  (HTTP 200)
 * =====================================================================================
 */
import java.net.URI;                                               // represents a web address
import java.net.URLEncoder;                                        // makes text safe to put in a URL (spaces -> +)
import java.net.http.HttpClient;                                   // object that sends HTTP requests (Java 11+)
import java.net.http.HttpRequest;                                  // one request: URL, method, headers, body
import java.net.http.HttpResponse;                                 // the server's reply: status code + body
import java.nio.charset.StandardCharsets;                          // UTF-8 character set constant

public class JavaWebServiceClient {
    // Assumes a server listening on this host/port with /add
    private static final String BASE_URL = "http://127.0.0.1:3000"; // 127.0.0.1 = this computer, port 3000
    private static final HttpClient client = HttpClient.newHttpClient(); // one shared client object, reused for both calls

    // Sends values via GET query parameters
    // Inputs: two numbers and a comment.  Prints the server's reply.
    public static void sendDataGet(double firstNumber, double secondNumber, String comment) {
        try {
            String encodedComment = URLEncoder.encode(comment, StandardCharsets.UTF_8); // "Hello from" -> "Hello+from"
            String url = BASE_URL + "/add?firstNumber=" + firstNumber             // build the full URL with
                    + "&secondNumber=" + secondNumber + "&comment=" + encodedComment; // ?key=value&key=value pairs

            HttpRequest request = HttpRequest.newBuilder()         // BUILDER pattern: set options step by step
                    .uri(URI.create(url))                          // where to send it
                    .GET().build();                                // HTTP method GET, then create the request object

            HttpResponse<String> response = client.send(request,  // send and WAIT for the reply (synchronous)
                    HttpResponse.BodyHandlers.ofString());         // read the reply body as a String
            System.out.println("\n===== GET RESPONSE (HTTP " + response.statusCode() + ") ====="); // 200 = OK, 400 = bad input
            System.out.println(response.body());                   // the JSON text from the server
        } catch (Exception e) {                                    // e.g. server not running -> ConnectException
            System.err.println("GET error: " + e.getMessage());
        }
    }

    // Sends values via POST JSON body
    // Inputs: two numbers and a comment.  Prints the server's reply.
    public static void sendDataPost(double firstNumber, double secondNumber, String comment) {
        try {
            String json = "{\"firstNumber\":" + firstNumber        // build the JSON text by hand;
                    + ",\"secondNumber\":" + secondNumber          // \" is a double-quote character inside a Java string
                    + ",\"comment\":\"" + escapeJson(comment) + "\"}"; // escape the comment so it is valid JSON

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/add"))            // same endpoint, no query string
                    .header("Content-Type", "application/json")   // tell the server the body is JSON
                    .POST(HttpRequest.BodyPublishers.ofString(json)) // HTTP method POST with the JSON as the body
                    .build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());
            System.out.println("\n===== POST RESPONSE (HTTP " + response.statusCode() + ") =====");
            System.out.println(response.body());
        } catch (Exception e) {
            System.err.println("POST error: " + e.getMessage());
        }
    }

    // Makes text safe to put inside a JSON string: escape backslashes, quotes, and line breaks.
    private static String escapeJson(String text) {
        return text.replace("\\", "\\\\")                          // one backslash  -> two backslashes (do this FIRST)
                .replace("\"", "\\\"")                             // double quote   -> backslash + quote
                .replace("\n", "\\n")                              // newline char   -> the two characters \ n
                .replace("\r", "\\r");                             // carriage return -> \ r
    }

    public static void main(String[] args) {
        double firstNumber = 10;                                   // test inputs
        double secondNumber = 20;
        String comment = "Hello from Java client";

        // Run either Flask or Spring server at 127.0.0.1:3000 before testing.
        sendDataGet(firstNumber, secondNumber, comment);           // call #1: GET
        sendDataPost(firstNumber, secondNumber, comment);          // call #2: POST
    }
}
