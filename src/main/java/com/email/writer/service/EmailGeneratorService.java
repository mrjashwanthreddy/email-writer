package com.email.writer.service;

import com.email.writer.dto.EmailRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class EmailGeneratorService {

    private final ChatClient chatClient;

    public EmailGeneratorService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generateEmailReply(EmailRequest emailRequest) {
        // build the prompt
        String prompt = buildPrompt(emailRequest);
        // call AI model to get the response
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    private String buildPrompt(EmailRequest emailRequest) {
        StringBuilder prompt = new StringBuilder();
        prompt.append(" Generate a professional email reply for the following email content. Please don't generate a subject line ");
        if (emailRequest.getTone() != null && !emailRequest.getTone().isEmpty()) {
            prompt.append(" Use a ").append(emailRequest.getTone()).append(" tone.");
        }
        return prompt.append("\nOriginal email: \n").append(emailRequest.getEmailContent()).toString();
    }

}
