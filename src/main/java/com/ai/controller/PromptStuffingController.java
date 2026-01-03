package com.ai.controller;

import com.ai.advisor.TokenUsageAuditAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi.ChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PromptStuffingController {

  private final ChatClient chatClient;

  @Value("classpath:/promptTemplates/systemPromptTemplate.st")
  private Resource systemPromptTemplate;

  public PromptStuffingController(ChatClient chatClient) {
    this.chatClient = chatClient;
  }


  @GetMapping("/prompt-stuffing")
  public String promptStuffing(@RequestParam("message") String message) {
    return chatClient
        .prompt()
        .options(OpenAiChatOptions.builder()
            .model(ChatModel.CHATGPT_4_O_LATEST).build())
//        .advisors(new TokenUsageAuditAdvisor())
        .system(systemPromptTemplate)
        .user(message)
        .call().content();
  }
}
