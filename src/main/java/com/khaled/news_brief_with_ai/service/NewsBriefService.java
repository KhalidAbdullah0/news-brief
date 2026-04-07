package com.khaled.news_brief_with_ai.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;@Service
@Slf4j
@AllArgsConstructo  class NewsBriefService {private fina ewsApiResponse newsApiResponse;

  public NewsSummaryResponse generateGeneralNewsBrief() {
      final NewsApiResopnse newsApiResponse = newsApiClient.getTopHeadlines();
  }
}
