package com.example.portfelll.service;

import com.example.portfelll.model.Author;
import com.example.portfelll.repository.AuthorRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final AuthorRepository authorRepository;

    public UserService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Редактор (жёстко задан)
        if ("editor@mail.ru".equals(username)) {
            return new User(
                    "editor@mail.ru",
                    "{noop}123",
                    List.of(new SimpleGrantedAuthority("ROLE_EDITOR"))
            );
        }

        // Авторы из базы данных
        Optional<Author> authorOpt = authorRepository.findByEmail(username);
        if (authorOpt.isPresent()) {
            Author author = authorOpt.get();
            return new User(
                    author.getEmail(),
                    "{noop}" + author.getPassword(),
                    List.of(new SimpleGrantedAuthority("ROLE_AUTHOR"))
            );
        }

        throw new UsernameNotFoundException("Пользователь " + username + " не найден");
    }
}