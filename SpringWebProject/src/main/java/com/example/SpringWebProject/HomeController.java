package com.example.SpringWebProject;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    public  String greet(){
        return "Tanuja Naidu Is Very Beautiful";
    }
    @RequestMapping("/about")
    public  String about(){
        return "you are in about page";
    }
}
