package com.example.aws.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AwsController {

    // http://localhost:8081/api/ -> Hello AWS Spring Boot!
    @GetMapping("/")
    public ResponseEntity<?> aws() {
        return new ResponseEntity<>("Hello AWS Spring Boot!", HttpStatus.OK);
    }
}
