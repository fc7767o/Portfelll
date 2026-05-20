package com.example.portfelll.service;

import com.example.portfelll.model.Article;
import com.example.portfelll.model.Issue;
import com.example.portfelll.model.IssueArticle;
import com.example.portfelll.repository.ArticleRepository;
import com.example.portfelll.repository.IssueArticleRepository;
import com.example.portfelll.repository.IssueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final IssueArticleRepository issueArticleRepository;
    private final ArticleRepository articleRepository;

    public IssueService(IssueRepository issueRepository,
                        IssueArticleRepository issueArticleRepository,
                        ArticleRepository articleRepository) {
        this.issueRepository = issueRepository;
        this.issueArticleRepository = issueArticleRepository;
        this.articleRepository = articleRepository;
    }

    public List<Issue> findAll() {
        return issueRepository.findAllByOrderByYearDescIssueNumberDesc();
    }

    public Issue findById(Long id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Выпуск с id " + id + " не найден"));
    }

    public List<Issue> findByStatus(String status) {
        return issueRepository.findByStatusOrderByYearDescIssueNumberDesc(status);
    }

    public void save(Issue issue) {
        issueRepository.save(issue);
    }

    public List<Article> getArticlesInIssue(Long issueId) {
        List<IssueArticle> issueArticles = issueArticleRepository.findByIssueIdOrderByOrderNumber(issueId);
        List<Article> articles = new ArrayList<>();
        for (IssueArticle ia : issueArticles) {
            articles.add(ia.getArticle());
        }
        return articles;
    }

    @Transactional
    public void addArticleToIssue(Long issueId, Long articleId) {
        // Проверяем, нет ли уже такой статьи в выпуске
        if (issueArticleRepository.findByIssueIdAndArticleId(issueId, articleId).isPresent()) {
            return; // Уже есть, ничего не делаем
        }

        Issue issue = findById(issueId);
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new RuntimeException("Статья не найдена"));

        // Определяем следующий порядковый номер
        int maxOrder = issueArticleRepository.findMaxOrderNumber(issueId).orElse(0);

        IssueArticle issueArticle = new IssueArticle();
        issueArticle.setIssue(issue);
        issueArticle.setArticle(article);
        issueArticle.setOrderNumber(maxOrder + 1);

        issueArticleRepository.save(issueArticle);
    }

    @Transactional
    public void removeArticleFromIssue(Long issueId, Long articleId) {
        issueArticleRepository.findByIssueIdAndArticleId(issueId, articleId)
                .ifPresent(issueArticleRepository::delete);
    }

    @Transactional
    public void publishIssue(Long issueId) {
        Issue issue = findById(issueId);
        issue.setStatus("Опубликован");

        // Меняем статус всех статей в выпуске
        List<Article> articles = getArticlesInIssue(issueId);
        for (Article article : articles) {
            article.setStatus("Опубликовано");
            articleRepository.save(article);
        }

        issueRepository.save(issue);
    }
}