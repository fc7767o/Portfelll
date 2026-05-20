package com.example.portfelll.controller;

import com.example.portfelll.model.Article;
import com.example.portfelll.model.Issue;
import com.example.portfelll.service.ArticleService;
import com.example.portfelll.service.IssueService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class DashboardController {

    private final ArticleService articleService;
    private final IssueService issueService;

    public DashboardController(ArticleService articleService, IssueService issueService) {
        this.articleService = articleService;
        this.issueService = issueService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        // Считаем статьи по статусам
        List<Article> allArticles = articleService.findAll();
        Map<String, Long> statusCounts = allArticles.stream()
                .collect(Collectors.groupingBy(Article::getStatus, Collectors.counting()));

        model.addAttribute("statusCounts", statusCounts);
        model.addAttribute("draftCount", statusCounts.getOrDefault("Черновик", 0L));
        model.addAttribute("reviewCount", statusCounts.getOrDefault("На проверке", 0L));
        model.addAttribute("reworkCount", statusCounts.getOrDefault("Требует доработки", 0L));
        model.addAttribute("readyCount", statusCounts.getOrDefault("Готово к публикации", 0L));
        model.addAttribute("publishedCount", statusCounts.getOrDefault("Опубликовано", 0L));

        // Выпуски в работе
        List<Issue> activeIssues = issueService.findByStatus("Формируется");
        model.addAttribute("activeIssues", activeIssues);

        return "dashboard";
    }
}