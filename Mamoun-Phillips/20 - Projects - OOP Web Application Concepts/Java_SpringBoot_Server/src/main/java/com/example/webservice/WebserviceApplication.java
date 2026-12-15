package com.example.webservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class WebserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebserviceApplication.class, args);
    }

    // Browser health check: GET /
    @GetMapping("/")
    public String home() {
        return "Java Spring Boot Web Service is Running! Use /add to perform addition.";
    }

    // GET /add?firstNumber=10&secondNumber=20&comment=Hello
    @GetMapping("/add")
    public Result addGet(
            @RequestParam double firstNumber,
            @RequestParam double secondNumber,
            @RequestParam(defaultValue = "") String comment) {
        return new Result(firstNumber, secondNumber,
                firstNumber + secondNumber, comment);
    }

    // POST /add: request body is JSON
    @PostMapping("/add")
    public Result addPost(@RequestBody InputData data) {
        return new Result(data.firstNumber(), data.secondNumber(),
                data.firstNumber() + data.secondNumber(), data.comment());
    }

    public record InputData(double firstNumber, double secondNumber, String comment) {}
    public record Result(double firstNumber, double secondNumber, double sum, String comment) {}
}
