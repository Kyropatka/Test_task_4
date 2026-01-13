package com.gmail.deniska1406sme.test_task_4;

import com.gmail.deniska1406sme.test_task_4.dto.ArticleDTO;
import com.gmail.deniska1406sme.test_task_4.dto.DailyCountDTO;
import com.gmail.deniska1406sme.test_task_4.service.ArticleService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class ArticleControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ArticleService articleService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createArticle_unauthorized() throws Exception {
        ArticleDTO articleDTO = new ArticleDTO();
        articleDTO.setAuthor("Denys");
        articleDTO.setTitle("My Title");
        articleDTO.setContent("Some content");
        articleDTO.setPublishDate(OffsetDateTime.now());

        mockMvc.perform(post("/api/articles")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(articleDTO)))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void createArticle_invalid() throws Exception {
        ArticleDTO articleDTO = new ArticleDTO();
        articleDTO.setAuthor("Denys");
        articleDTO.setTitle("My Title");
        articleDTO.setContent(null);
        articleDTO.setPublishDate(null);

        mockMvc.perform(post("/api/articles")
                        .with(httpBasic("user", "password"))
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(articleDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createArticle_valid() throws Exception {
        ArticleDTO articleDTO = new ArticleDTO();
        articleDTO.setAuthor("Denys");
        articleDTO.setTitle("My Title");
        articleDTO.setContent("Some content");
        articleDTO.setPublishDate(OffsetDateTime.now());

        ArticleDTO saved = new ArticleDTO();
        saved.setId("1");
        saved.setTitle("My Title");

        when(articleService.saveArticle(any(ArticleDTO.class))).thenReturn(saved);

        mockMvc.perform(post("/api/articles")
                        .with(httpBasic("user", "password"))
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(articleDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.title").value("My Title"));
    }

    @Test
    void getAllArticles_success() throws Exception {
        Page<ArticleDTO> page = new PageImpl<>(
                List.of(
                        new ArticleDTO("1", "Title", "Denys", "Content", OffsetDateTime.now()),
                        new ArticleDTO("2", "Title", "Denys", "Content", OffsetDateTime.now())
                )
        );

        when(articleService.getArticles(any())).thenReturn(page);

        mockMvc.perform(get("/api/articles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(2));
    }

    @Test
    void getAllDaily_success() throws Exception {
        List<DailyCountDTO> result = List.of(
                new DailyCountDTO(LocalDate.now(), 5L),
                new DailyCountDTO(LocalDate.now(), 10L)
        );

        when(articleService.findAllByPublishingDateBetween()).thenReturn(result);

        mockMvc.perform(get("/api/admin/stats/daily")
                        .with(httpBasic("admin", "adminpassword")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));

    }

    @Test
    void getAllDaily_forbidden() throws Exception {
        List<DailyCountDTO> result = List.of(
                new DailyCountDTO(LocalDate.now(), 5L),
                new DailyCountDTO(LocalDate.now(), 10L)
        );

        when(articleService.findAllByPublishingDateBetween()).thenReturn(result);

        mockMvc.perform(get("/api/admin/stats/daily")
                        .with(httpBasic("user", "password")))
                .andExpect(status().isForbidden());

    }
}
