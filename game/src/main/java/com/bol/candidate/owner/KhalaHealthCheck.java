package com.bol.candidate.owner;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KhalaHealthCheck {

  @GetMapping("/")
  public String index() {
    return "Khala is Awake!";
  }
}
