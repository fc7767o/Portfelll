package com.example.portfelll.repository;

import com.example.portfelll.model.Article;
import com.example.portfelll.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findAllByOrderByUpdatedAtDesc();

    List<Article> findByAuthorOrderByUpdatedAtDesc(Author author);

    List<Article> findByStatusOrderByUpdatedAtDesc(String status);

    // Простой поиск по названию
    List<Article> findByTitleContainingIgnoreCaseOrderByUpdatedAtDesc(String title);

    // Поиск по статусу и рубрике
    List<Article> findByStatusAndRubricIdOrderByUpdatedAtDesc(String status, Long rubricId);

    // Поиск по рубрике
    List<Article> findByRubricIdOrderByUpdatedAtDesc(Long rubricId);

    // Поиск по статусу и автору
    List<Article> findByStatusAndAuthorIdOrderByUpdatedAtDesc(String status, Long authorId);

    // Поиск по автору
    List<Article> findByAuthorIdOrderByUpdatedAtDesc(Long authorId);

    // Поиск по статусу, рубрике и автору
    List<Article> findByStatusAndRubricIdAndAuthorIdOrderByUpdatedAtDesc(String status, Long rubricId, Long authorId);

    // Поиск по рубрике и автору
    List<Article> findByRubricIdAndAuthorIdOrderByUpdatedAtDesc(Long rubricId, Long authorId);
}