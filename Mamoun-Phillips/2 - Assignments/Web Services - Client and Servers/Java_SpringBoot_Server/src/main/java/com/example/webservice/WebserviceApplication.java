/*
 * WebserviceApplication - the same /add web service in Java Spring Boot, on port 3000
 * (set in application.properties). GET /add uses the query string; POST /add takes a JSON body.
 * Spring turns the Result record into the JSON reply.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/Java_SpringBoot_Server"
 *   mvn spring-boot:run
 * (Needs Maven once: brew install maven)
 */

package com.example.webservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication                                         // the app's starting point
@RestController                                                // also answers web requests
public class WebserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebserviceApplication.class, args);  // start Spring and the web server
    }

    // Browser health check: GET /
    @GetMapping("/")
    public String home() {
        return "Java Spring Boot Web Service is Running! Use /add to perform addition.";
    }

    // GET /add?firstNumber=10&secondNumber=20&comment=Hello
    @GetMapping("/add")
    public Result addGet(
            @RequestParam double firstNumber,                  // required (400 if missing)
            @RequestParam double secondNumber,
            @RequestParam(defaultValue = "") String comment) {  // optional, "" if not given
        return new Result(firstNumber, secondNumber,           // Spring sends this back as JSON
                firstNumber + secondNumber, comment);
    }

    // POST /add: request body is JSON
    @PostMapping("/add")
    public Result addPost(@RequestBody InputData data) {       // the JSON body becomes an InputData object
        return new Result(data.firstNumber(), data.secondNumber(),
                data.firstNumber() + data.secondNumber(), data.comment());
    }

    public record InputData(double firstNumber, double secondNumber, String comment) {}  // shape of the POST body
    public record Result(double firstNumber, double secondNumber, double sum, String comment) {}  // shape of the JSON reply
}
