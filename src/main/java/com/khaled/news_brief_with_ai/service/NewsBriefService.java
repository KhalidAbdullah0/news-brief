package com.khaled.news_brief_with_ai.service;

import com.khaled.news_brief_with_ai.client.OllamaClient;
import com.khaled.news_brief_with_ai.dto.OllamaResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.khaled.news_brief_with_ai.client.NewsApiClient;
import com.khaled.news_brief_with_ai.dto.NewsApiResponse;
import com.khaled.news_brief_with_ai.dto.NewsSummaryResponse;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@AllArgsConstructor
public class NewsBriefService {

  private final NewsApiClient newsApiClient;
  private final OllamaClient ollamaClient;

  @Cacheable(value = "newsBriefCache", key = "#root.mehtod.name")
  public NewsSummaryResponse generateGeneralNewsBrief(boolean isRender) {
    final NewsApiResponse newsApiResponse = newsApiClient.getTopHeadlines();
    log.info("Requesting summary for {} articles", newsApiResponse.getArticles().size());

    final OllamaResponse ollamaResponse = ollamaClient.generateSummary(newsApiResponse.getArticles(), isRender);
    return NewsSummaryResponse.builder()
        .createdAt(java.time.LocalDateTime.now())
        .summary(ollamaResponse.getResponse())
        .build();
  }
}
