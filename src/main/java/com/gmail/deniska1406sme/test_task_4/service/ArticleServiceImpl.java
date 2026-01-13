package com.gmail.deniska1406sme.test_task_4.service;

import com.gmail.deniska1406sme.test_task_4.dto.ArticleDTO;
import com.gmail.deniska1406sme.test_task_4.dto.DailyCountDTO;
import com.gmail.deniska1406sme.test_task_4.mapper.ArticleMapper;
import com.gmail.deniska1406sme.test_task_4.model.Article;
import com.gmail.deniska1406sme.test_task_4.repository.ArticleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleServiceImpl(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    @Override
    public ArticleDTO saveArticle(ArticleDTO articleDTO) {
        return ArticleMapper.toArticleDTO(articleRepository.save(ArticleMapper.toArticle(articleDTO)));
    }

    @Override
    public Page<ArticleDTO> getArticles(Pageable pageable) {
        return articleRepository.findAll(pageable).map(ArticleMapper::toArticleDTO);
    }

    @Override
    public List<DailyCountDTO> findAllByPublishingDateBetween() {

        ZoneId zone = ZoneId.systemDefault();
        LocalDate today = LocalDate.now(zone);
        LocalDate startDate = today.minusDays(6);

        OffsetDateTime start = startDate.atStartOfDay(zone).toOffsetDateTime();
        OffsetDateTime end = today.plusDays(1).atStartOfDay(zone).toOffsetDateTime();

        List<Article> articles = articleRepository.findAllByPublishingDateBetween(start, end);

        Map<LocalDate, Long> counts = articles.stream()
                .collect(Collectors.groupingBy(a ->
                                a.getPublishingDate().atZoneSameInstant(zone).toLocalDate(),
                        Collectors.counting()
                ));

        List<DailyCountDTO> result = new ArrayList<>(7);
        for (int i = 0; i < 7; i++) {
            LocalDate day = startDate.plusDays(i);
            result.add(new DailyCountDTO(day, counts.getOrDefault(day, 0L)));
        }

        return result;
    }
}
