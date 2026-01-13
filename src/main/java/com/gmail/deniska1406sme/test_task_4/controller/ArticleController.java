package com.gmail.deniska1406sme.test_task_4.controller;

import com.gmail.deniska1406sme.test_task_4.dto.ArticleDTO;
import com.gmail.deniska1406sme.test_task_4.dto.DailyCountDTO;
import com.gmail.deniska1406sme.test_task_4.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping("/articles")
    public ResponseEntity<ArticleDTO> createArticle(@Valid @RequestBody ArticleDTO articleDTO) {
        ArticleDTO saved = articleService.saveArticle(articleDTO);
        URI location = URI.create("/api/articles/" + saved.getId());
        return ResponseEntity.created(location).body(saved);
    }

    @GetMapping("/articles")
    public ResponseEntity<Page<ArticleDTO>> getAllArticles(Pageable pageable) {
        return ResponseEntity.ok(articleService.getArticles(pageable));
    }

    @GetMapping("/admin/stats/daily")
    public ResponseEntity<List<DailyCountDTO>> getAllDaily() {
        return ResponseEntity.ok(articleService.findAllByPublishingDateBetween());
    }
}
