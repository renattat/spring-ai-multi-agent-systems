package com.renat.basics.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicsController {

    private final ChatClient chatClient;
    private final OrderTools orderTools;
    private final OrderAgent orderAgent;

    public BasicsController(ChatClient.Builder chatClientBuilder,
                            OrderTools orderTools, OrderAgent orderAgent) {
        this.chatClient = chatClientBuilder.build();
        this.orderTools = orderTools;
        this.orderAgent = orderAgent;
    }

    @GetMapping("/api/chat")
    public String chat(@RequestParam("message") String message) {
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @GetMapping("/api/orders")
    public String orders(@RequestParam("message") String message) {
        return chatClient.prompt()
                .system("You help customers with their orders. User lookupOrder tools .Never guess.")
                .user(message)
                .tools(orderTools)
                .call()
                .content();
    }

    @GetMapping("/api/agent")
    public String agent(@RequestParam("message") String message) {
        return orderAgent.answer(message);
    }

    public enum Topic {
        ORDER,
        RETURN,
        PRODUCT,
        ORDER_CANCEL
    }

    public record CustomerRequest(String orderId, Topic topic) {}

}
