/*
 * JavaWebServiceClient - the CLIENT: calls a web service's /add endpoint twice,
 * first as GET (data in the URL) and then as POST (data as a JSON body), and prints each reply.
 * Start a server on port 3000 first (the Flask server or the Express server).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/CSC20_Web_Services/Java_Client"
 *   javac -d out *.java
 *   java -cp out JavaWebServiceClient
 */

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class JavaWebServiceClient {
    // Assumes a server listening on this host/port with /add
    private static final String BASE_URL = "http://127.0.0.1:3000";  // 127.0.0.1 = this computer
    private static final HttpClient client = HttpClient.newHttpClient();  // one client, reused for both calls

    // Sends values via GET query parameters
    public static void sendDataGet(double firstNumber, double secondNumber, String comment) {
        try {
            String encodedComment = URLEncoder.encode(comment, StandardCharsets.UTF_8);  // "Hello from" -> "Hello+from"
            String url = BASE_URL + "/add?firstNumber=" + firstNumber
                    + "&secondNumber=" + secondNumber + "&comment=" + encodedComment;

            HttpRequest request = HttpRequest.newBuilder()     // builder: set the options step by step
                    .uri(URI.create(url))
                    .GET().build();

            HttpResponse<String> response = client.send(request,  // send and wait for the reply
                    HttpResponse.BodyHandlers.ofString());
            System.out.println("\n===== GET RESPONSE (HTTP " + response.statusCode() + ") =====");  // 200 = OK, 400 = bad input
            System.out.println(response.body());
        } catch (Exception e) {                                // e.g. the server is not running
            System.err.println("GET error: " + e.getMessage());
        }
    }

    // Sends values via POST JSON body
    public static void sendDataPost(double firstNumber, double secondNumber, String comment) {
        try {
            String json = "{\"firstNumber\":" + firstNumber    // JSON built by hand (\" = a quote inside a Java string)
                    + ",\"secondNumber\":" + secondNumber
                    + ",\"comment\":\"" + escapeJson(comment) + "\"}";

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/add"))
                    .header("Content-Type", "application/json")  // tell the server the body is JSON
                    .POST(HttpRequest.BodyPublishers.ofString(json))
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
        return text.replace("\\", "\\\\")                      // backslashes first
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    public static void main(String[] args) {
        double firstNumber = 10;
        double secondNumber = 20;
        String comment = "Hello from Java client";

        // Run either Flask or Spring server at 127.0.0.1:3000 before testing.
        sendDataGet(firstNumber, secondNumber, comment);       // call 1: GET
        sendDataPost(firstNumber, secondNumber, comment);      // call 2: POST
    }
}
