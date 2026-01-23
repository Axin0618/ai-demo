package spring.ai.example.spring_ai_demo.service.impl;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring.ai.example.spring_ai_demo.service.WeatherService;

/**
 * Ollama天气服务实现类
 * 使用Ollama模型生成更真实的天气描述
 */
@Service
public class OllamaWeatherServiceImpl implements WeatherService {
    
    @Autowired
    private ChatModel chatModel;
    
    @Override
    public String getWeatherInfo(String city) {
        // 创建一个提示，让AI生成该城市的天气信息
        String prompt = String.format(
            "请为%s生成一个详细的实时天气报告。包括温度、湿度、风速、天气状况（晴天、多云、雨天等）、体感温度和简短的描述。" +
            "请用中文回答，格式为：天气状况|温度X摄氏度|湿度XX%%|风速Xkm/h。",
            city
        );

        System.out.println("提示：" + prompt);
        return chatModel.call(prompt);
    }
}