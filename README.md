# Spring AI 天气查询 Demo

这个项目演示了如何使用Spring AI框架构建一个智能天气查询系统。

## 功能特性

- 直接城市天气查询
- 自然语言天气查询（AI解析）
- AI生成的天气描述
- 友好的Web界面

## 技术栈

- Spring Boot 3.5.10
- Spring AI 1.1.2
- Ollama (本地运行的AI模型)
- Thymeleaf 模板引擎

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
- 直接API: GET `/api/weather/direct?city={city}`
- 自然语言API: GET `/api/weather/natural-language?query={query}`

## API 接口

### 1. 直接天气查询
```
GET /api/weather/direct?city=北京
```

### 2. 自然语言天气查询
```
GET /api/weather/natural-language?query=北京今天天气怎么样？
```

## 代码结构

- `WeatherController.java`: 提供REST API接口
- `WebController.java`: 提供Web页面路由
- `WeatherQueryTool.java`: AI工具类，处理自然语言查询
- `WeatherService.java`: 天气服务接口
- `AiEnhancedWeatherServiceImpl.java`: AI增强的天气服务实现

## 实现原理

1. 用户通过自然语言提问天气（例如："北京今天天气怎么样？"）
2. AI模型解析用户意图并提取城市名称
3. 调用天气服务获取天气信息（通过AI生成）
4. AI模型生成友好的回复

## AI增强功能

本项目的关键特性是使用AI模型来生成逼真的天气信息，而不是使用静态的模拟数据。AI会根据城市名称生成合理的天气报告，包括温度、湿度、风速等信息。

## 注意事项

- 推荐使用Ollama本地运行的模型，无需API密钥
- 项目需要 Java 17 或更高版本运行
- 当前实现使用AI生成天气信息，真实场景下可替换为实际天气API
- 在生产环境中应妥善保管API密钥（如果使用云端服务）

## 扩展建议

- 集成真实天气API（如OpenWeatherMap、天气网等），保留AI增强功能
- 添加更多天气相关功能（预报、空气质量等）
- 增加语音交互功能
- 添加国际化支持

## showcase
![img.png](img.png)