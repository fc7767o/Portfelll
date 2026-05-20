package com.example.portfelll.controller;

import com.example.portfelll.model.Author;
import com.example.portfelll.service.AuthorService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/authors")
@PreAuthorize("hasRole('EDITOR')")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // Список авторов
    @GetMapping
    public String list(Model model) {
        model.addAttribute("authors", authorService.findAll());
        return "authors/list";
    }

    // Форма добавления
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("author", new Author());
        return "authors/form";
    }

    // Сохранение
    @PostMapping
    public String create(@ModelAttribute Author author) {
        authorService.save(author);
        return "redirect:/authors";
    }

    // Форма редактирования
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("author", authorService.findById(id));
        return "authors/form";
    }

    // Обновление
    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Author updatedAuthor) {
        Author author = authorService.findById(id);
        author.setFullName(updatedAuthor.getFullName());
        author.setEmail(updatedAuthor.getEmail());
        author.setPhone(updatedAuthor.getPhone());
        author.setBio(updatedAuthor.getBio());
        authorService.save(author);
        return "redirect:/authors";
    }

    // Удаление
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        authorService.deleteById(id);
        return "redirect:/authors";
    }
}