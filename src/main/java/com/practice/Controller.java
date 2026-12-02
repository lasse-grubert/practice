package com.practice;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class Controller {

    @GetMapping()
    public String helloName(@RequestParam(value = "name", defaultValue = "World") String name) {
        if ("lace".equals(name)) {
            return "Hello Lace!";
        }
        if ("World".equals(name)) {
            return "Hello World!";
        }
        else {
            return "Unknown name: " + name;
        }
    }
}
