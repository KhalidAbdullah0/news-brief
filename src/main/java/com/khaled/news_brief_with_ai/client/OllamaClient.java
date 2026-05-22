package com.khaled.news_brief_with_ai.client;


import com.khaled.news_brief_with_ai.dto.Article;
import com.khaled.news_brief_with_ai.dto.OllamaRequest;
import com.khaled.news_brief_with_ai.dto.OllamaResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@Slf4j
public class OllamaClient {

    @Value("${ollama.base.url}")
    private String ollamaUrl;

    @Value("${ollama.mistral.model}")
    private String aiModel;

    public OllamaResponse generateSummary(final List<Article> articles, final boolean isRender) {
        final RestTemplate restTemplate = new RestTemplate();

        final String prompt = getPrompt(articles, isRender);

        final OllamaRequest requestPayload = OllamaRequest.builder()
                .model(aiModel)
                .prompt(prompt)
                .stream(false)
                .build();

        final HttpEntity<OllamaRequest> entity = getHttpEntity(requestPayload);

        final ResponseEntity<OllamaResponse> response =
                restTemplate.postForEntity(ollamaUrl, entity, OllamaResponse.class);

        log.info("Ollama response: {}", response.getBody());
        return response.getBody();
        }

        private static HttpEntity<OllamaRequest> getHttpEntity(OllamaRequest requestPayload) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<OllamaRequest> entity = new HttpEntity<>(requestPayload, headers);
        return entity;
    }

    private String getPrompt(List<Article> articles, final boolean isRender) {
        final StringBuilder promptBuilder = new StringBuilder();

        if(isRender) {
            promptBuilder.append("You are an expert HTML generator. " +
                    "Summarize the following news articles and return only the full HTML code for a complete webpage. " +
                    "Make the page look clean and readable using inline CSS or basic embedded styles. " +
                    "Do not include any explanations, introductions, or markdown formatting - " +
                    "only raw HTML code that ca nbe copied and run in a browser. Do not add markdown such as '''html \n\n");
        } else {

            promptBuilder.append("You are a news summarizer. " +
                    "Summarize the top global news stories from today in a concise and informative way. " +
                    "Focus on major events, political developments, economic updates, and major technology or " +
                    "science breakthroughs, Keep the summary clear, objective , and easy to read, like a daily news brief.");
        }
        for(Article article : articles) {
            promptBuilder
                    .append("Title: ").append(article.getTitle()).append("\n")
                    .append("Description: ").append(article.getDescription()).append("\n")
                    .append("End of Article\n\n");
        }

        return promptBuilder.toString();
    }
}
