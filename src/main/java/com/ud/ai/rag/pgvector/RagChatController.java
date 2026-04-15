package com.ud.ai.rag.pgvector;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rag")
public class RagChatController {

    private final ChatClient chatClient;

    public RagChatController(ChatClient.Builder builder, PgVectorStore pgVectorStore) {
        this.chatClient = builder
                .defaultAdvisors(QuestionAnswerAdvisor.builder(pgVectorStore).build())
                .build();
    }

    @GetMapping("/")
    public String chatMessage() {
        return chatClient.prompt()
                .user("Who are the loan providers in 2025 for home loans? ")
                .call()
                .content();
    }
}
