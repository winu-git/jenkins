package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Serve a simple static page
    @GetMapping("/")
    public String home() {
        return """
               <html>
                 <head>
                   <title>Spring Boot Static Page</title>
                 </head>
                 <body style='text-align:center; font-family:Arial;'>
                   <h1>🚀 Welcome to Spring Boot!</h1>
                   <p>This is a static page served with only 3 files.</p>
                 </body>
               </html>
               """;
    }
}
