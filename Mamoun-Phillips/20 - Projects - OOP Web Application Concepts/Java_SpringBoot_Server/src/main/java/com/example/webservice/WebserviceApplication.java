/*
 * =====================================================================================
 *  WebserviceApplication.java  -  the same /add web service written in Java Spring Boot
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Starts a web server (embedded Tomcat, port 8080 by default) with:
 *      GET  /                                      -> "Running" message
 *      GET  /add?firstNumber=10&secondNumber=20&comment=Hello   -> JSON result
 *      POST /add   body {"firstNumber":10,"secondNumber":20,"comment":"Hello"} -> JSON result
 *    Spring automatically turns the returned Result record into JSON.
 *
 *  HOW TO RUN IN VS CODE  (needs Maven: brew install maven, or VS Code "Extension Pack for Java")
 *    1. Open the Java_SpringBoot_Server folder (the one with pom.xml).
 *    2. Open this file and click "Run" above main()  -  VS Code downloads Spring the first time.
 *       or Terminal:  mvn spring-boot:run
 *    3. Browser: http://127.0.0.1:8080/add?firstNumber=10&secondNumber=20&comment=Hello
 *    To use it with the Java client (which calls port 3000), run instead:
 *       mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=3000
 *
 *  OOP / ANNOTATION CONCEPTS
 *    @SpringBootApplication  - marks the starting class; turns on auto-configuration.
 *    @RestController         - every method's return value is sent back as the HTTP body (JSON).
 *    @GetMapping/@PostMapping- connect a URL + HTTP method to a Java method.
 *    @RequestParam           - read a value from the query string (?firstNumber=10).
 *    @RequestBody            - turn the JSON body into a Java object (InputData).
 *    record                  - a short immutable data class: fields + constructor + getters.
 * =====================================================================================
 */
package com.example.webservice;                                    // package = folder path src/main/java/com/example/webservice

import org.springframework.boot.SpringApplication;                 // starts the Spring application
import org.springframework.boot.autoconfigure.SpringBootApplication; // the @SpringBootApplication annotation
import org.springframework.web.bind.annotation.*;                  // @RestController, @GetMapping, @PostMapping, ...

@SpringBootApplication                                             // this class is the app's starting point
@RestController                                                    // this class also handles web requests
public class WebserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebserviceApplication.class, args);  // boot Spring + start the web server
    }

    // Browser health check: GET /
    @GetMapping("/")                                               // GET http://127.0.0.1:8080/
    public String home() {
        return "Java Spring Boot Web Service is Running! Use /add to perform addition.";
    }

    // GET /add?firstNumber=10&secondNumber=20&comment=Hello
    @GetMapping("/add")
    public Result addGet(
            @RequestParam double firstNumber,                      // required query parameter (400 if missing)
            @RequestParam double secondNumber,                     // required query parameter
            @RequestParam(defaultValue = "") String comment) {     // optional; "" if not given
        return new Result(firstNumber, secondNumber,               // create a Result object ...
                firstNumber + secondNumber, comment);              // ... Spring sends it back as JSON
    }

    // POST /add: request body is JSON
    @PostMapping("/add")
    public Result addPost(@RequestBody InputData data) {           // Spring converts the JSON body into an InputData object
        return new Result(data.firstNumber(), data.secondNumber(), // record getters have the field names: firstNumber()
                data.firstNumber() + data.secondNumber(), data.comment());
    }

    public record InputData(double firstNumber, double secondNumber, String comment) {}              // shape of the POST body
    public record Result(double firstNumber, double secondNumber, double sum, String comment) {}     // shape of the JSON reply
}
