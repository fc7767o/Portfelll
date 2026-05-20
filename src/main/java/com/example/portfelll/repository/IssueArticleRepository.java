package com.example.portfelll.repository;

import com.example.portfelll.model.IssueArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IssueArticleRepository extends JpaRepository<IssueArticle, Long> {

    List<IssueArticle> findByIssueIdOrderByOrderNumber(Long issueId);

    Optional<IssueArticle> findByIssueIdAndArticleId(Long issueId, Long articleId);

    @Query("SELECT MAX(ia.orderNumber) FROM IssueArticle ia WHERE ia.issue.id = :issueId")
    Optional<Integer> findMaxOrderNumber(@Param("issueId") Long issueId);
}