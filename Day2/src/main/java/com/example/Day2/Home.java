package com.example.Day2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller

public class Home {

    @GetMapping("/")
    public String hello(){
        return "index";
    }

    @GetMapping("/homepage")
    public String home(){
        return "homepage";
    }
    @GetMapping("/about")
    public String about(){
        return "about";
    }
    @GetMapping("/contact")
    public String contact(){
        return "contact";
    }

}
