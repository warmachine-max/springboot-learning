package com.example.backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class testController {
  @GetMapping("/test")
  public String hello() {
      return "tests";
  }
  
}
