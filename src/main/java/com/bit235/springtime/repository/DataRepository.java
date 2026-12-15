package com.bit235.springtime.repository;

import com.bit235.springtime.model.Admin;
import com.bit235.springtime.model.Article;
import com.bit235.springtime.model.Category;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class DataRepository {
    private List<Article> articles = new ArrayList<>();
    private List<Category> categories = new ArrayList<>();
    private List<Admin> admins = new ArrayList<>(); // 新增管理员列表

    // 构造函数：初始化数据
    public DataRepository() {
        // 1. 初始化测试分类
        Category history = new Category(1L, "History");
        Category science = new Category(2L, "Science");
        categories.add(history);
        categories.add(science);

        // 2. 初始化测试文章
        articles.add(new Article(1L, "American Revolution", "The American Revolution was an ideological and political revolution that occurred in British America between 1765 and 1791...", LocalDate.now(), history));
        articles.add(new Article(2L, "Ants", "Ants are eusocial insects of the family Formicidae and, along with the related wasps and bees...", LocalDate.now(), science));

        // 3. 初始化管理员数据 (账号: 1, 密码哈希: 对应明文密码 "1")
        // SHA-256("1") = 6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b
        admins.add(new Admin("1", "6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b"));
    }

    // --- 文章相关方法 ---
    public List<Article> findAllArticles() { return articles; }

    public Article findArticleById(Long id) {
        return articles.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Article> findArticlesByCategoryId(Long categoryId) {
        return articles.stream()
                .filter(a -> a.getCategory().getId().equals(categoryId))
                .collect(Collectors.toList());
    }

    public void saveArticle(Article article) {
        if (article.getId() == null) {
            article.setId((long) (articles.size() + 1));
            articles.add(article);
        } else {
            for (int i = 0; i < articles.size(); i++) {
                if (articles.get(i).getId().equals(article.getId())) {
                    articles.set(i, article);
                    return;
                }
            }
        }
    }

    public void deleteArticle(Long id) {
        articles.removeIf(a -> a.getId().equals(id));
    }

    // --- 分类相关方法 ---
    public List<Category> findAllCategories() { return categories; }

    public Category findCategoryById(Long id) {
        return categories.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }
    
    public void saveCategory(Category category) {
        if (category.getId() == null) {
            category.setId((long) (categories.size() + 1));
            categories.add(category);
        }
    }

    // --- 管理员相关方法 ---
    public Admin findAdminByUsername(String username) {
        return admins.stream().filter(a -> a.getUsername().equals(username)).findFirst().orElse(null);
    }
}