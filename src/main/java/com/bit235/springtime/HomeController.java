package com.bit235.springtime.controller;

import com.bit235.springtime.model.Article; // 引入刚写好的模型
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/welcome")
    public String showWelcomePage(Model model) {
        model.addAttribute("title", "我的 Wiki 应用");
        
        // 1. 模拟数据库里的文章数据
        List<Article> articles = new ArrayList<>();
        articles.add(new Article("什么是 Java?", "Java 是一门面向对象的编程语言..."));
        articles.add(new Article("什么是 Spring Boot?", "Spring Boot 是用于快速开发 Spring 应用的工具..."));
        articles.add(new Article("什么是 MVC?", "MVC 是模型-视图-控制器的设计模式..."));

        // 2. 把整个列表传给前端
        model.addAttribute("articles", articles);
        
        return "welcome"; 
    }
}