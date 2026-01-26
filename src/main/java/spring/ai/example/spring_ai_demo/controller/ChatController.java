package spring.ai.example.spring_ai_demo.controller;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import spring.ai.example.spring_ai_demo.tools.WeatherQueryTool;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;
    private final ChatMemory chatMemory;
    private final WeatherQueryTool weatherQueryTool;
    private final ChatModel chatModel;
    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);
    
    public ChatController(ChatClient chatClient, ChatMemory chatMemory, 
                         WeatherQueryTool weatherQueryTool, ChatModel chatModel) {
        this.chatClient = chatClient;
        this.chatMemory = chatMemory;
        this.weatherQueryTool = weatherQueryTool;
        this.chatModel = chatModel;
    }


    @RequestMapping(value = "/conversation", produces = "text/event-stream;charset=UTF-8")
    public Flux<String> chat(String query, String sessionId) {
        logger.info("Received chat request - Query: {}, SessionId: {}", query, sessionId);
        String conversationId = sessionId != null ? sessionId : "default-session";
        logger.debug("Using conversationId: {}", conversationId);

        // 检查是否是天气查询请求
        if (isWeatherQuery(query)) {
            logger.info("Detected weather query for: {}", query);
            String weatherResult = weatherQueryTool.queryWeatherWithNaturalLanguage(query, chatModel);
            return Flux.just(weatherResult, "[DONE]");
        }

        return chatClient.prompt()
                .user(query)
                .advisors(
                        MessageChatMemoryAdvisor.builder(chatMemory)
                                .conversationId(conversationId)
                                .build())
                .stream()
                .content()
                .concatWith(Flux.just("[DONE]")); // 确保流结束时发送 [DONE] 标记
    }

    private boolean isWeatherQuery(String query) {
        if (query == null) return false;
        String lowerQuery = query.toLowerCase();
        return lowerQuery.contains("天气") || lowerQuery.contains("weather") || 
               lowerQuery.contains("气温") || lowerQuery.contains("温度") ||
               lowerQuery.contains("下雨") || lowerQuery.contains("晴天") ||
               lowerQuery.contains("阴天") || lowerQuery.contains("多云");
    }
}