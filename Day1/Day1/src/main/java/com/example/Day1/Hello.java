package com.example.Day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    // code yahan karenge
    @GetMapping("/")
public String bye(){
    return "This is the first line";
}

   @GetMapping("/about")
public String about(){
        return "This is about page";
   }

   @GetMapping("/homepage")
public String homepage(){
        return "This is homepage";
   }

   @GetMapping("/dashboard")
public String dashboard(){
        return "This is dashboard";
   }

   @GetMapping("/tata")
public String tata(){
        return "Tata, bye bye khtm!!";
   }
}
