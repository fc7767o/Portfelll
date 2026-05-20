package com.example.portfelll.controller;

import com.example.portfelll.model.Article;
import com.example.portfelll.model.Issue;
import com.example.portfelll.model.IssueArticle;
import com.example.portfelll.service.ArticleService;
import com.example.portfelll.service.IssueService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/issues")
@PreAuthorize("hasRole('EDITOR')")
public class IssueController {

    private final IssueService issueService;
    private final ArticleService articleService;

    public IssueController(IssueService issueService, ArticleService articleService) {
        this.issueService = issueService;
        this.articleService = articleService;
    }

    // Список выпусков
    @GetMapping
    public String list(Model model) {
        model.addAttribute("issues", issueService.findAll());
        return "issues/list";
    }

    // Форма создания
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("issue", new Issue());
        return "issues/form";
    }

    // Сохранение
    @PostMapping
    public String create(@ModelAttribute Issue issue) {
        issue.setStatus("Формируется");
        issueService.save(issue);
        return "redirect:/issues";
    }

    // Состав выпуска
    @GetMapping("/{id}/composition")
    public String composition(@PathVariable Long id, Model model) {
        Issue issue = issueService.findById(id);
        List<Article> readyArticles = articleService.findByStatus("Готово к публикации");
        List<Article> issueArticles = issueService.getArticlesInIssue(id);

        model.addAttribute("issue", issue);
        model.addAttribute("readyArticles", readyArticles);
        model.addAttribute("issueArticles", issueArticles);
        return "issues/composition";
    }

    // Добавить статью в выпуск
    @PostMapping("/{issueId}/add-article/{articleId}")
    public String addArticle(@PathVariable Long issueId,
                             @PathVariable Long articleId) {
        issueService.addArticleToIssue(issueId, articleId);
        return "redirect:/issues/" + issueId + "/composition";
    }

    // Убрать статью из выпуска
    @PostMapping("/{issueId}/remove-article/{articleId}")
    public String removeArticle(@PathVariable Long issueId,
                                @PathVariable Long articleId) {
        issueService.removeArticleFromIssue(issueId, articleId);
        return "redirect:/issues/" + issueId + "/composition";
    }

    // Опубликовать выпуск
    @PostMapping("/{id}/publish")
    public String publish(@PathVariable Long id) {
        issueService.publishIssue(id);
        return "redirect:/issues";
    }
}