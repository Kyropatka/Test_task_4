package com.gmail.deniska1406sme.test_task_4.repository;

import com.gmail.deniska1406sme.test_task_4.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findAllByPublishingDateBetween(OffsetDateTime start, OffsetDateTime end);
}
