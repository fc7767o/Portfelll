package com.example.portfelll.controller;

import com.example.portfelll.model.Author;
import com.example.portfelll.service.AuthorService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Collections;

@Controller
public class AuthController {

    private final AuthorService authorService;

    public AuthController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("author", new Author());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Author author, HttpServletRequest request) {
        authorService.save(author);

        // Автоматический вход
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                author.getEmail(),
                author.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_AUTHOR"))
        );

        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authToken);
        SecurityContextHolder.setContext(securityContext);

        HttpSession session = request.getSession(true);
        session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, securityContext);

        return "redirect:/";
    }
}