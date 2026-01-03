package com.ai.controller;

import com.ai.advisor.TokenUsageAuditAdvisor;
import javax.validation.Valid;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PromptTemplateController {

  private final ChatClient chatClient;

 @Value("classpath:/promptTemplates/userPromptTemplate.st")
 private Resource promptTemplateResource;

  public PromptTemplateController(ChatClient chatClient) {
    this.chatClient = chatClient;
  }


  @GetMapping("/email")
  public String email(@RequestParam("customerName") String customerName,
                @RequestParam("customerMessage") String customerMessage) {
    return chatClient
        .prompt()
//        .advisors(new TokenUsageAuditAdvisor())
        .system("""
            You are professional customer service assistant which helps drafting email responses 
            to improve productivity of customer support team.
            """)
        .user(promptTemplateSpec ->
            promptTemplateSpec.text(promptTemplateResource)
            .param("customerName", customerName)
            .param("customerMessage", customerMessage))
        .call().content();
  }
}
