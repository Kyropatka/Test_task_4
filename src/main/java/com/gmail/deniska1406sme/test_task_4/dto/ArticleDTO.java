package com.gmail.deniska1406sme.test_task_4.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

public class ArticleDTO {

    private String id;

    @NotBlank
    @Size(max = 100)
    private String title;

    @NotBlank
    private String author;

    @NotBlank
    private String content;

    @NotNull
    private OffsetDateTime publishDate;

    public ArticleDTO() {
    }

    public ArticleDTO(String id, String title, String author, String content, OffsetDateTime publishDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.content = content;
        this.publishDate = publishDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public OffsetDateTime getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(OffsetDateTime publishDate) {
        this.publishDate = publishDate;
    }

    @Override
    public String toString() {
        return "ArticleDto{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", content='" + content.substring(Math.min(content.length(), 100)) + '\'' +
                ", publishDate='" + publishDate + '\'' +
                '}';
    }
}
