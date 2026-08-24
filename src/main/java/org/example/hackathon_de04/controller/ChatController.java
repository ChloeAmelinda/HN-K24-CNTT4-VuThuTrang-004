package org.example.hackathon_de04.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class ChatController {
    private final ChatClient chatClient;
    private final PgVectorStore vectorStore;
    // Ví dụ
    // @PostMapping
    // public String chat() {
    //
    // return chatClient.prompt()
    // .user()
    // .advisors(a -> a.param("chat_memory_conversation_id", ))
    // .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
    // .call()
    // .content();
    // }

    // nap du lieu pdf thanh vector
    @PostMapping("/ingest-store-info")
    public String ingestStoreInfo() {
        return chatClient.prompt()
                .advisors(advisorSpec -> advisorSpec.param("De04_GoalZone_ThongTin", vectorStore))
                .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .call().content();
    }

}
