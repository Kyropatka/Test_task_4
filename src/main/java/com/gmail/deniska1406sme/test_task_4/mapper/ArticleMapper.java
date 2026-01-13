package com.gmail.deniska1406sme.test_task_4.mapper;

import com.gmail.deniska1406sme.test_task_4.dto.ArticleDTO;
import com.gmail.deniska1406sme.test_task_4.model.Article;

import java.time.OffsetDateTime;

public class ArticleMapper {

    public static ArticleDTO toArticleDTO(Article article) {
        return new ArticleDTO(
                article.getId() != null ? article.getId().toString() : null,
                article.getTitle(),
                article.getAuthor(),
                article.getContent(),
                article.getPublishingDate()
        );
    }

    public static Article toArticle(ArticleDTO articleDTO) {
        return new Article(
                articleDTO.getTitle(),
                articleDTO.getAuthor(),
                articleDTO.getContent(),
                articleDTO.getPublishDate()
        );
    }

}
