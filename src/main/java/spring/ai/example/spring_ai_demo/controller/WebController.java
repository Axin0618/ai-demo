package spring.ai.example.spring_ai_demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    
    @GetMapping("/")
    public String index() {
        return "weather"; // 默认页面仍为天气查询
    }
    
    @GetMapping("/weather")
    public String weather() {
        return "weather";
    }
    
    @GetMapping("/chat")
    public String chat() {
        return "chat"; // 添加聊天页面
    }
}