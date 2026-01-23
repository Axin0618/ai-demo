package spring.ai.example.spring_ai_demo.controller;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import spring.ai.example.spring_ai_demo.tools.WeatherQueryTool;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {
    
    @Autowired
    private ChatModel chatModel;
    
    @Autowired
    private WeatherQueryTool weatherQueryTool;
    
    /**
     * 直接查询天气
     *
     * @param city 城市名称
     * @return 天气信息
     */
    @GetMapping("/direct")
    public String getWeather(@RequestParam String city) {
        return weatherQueryTool.queryWeather(city);
    }
    
    /**
     * 通过自然语言查询天气
     *
     * @param query 自然语言查询（例如："北京今天天气怎么样？"）
     * @return AI生成的天气信息
     */
    @GetMapping("/natural-language")
    public String getWeatherWithNaturalLanguage(@RequestParam String query) {
        return weatherQueryTool.queryWeatherWithNaturalLanguage(query, chatModel);
    }
}