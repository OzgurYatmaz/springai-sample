package com.ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {

  @Bean
  public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
  return chatClientBuilder
      .defaultAdvisors(new SimpleLoggerAdvisor())
      .defaultSystem(""" 
            You are internal HR assistant. Your role is to help the user with their HR related queries.
            If user asks outside of HR domain, politely inform them that you can only assist with HR related queries.
            """)
      .defaultUser("How can you help?")
      .build();
  }
}
