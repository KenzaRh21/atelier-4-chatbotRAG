package org.example.chatbot_tp.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Flux;

import java.util.Arrays;

@Component
public class AIAgent {
    private final ChatClient chatClient;

    public AIAgent(ChatClient.Builder builder, ChatMemory memory, ToolCallbackProvider tools) {
Arrays.stream(tools.getToolCallbacks()).forEach(toolCallback ->{
    System.out.println("----------------------");
    System.out.println(toolCallback.getToolDefinition());
    System.out.println("----------------------");


});
        this.chatClient = builder
                .defaultSystem("""
                        Vous etes un assistant qui se charge de répondre aux questions de l'utilisateur en fct du contexte fourni.
                        Si aucun contexte n'est fourni , répond avec JE NE SAIS PAS 
                        """)
                .defaultAdvisors((MessageChatMemoryAdvisor.builder(memory).build()))
                .defaultToolCallbacks(tools)
                .build();
    }

    @GetMapping("/chat")

    public Flux<String> askAgent(@RequestParam String query) {
        return chatClient.prompt().user(query).stream().content();
    }
}
