package com.kama.jchatmind.agent.tools;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class TimeTool implements Tool{
    @Override
    public String getName() {
        return "TimeTool";
    }

    @Override
    public String getDescription() {
        return "用户获取当前系统时间";
    }

    @Override
    public ToolType getType() {
        return ToolType.FIXED;
    }
    @org.springframework.ai.tool.annotation.Tool(
            name = "TimeTool",
            description = "获取当前系统时间，返回格式为 yyyy-MM-dd HH:mm:ss"
    )
    public String getCurrentTime() {
        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
