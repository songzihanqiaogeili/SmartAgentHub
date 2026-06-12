package com.kama.jchatmind.agent.tools;

import com.kama.jchatmind.mapper.OrderMapper;
import org.springframework.stereotype.Component;

@Component
public class OrderTool implements Tool{
    private final OrderMapper orderMapper;
    public OrderTool(OrderMapper orderMapper){
        this.orderMapper=orderMapper;
    }
    @Override
    public String getName() {
        return "OrderTool";
    }

    @Override
    public String getDescription() {
        return "用于查询用户订单信息，包括最近订单、订单状态、订单金额等。";
    }

    @Override
    public ToolType getType() {
        return ToolType.FIXED;
    }
    @org.springframework.ai.tool.annotation.Tool(
            name = "OrderTool",
            description = "根据用户ID查询该用户最近的订单信息。参数 userId 为用户ID，返回最近订单列表。"
    )
    public String queryRecentOrders(String userId) {
        return orderMapper.selectRecentOrdersByUserId(userId);
    }
}
