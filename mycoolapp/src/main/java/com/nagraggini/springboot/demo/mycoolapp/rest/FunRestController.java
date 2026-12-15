package com.nagraggini.springboot.demo.mycoolapp.rest;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class FunRestController {

    // Exponál "/" ami visszatér ezzel "Hello World"
    @GetMapping("/")
    public String sayHello() {
        return "Hello World!";
    }

}
