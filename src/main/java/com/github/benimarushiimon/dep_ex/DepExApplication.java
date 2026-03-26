package com.github.benimarushiimon.dep_ex;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/1")
@SpringBootApplication
public class DepExApplication {

    public static void main(String[] args) {
        SpringApplication.run(DepExApplication.class, args);
    }

    @GetMapping("/")
    public String hey() {
        return "YO nigga";
    }
}
