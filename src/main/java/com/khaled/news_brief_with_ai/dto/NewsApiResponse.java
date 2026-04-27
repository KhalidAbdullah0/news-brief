package com.khaled.news_brief_with_ai.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewsApiResponse {

  private Integer totalResult;
  private List<Article> articles;

}
