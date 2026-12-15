package com.bit235.springtime.controller;

import com.bit235.springtime.model.Article;
import com.bit235.springtime.model.Category;
import com.bit235.springtime.service.WikiService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private WikiService wikiService;

    // 1. 后台首页
    @GetMapping
    public String showAdminDashboard(HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        model.addAttribute("articles", wikiService.getAllArticles());
        return "admin_dashboard";
    }

    // 2. 显示新建文章表单
    @GetMapping("/article/new")
    public String showArticleForm(HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        model.addAttribute("categories", wikiService.getAllCategories());
        return "article_form";
    }

    // 3. 保存新文章
    @PostMapping("/article/save")
    public String saveArticle(HttpSession session,
                              @RequestParam("title") String title,
                              @RequestParam("content") String content,
                              @RequestParam("categoryId") Long categoryId) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        Category category = wikiService.getCategoryById(categoryId);
        Article newArticle = new Article(null, title, content, LocalDate.now(), category);
        wikiService.saveArticle(newArticle);
        return "redirect:/admin";
    }

    // 4. 显示编辑文章表单
    @GetMapping("/article/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        model.addAttribute("article", wikiService.getArticle(id));
        model.addAttribute("categories", wikiService.getAllCategories());
        return "edit_article";
    }

    // 5. 处理更新文章
    @PostMapping("/article/update")
    public String updateArticle(HttpSession session,
                                @RequestParam("id") Long id,
                                @RequestParam("title") String title,
                                @RequestParam("content") String content,
                                @RequestParam("categoryId") Long categoryId) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        Article existing = wikiService.getArticle(id);
        if (existing != null) {
            existing.setTitle(title);
            existing.setContent(content);
            existing.setCategory(wikiService.getCategoryById(categoryId));
            wikiService.saveArticle(existing);
        }
        return "redirect:/admin";
    }

    // 6. 显示新建分类表单
    @GetMapping("/category/new")
    public String showCategoryForm(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        return "category_form";
    }

    // 7. 保存新分类
    @PostMapping("/category/save")
    public String saveCategory(HttpSession session, @RequestParam("name") String name) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        Category newCategory = new Category(null, name);
        wikiService.saveCategory(newCategory);
        return "redirect:/admin";
    }

    // 8. 显示删除确认页
    @GetMapping("/article/delete/{id}")
    public String showDeleteConfirm(@PathVariable("id") Long id, HttpSession session, Model model) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        model.addAttribute("article", wikiService.getArticle(id));
        return "delete_confirm";
    }

    // 9. 执行删除操作
    @PostMapping("/article/delete/{id}")
    public String deleteArticle(@PathVariable("id") Long id, HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) return "redirect:/login";
        wikiService.deleteArticle(id);
        return "redirect:/admin";
    }
}