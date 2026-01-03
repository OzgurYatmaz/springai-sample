package com.ai.controller;

import com.ai.advisor.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatController {

  private final ChatClient chatClient;

//
//  public ChatController(ChatClient.Builder chatClientBuilder) {
//    this.chatClient = chatClientBuilder.build();
//  }

  public ChatController(ChatClient chatClient) {
    this.chatClient = chatClient;
  }

  @GetMapping("/chat")
  public String chat(@RequestParam("message") String message) {
    return chatClient
        .prompt()
//        .advisors(new TokenUsageAuditAdvisor())
//        .system("""
//            You are internal HR assistant. Your role is to help the user with their HR related queries.
//            If user asks outside of HR domain, politely inform them that you can only assist with HR related queries.
//            """)
        .user(message)
        .call().content();
  }

}
