package com.example.portfelll.controller;

import com.example.portfelll.model.Rubric;
import com.example.portfelll.service.RubricService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rubrics")
@PreAuthorize("hasRole('EDITOR')")
public class RubricController {

    private final RubricService rubricService;

    public RubricController(RubricService rubricService) {
        this.rubricService = rubricService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rubrics", rubricService.findAll());
        return "rubrics/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("rubric", new Rubric());
        return "rubrics/form";
    }

    @PostMapping
    public String create(@ModelAttribute Rubric rubric) {
        rubricService.save(rubric);
        return "redirect:/rubrics";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("rubric", rubricService.findById(id));
        return "rubrics/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Rubric updated) {
        Rubric rubric = rubricService.findById(id);
        rubric.setName(updated.getName());
        rubric.setDescription(updated.getDescription());
        rubricService.save(rubric);
        return "redirect:/rubrics";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        rubricService.deleteById(id);
        return "redirect:/rubrics";
    }
}