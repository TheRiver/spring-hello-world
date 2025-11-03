package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
public class HelloController {


    public record Message(String message, OffsetDateTime timestamp) {}

    @GetMapping("/")
    public Message hello() {
        return new Message("Hello World", OffsetDateTime.now());
    }

}
