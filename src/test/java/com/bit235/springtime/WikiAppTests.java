package com.bit235.springtime;

import com.bit235.springtime.model.Article;
import com.bit235.springtime.model.Category;
import com.bit235.springtime.service.SecurityUtil;
import com.bit235.springtime.service.WikiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class WikiAppTests {

    @Autowired
    private WikiService wikiService;

    // 测试 1：密码哈希是否正确
    @Test
    void testPasswordHashing() {
        String raw = "1";
        String hashed = SecurityUtil.hashPassword(raw);

        assertEquals(64, hashed.length(), "SHA-256 哈希长度应为 64 位");
        assertNotEquals(raw, hashed, "密码不能以明文存储");
        assertEquals(
            "6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b",
            hashed,
            "密码 '1' 的 SHA-256 哈希值应匹配"
        );
    }

    // 测试 2：文章新增和删除逻辑
    @Test
    void testSaveAndDeleteArticle() {
        Category category = wikiService.getAllCategories().get(0);
        int beforeCount = wikiService.getAllArticles().size();

        Article article = new Article(
            null,
            "JUnit Test Article",
            "This is a test article content used for JUnit validation.",
            LocalDate.now(),
            category
        );

        wikiService.saveArticle(article);
        assertEquals(beforeCount + 1, wikiService.getAllArticles().size(), "新增文章后数量应加 1");

        Article saved = wikiService.getAllArticles().stream()
                .filter(a -> "JUnit Test Article".equals(a.getTitle()))
                .findFirst()
                .orElse(null);

        assertNotNull(saved, "应能查到刚保存的测试文章");

        wikiService.deleteArticle(saved.getId());
        assertEquals(beforeCount, wikiService.getAllArticles().size(), "删除文章后数量应恢复");
    }
}