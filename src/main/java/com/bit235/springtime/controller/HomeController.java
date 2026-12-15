package com.bit235.springtime.controller;

import com.bit235.springtime.model.Article;
import com.bit235.springtime.model.Category;
import com.bit235.springtime.service.WikiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {

    @Autowired
    private WikiService wikiService;

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("articles", wikiService.getAllArticles());
        return "home";
    }

    @GetMapping("/article/{id}")
    public String showArticle(@PathVariable("id") Long id, Model model) {
        Article article = wikiService.getArticle(id);
        if (article == null) return "redirect:/";
        model.addAttribute("article", article);
        return "article_detail";
    }

    @GetMapping("/categories")
    public String showCategories(Model model) {
        model.addAttribute("categories", wikiService.getAllCategories());
        return "categories";
    }

    @GetMapping("/category/{id}")
    public String showCategoryArticles(@PathVariable("id") Long id, Model model) {
        Category category = wikiService.getCategoryById(id);
        if (category == null) return "redirect:/categories";
        model.addAttribute("category", category);
        model.addAttribute("articles", wikiService.getArticlesByCategory(id));
        return "category_detail";
    }
}