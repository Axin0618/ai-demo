# Spring AI 天气查询及聊天助手 Demo

这个项目演示了如何使用Spring AI框架构建一个智能天气查询系统和聊天助手。

## 功能特性

- 直接城市天气查询
- 自然语言天气查询（AI解析）
- AI生成的天气描述
- 友好的Web界面
- 具备记忆功能的AI聊天助手
- 流式响应显示
- 会话记忆管理

## 技术栈

- Spring Boot 3.5.10
- Spring AI 1.1.2
- Ollama (本地运行的AI模型)
- Thymeleaf 模板引擎
- Server-Sent Events (SSE) 实现实时流式响应
- Reactor 用于响应式编程

## 环境要求

- Java 17 或更高版本（必需）
- Maven 3.6+
- Ollama (可选，用于本地AI模型)
- llama3.1模型 (如果使用Ollama)

## 快速开始

### 方案一：使用Ollama本地模型（推荐，无需API密钥）

1. 安装并运行Ollama:
   ```bash
   # 下载并安装Ollama (https://ollama.com/)
   # 拉取llama3.1模型
   ollama pull llama3.1
   # 查看已安装模型
   ollama list
   # 启动Ollama服务
   ollama serve
   ```
   验证ollama是否启动：http://localhost:11434
2. 启动应用：
   ```bash
   ./mvnw spring-boot:run
   ```

### 访问应用
- Web界面: http://localhost:8080/
- 天气查询页面: http://localhost:8080/weather
- 聊天助手页面: http://localhost:8080/chat
- 直接API: GET `/api/weather/direct?city={city}`
- 自然语言API: GET `/api/weather/natural-language?query={query}`
- 聊天API: GET `/api/chat/conversation?query={query}&sessionId={sessionId}`

## API 接口

### 1. 直接天气查询
```
GET /api/weather/direct?city=北京
```

### 2. 自然语言天气查询
```
GET /api/weather/natural-language?query=北京今天天气怎么样？
```

### 3. 聊天助手接口（支持流式响应）
```
GET /api/chat/conversation?query=你好&sessionId=session123
```

## 代码结构

- `WeatherController.java`: 提供REST API接口
- `ChatController.java`: 提供聊天助手API接口，支持流式响应和会话记忆
- `WebController.java`: 提供Web页面路由
- `WeatherQueryTool.java`: AI工具类，处理自然语言查询
- `WeatherService.java`: 天气服务接口
- `OllamaWeatherServiceImpl.java`: Ollama天气服务实现
- `AiConfig.java`: AI配置类，包含聊天记忆配置
- `chat.html`: 聊天助手前端页面
- `weather.html`: 天气查询前端页面

## 会话记忆功能

项目集成了会话记忆功能，使用 `MessageWindowChatMemory` 限制最多保存10条历史消息。聊天助手能够记住之前的对话内容，提供更加连贯和上下文相关的响应。

## 流式响应

聊天助手使用 Server-Sent Events (SSE) 技术实现实时流式响应，用户可以看到AI逐步生成回复的过程。

## Showcase

![img.png](img.png)

## showcase
天气查询
http://localhost:8080/weather
![img.png](weather_img.png)
对话助手
http://localhost:8080/chat
![img_1.png](chat_img.png)