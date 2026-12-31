package com.nearme.nearme_backend.Controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/nearme")
public class userController {
    @GetMapping("/getMessage")
    public String getMessage() {
        return "IT WORKS!";
    }
    
}
