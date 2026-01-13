package com.gmail.deniska1406sme.test_task_4.model;

import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "articles")
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private OffsetDateTime publishingDate;

    public Article() {
    }

    public Article(Long id, String title, String author, String content, OffsetDateTime publishingDate) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.content = content;
        this.publishingDate = publishingDate;
    }

    public Article(String title, String author, String content, OffsetDateTime publishingDate) {
        this.title = title;
        this.author = author;
        this.content = content;
        this.publishingDate = publishingDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public OffsetDateTime getPublishingDate() {
        return publishingDate;
    }

    public void setPublishingDate(OffsetDateTime publishingDate) {
        this.publishingDate = publishingDate;
    }

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", content='" + content.substring(0, Math.min(content.length(), 20)) + '\'' +
                ", publishingDate=" + publishingDate +
                '}';
    }
}
