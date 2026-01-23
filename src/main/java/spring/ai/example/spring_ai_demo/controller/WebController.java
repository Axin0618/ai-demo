package spring.ai.example.spring_ai_demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String index() {
        return "weather";
    }
    
    @GetMapping("/weather")
    public String weather() {
        return "weather";
    }
}