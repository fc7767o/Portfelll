package com.example.portfelll.controller;

import com.example.portfelll.model.Article;
import com.example.portfelll.model.Author;
import com.example.portfelll.model.Rubric;
import com.example.portfelll.service.ArticleService;
import com.example.portfelll.service.AuthorService;
import com.example.portfelll.service.RubricService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/articles")
public class ArticleController {

    private final ArticleService articleService;
    private final AuthorService authorService;
    private final RubricService rubricService;

    public ArticleController(ArticleService articleService,
                             AuthorService authorService,
                             RubricService rubricService) {
        this.articleService = articleService;
        this.authorService = authorService;
        this.rubricService = rubricService;
    }

    // Просмотр ВСЕХ статей (только редактор)
    @PreAuthorize("hasRole('EDITOR')")
    @GetMapping
    public String listAll(Model model,
                          @RequestParam(required = false) String status,
                          @RequestParam(required = false) Long rubricId,
                          @RequestParam(required = false) Long authorId,
                          @RequestParam(required = false) String search) {

        List<Article> articles = articleService.findWithFilters(status, rubricId, authorId, search);
        List<Rubric> rubrics = rubricService.findAll();
        List<Author> authors = authorService.findAll();

        model.addAttribute("articles", articles);
        model.addAttribute("rubrics", rubrics);
        model.addAttribute("authors", authors);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedRubricId", rubricId);
        model.addAttribute("selectedAuthorId", authorId);
        model.addAttribute("search", search);

        return "articles/list";
    }

    // Мои статьи (для автора)
    @PreAuthorize("hasRole('AUTHOR')")
    @GetMapping("/my")
    public String myArticles(Model model, Authentication authentication) {
        String email = authentication.getName();
        Author author = authorService.findByEmail(email);
        List<Article> articles = articleService.findByAuthor(author);
        model.addAttribute("articles", articles);
        return "articles/my-articles";
    }

    // Форма добавления статьи
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("article", new Article());
        model.addAttribute("rubrics", rubricService.findAll());
        return "articles/form";
    }

    // Сохранение новой статьи
    @PostMapping
    public String create(@ModelAttribute Article article,
                         @RequestParam Long rubricId,
                         Authentication authentication) {
        String email = authentication.getName();
        Author author = authorService.findByEmail(email);
        Rubric rubric = rubricService.findById(rubricId);

        article.setAuthor(author);
        article.setRubric(rubric);
        article.setStatus("Черновик");
        article.setCreatedAt(LocalDate.now());
        article.setUpdatedAt(LocalDate.now());

        articleService.save(article);
        return "redirect:/articles/my";
    }

    // Форма редактирования статьи
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Article article = articleService.findById(id);
        model.addAttribute("article", article);
        model.addAttribute("rubrics", rubricService.findAll());
        return "articles/form";
    }

    // Обновление статьи
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute Article updatedArticle,
                         @RequestParam Long rubricId,
                         Authentication authentication) {
        Article article = articleService.findById(id);
        article.setTitle(updatedArticle.getTitle());
        article.setAnnotation(updatedArticle.getAnnotation());
        article.setKeywords(updatedArticle.getKeywords());
        article.setFilepath(updatedArticle.getFilepath());
        article.setComment(updatedArticle.getComment());
        article.setRubric(rubricService.findById(rubricId));
        article.setUpdatedAt(LocalDate.now());
        articleService.save(article);

        // Редактор возвращается к списку, автор — к своим статьям
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_EDITOR"))) {
            return "redirect:/articles";
        }
        return "redirect:/articles/my";
    }

    // Изменение статуса (отправить на проверку)
    @PostMapping("/{id}/submit")
    public String submitForReview(@PathVariable Long id) {
        Article article = articleService.findById(id);
        article.setStatus("На проверке");
        article.setUpdatedAt(LocalDate.now());
        articleService.save(article);
        return "redirect:/articles/my";
    }

    // Изменение статуса редактором (универсальное)
    @PreAuthorize("hasRole('EDITOR')")
    @PostMapping("/{id}/status")
    public String changeStatus(@PathVariable Long id, @RequestParam String newStatus) {
        Article article = articleService.findById(id);
        article.setStatus(newStatus);
        article.setUpdatedAt(LocalDate.now());
        articleService.save(article);
        return "redirect:/articles";
    }

    // Удаление статьи
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        articleService.deleteById(id);
        return "redirect:/articles";
    }
}