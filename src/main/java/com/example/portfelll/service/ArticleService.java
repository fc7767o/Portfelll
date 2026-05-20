package com.example.portfelll.service;

import com.example.portfelll.model.Article;
import com.example.portfelll.model.Author;
import com.example.portfelll.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> findAll() {
        return articleRepository.findAllByOrderByUpdatedAtDesc();
    }

    public Article findById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Статья с id " + id + " не найдена"));
    }

    public List<Article> findByAuthor(Author author) {
        return articleRepository.findByAuthorOrderByUpdatedAtDesc(author);
    }

    public List<Article> findByStatus(String status) {
        return articleRepository.findByStatusOrderByUpdatedAtDesc(status);
    }

    public List<Article> findWithFilters(String status, Long rubricId, Long authorId, String search) {
        // Если есть поисковый запрос — ищем только по нему, игнорируем остальные фильтры
        if (search != null && !search.isBlank()) {
            return articleRepository.findByTitleContainingIgnoreCaseOrderByUpdatedAtDesc(search);
        }

        // Фильтр только по статусу
        if (status != null && !status.isBlank() && rubricId == null && authorId == null) {
            return articleRepository.findByStatusOrderByUpdatedAtDesc(status);
        }

        // Фильтр только по рубрике
        if (rubricId != null && (status == null || status.isBlank()) && authorId == null) {
            return articleRepository.findByRubricIdOrderByUpdatedAtDesc(rubricId);
        }

        // Фильтр только по автору
        if (authorId != null && (status == null || status.isBlank()) && rubricId == null) {
            return articleRepository.findByAuthorIdOrderByUpdatedAtDesc(authorId);
        }

        // Статус + рубрика
        if (status != null && !status.isBlank() && rubricId != null && authorId == null) {
            return articleRepository.findByStatusAndRubricIdOrderByUpdatedAtDesc(status, rubricId);
        }

        // Статус + автор
        if (status != null && !status.isBlank() && authorId != null && rubricId == null) {
            return articleRepository.findByStatusAndAuthorIdOrderByUpdatedAtDesc(status, authorId);
        }

        // Рубрика + автор
        if (rubricId != null && authorId != null && (status == null || status.isBlank())) {
            return articleRepository.findByRubricIdAndAuthorIdOrderByUpdatedAtDesc(rubricId, authorId);
        }

        // Все три фильтра
        if (status != null && !status.isBlank() && rubricId != null && authorId != null) {
            return articleRepository.findByStatusAndRubricIdAndAuthorIdOrderByUpdatedAtDesc(status, rubricId, authorId);
        }

        // Без фильтров — всё
        return articleRepository.findAllByOrderByUpdatedAtDesc();
    }

    public void save(Article article) {
        articleRepository.save(article);
    }

    public void deleteById(Long id) {
        articleRepository.deleteById(id);
    }
}