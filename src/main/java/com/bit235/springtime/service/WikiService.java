package com.bit235.springtime.service;

import com.bit235.springtime.model.Article;
import com.bit235.springtime.model.Category;
import com.bit235.springtime.repository.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WikiService {

    @Autowired
    private DataRepository dataRepository;

    public List<Article> getAllArticles() { return dataRepository.findAllArticles(); }
    public Article getArticle(Long id) { return dataRepository.findArticleById(id); }
    public List<Article> getArticlesByCategory(Long categoryId) { return dataRepository.findArticlesByCategoryId(categoryId); }
    public void saveArticle(Article article) { dataRepository.saveArticle(article); }
    public void deleteArticle(Long id) { dataRepository.deleteArticle(id); }

    public List<Category> getAllCategories() { return dataRepository.findAllCategories(); }
    public Category getCategoryById(Long id) { return dataRepository.findCategoryById(id); }
    public void saveCategory(Category category) { dataRepository.saveCategory(category); }
}