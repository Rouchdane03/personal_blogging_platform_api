package com.rouchdane.personal_blogging_platform_api.blog;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArticleUtils {

    public static List<Article> articles;

    static {
        articles = new ArrayList<>();
        articles.add(new Article(
                "java",
                "learn java collections",
                LocalDate.now()
        ));
        articles.add(new Article(
                "javascript vs typescript",
                "what is the difference",
                LocalDate.of(2025,11,28)
        ));
    }
}
