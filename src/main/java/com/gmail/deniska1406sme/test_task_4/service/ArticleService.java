package com.gmail.deniska1406sme.test_task_4.service;

import com.gmail.deniska1406sme.test_task_4.dto.ArticleDTO;
import com.gmail.deniska1406sme.test_task_4.dto.DailyCountDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ArticleService {

    public ArticleDTO saveArticle(ArticleDTO articleDTO);

    public Page<ArticleDTO> getArticles(Pageable pageable);

    public List<DailyCountDTO> findAllByPublishingDateBetween();
}
