package com.example.portfelll.service;

import com.example.portfelll.model.Author;
import com.example.portfelll.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> findAll() {
        return authorRepository.findAllByOrderByFullName();
    }

    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Автор с id " + id + " не найден"));
    }

    public Author findByEmail(String email) {
        return authorRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Автор с email " + email + " не найден"));
    }

    public void save(Author author) {
        authorRepository.save(author);
    }

    public void deleteById(Long id) {
        authorRepository.deleteById(id);
    }
}