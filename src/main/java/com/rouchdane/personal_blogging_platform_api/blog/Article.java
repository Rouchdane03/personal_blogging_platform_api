package com.rouchdane.personal_blogging_platform_api.blog;


import java.time.LocalDate;
import java.util.Objects;

public class Article {

    private String title;

    private String shortDescription;

    private LocalDate publishedDate;

    public Article(String title, String shortDescription, LocalDate publishedDate) {
        this.title = title;
        this.shortDescription = shortDescription;
        this.publishedDate = publishedDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public LocalDate getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(LocalDate publishedDate) {
        this.publishedDate = publishedDate;
    }

    @Override
    public String toString() {
        return "Article{" +
                "title='" + title + '\'' +
                ", shortDescription='" + shortDescription + '\'' +
                ", publishedDate=" + publishedDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(title, article.title) && Objects.equals(shortDescription, article.shortDescription) && Objects.equals(publishedDate, article.publishedDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, shortDescription, publishedDate);
    }
}
