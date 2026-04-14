package com.khaled.news_brief_with_ai.controller;

import com.khaled.news_brief_with_ai.dto.NewsSummaryResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import com.khaled.news_brief_with_ai.service.NewsBriefService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/news-brief")
@AllArgsConstructor

public class NewsBriefController {

  private final NewsBriefService newsBriefService;

  @GetMapping(value = "general-brief", produces = MediaType.APPLICATION_JSON_VALUE)
  public NewsSummaryResponse generateGeneralNewsBrief() {
    return newsBriefService.generateGeneralNewsBrief();
  }

  // @GetMapping(value ="general-brief/render", produces =
  // MediaType.TEXT_HTML_VALUE)
  // public NewsSummaryRespose generateGeneralNewsBrief() {
  // return newsBriefService.generateGeneralNewsBrief();
  // }
}
