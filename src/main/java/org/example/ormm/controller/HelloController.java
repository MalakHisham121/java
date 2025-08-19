package org.example.ormm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.example.ormm.service.helloService;

@RestController
@RequestMapping("/api")
public class HelloController {
    private final helloService helloService;

    @Autowired
    public HelloController (helloService h){
        this.helloService = h;
    }
    @GetMapping("/hello")
    public String getHello(){
        return helloService.getHello();
    }
}
