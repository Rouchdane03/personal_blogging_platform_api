package com.rouchdane.personal_blogging_platform_api.blog;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/blogs")
public class ArticleController {


    @GetMapping
    public List<Article> getArticles(){
        return ArticleUtils.articles;
    }

    @PostMapping
    public void createArticle(@RequestBody Article article){
        ArticleUtils.articles.add(article);
    }



}
