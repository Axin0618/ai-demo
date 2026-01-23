package spring.ai.example.spring_ai_demo.tools;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import spring.ai.example.spring_ai_demo.service.WeatherService;

@Component
public class WeatherQueryTool {
    
    private final WeatherService weatherService;
    
    @Autowired
    public WeatherQueryTool(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    
    public String queryWeather(String city) {
        return weatherService.getWeatherInfo(city);
    }
    
    /**
     * 使用自然语言查询天气
     * @param naturalLanguageQuery 自然语言查询语句
     * @return 天气查询结果
     */
    public String queryWeatherWithNaturalLanguage(String naturalLanguageQuery, ChatModel chatModel) {
        // 提取城市名
        String extractCityPrompt = String.format(
            "从以下句子中提取城市名称：%s。只返回城市名称，不要其他内容。", 
            naturalLanguageQuery
        );
        String extractedCity = chatModel.call(extractCityPrompt).trim();
        
        // 获取天气信息
        String weatherInfo = weatherService.getWeatherInfo(extractedCity);
        
        // 构建回复
        String responsePrompt = String.format(
            "根据以下天气信息生成友好的回复：城市 %s 的天气是 %s。请用自然友好的语气描述天气情况，并提供适当的出行建议。", 
            extractedCity, 
            weatherInfo
        );
        
        return chatModel.call(responsePrompt);
    }
}