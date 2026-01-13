package com.gmail.deniska1406sme.test_task_4;

import com.gmail.deniska1406sme.test_task_4.dto.ArticleDTO;
import com.gmail.deniska1406sme.test_task_4.dto.DailyCountDTO;
import com.gmail.deniska1406sme.test_task_4.model.Article;
import com.gmail.deniska1406sme.test_task_4.repository.ArticleRepository;
import com.gmail.deniska1406sme.test_task_4.service.ArticleServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ArticleServiceTests {

    @Mock
    private ArticleRepository articleRepository;

    @InjectMocks
    private ArticleServiceImpl articleService;

    @Test
    void saveArticle_success() {
        ArticleDTO articleDTO = new ArticleDTO(null, "Title", "Denys", "content", OffsetDateTime.now());

        Article article = new Article(1L, "Title", "Denys", "content", OffsetDateTime.now());

        when(articleRepository.save(any())).thenReturn(article);
        ArticleDTO result = articleService.saveArticle(articleDTO);

        assertEquals("1", result.getId());
        assertEquals("Title", result.getTitle());
    }

    @Test
    void getArticles_success() {
        Article article1 = new Article(1L, "Title", "Denys", "content", OffsetDateTime.now());
        Article article2 = new Article(2L, "Title2", "Denys2", "content2", OffsetDateTime.now());

        Page<Article> articlePage = new PageImpl<>(List.of(article1, article2));

        when(articleRepository.findAll(any(Pageable.class))).thenReturn(articlePage);

        Page<ArticleDTO> result = articleService.getArticles(Pageable.unpaged());

        assertEquals(2, result.getTotalElements());
        assertEquals("Title", result.getContent().get(0).getTitle());
    }

    @Test
    void findAllByPublishDateBetween() {
        OffsetDateTime start = OffsetDateTime.now();
        List<Article> articles = List.of(
                new Article(1L, "Title", "Denys1", "con", start.minusDays(1)),
                new Article(2L, "Title2", "Denys2", "con", start.minusDays(1)),
                new Article(3L, "Title3", "Denys3", "con", start.minusDays(3))
        );

        when(articleRepository.findAllByPublishingDateBetween(any(), any())).thenReturn(articles);

        List<DailyCountDTO> result = articleService.findAllByPublishingDateBetween();

        assertEquals(7, result.size());
        assertTrue(result.stream().anyMatch(dailyCountDTO -> dailyCountDTO.getCount() == 2L));
    }
}
