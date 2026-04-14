package com.khaled.news_brief_with_ai.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.khaled.news_brief_with_ai.dto.NewsApiResponse;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NewsApiClient {

  @Value("${news.api.key}")
  private String apiKey;

  @Value("${news.api.base.url}")
  private String baseUrl;

  @Value("${news.api.default.country}")
  private String defaultConutry;

  @Value("${news.api.url.content.top.headlines}")
  private String topHeadlines;

  public NewsApiResponse getTopHeadlines() {
    final RestTemplate restTemplate = new RestTemplate();
    final String url = getTopHeadlinesUrl();

    final NewsApiResponse result = restTemplate.getForObject(url, NewsApiResponse.class);
    log.info("Top headlines response: {}", result);
    return result;
  }

  private String getTopHeadlinesUrl() {
    final String baseUrl = this.baseUrl + this.topHeadlines;

    final String urlWithParams = UriComponentsBuilder.fromUriString(baseUrl)
        .queryParam("country", defaultConutry)
        .queryParam("apiKey", apiKey)
        .toUriString();

    return urlWithParams;
  }

}
