package com.example.myproject.controllers;
import org.springframework.web.bind.annotation.*;
import com.example.myproject.models.Student;

//The annotations are @ symbols followed by words (like @RestController, @GetMapping) that tell Spring Boot
// how to treat this class and its methods - they're like special instructions that transform a
// regular Java class into a web controller that can handle HTTP requests. The first annotation that
// we will add is the @RestController annotation. This annotation tells Spring Boot that this class
// is a controller and that it will be handling HTTP requests.
@RestController
public class HelloWorldController {
    @GetMapping("/hello")
    public String hello() {
        return """
     <html>
         <head>
             <title>Hello World</title>
         </head>
         <body>
             <h1 style="color: red">Hello World</h1>
         </body>
     </html>
     """;
    }

    // JSON endpoint returning a Student object
    @GetMapping("/student")
    public Student getStudent() {
        return new Student("John Doe", 95);
    }


}