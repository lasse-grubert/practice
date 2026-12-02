package com.practice;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping()
    public String helloName(@RequestParam(defaultValue = "World") String name) {
        if ("lace".equals(name)) {
            return "Hello Lace!";
        }
        if ("World".equals(name)) {
            return "Hello World!";
        }
        return "Unknown name: " + name;
    }
}
