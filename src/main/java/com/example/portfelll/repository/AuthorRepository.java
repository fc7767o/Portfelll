package com.example.portfelll.repository;

import com.example.portfelll.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    List<Author> findAllByOrderByFullName();

    Optional<Author> findByEmail(String email);
}