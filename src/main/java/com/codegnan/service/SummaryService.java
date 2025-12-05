package com.codegnan.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {
	
	private final ChatClient chatClient;

	public SummaryService(ChatClient.Builder builder) {
		super();
		this.chatClient = builder.build();
	}
	public String summarize(String text) {
		
		StringBuilder prompt=new StringBuilder();
		prompt.append("summarize the following content clearly using bullet points and short paragraphs.Keep Important information only.content : \n");
		prompt.append(text);
		
		return chatClient.prompt().system("you are an expert text Summarizer").user(prompt.toString()).call().content();
	}
	
}
