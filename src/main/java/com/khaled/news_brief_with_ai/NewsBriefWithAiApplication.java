package com.khaled.news_brief_with_ai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class NewsBriefWithAiApplication {

  public static void main(String[] args) {
    SpringApplication.run(NewsBriefWithAiApplication.class, args);
  }

}
