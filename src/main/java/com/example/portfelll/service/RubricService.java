package com.example.portfelll.service;

import com.example.portfelll.model.Rubric;
import com.example.portfelll.repository.RubricRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RubricService {

    private final RubricRepository rubricRepository;

    public RubricService(RubricRepository rubricRepository) {
        this.rubricRepository = rubricRepository;
    }

    public List<Rubric> findAll() {
        return rubricRepository.findAllByOrderByName();
    }

    public Rubric findById(Long id) {
        return rubricRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Рубрика с id " + id + " не найдена"));
    }

    public void save(Rubric rubric) {
        rubricRepository.save(rubric);
    }

    public void deleteById(Long id) {
        rubricRepository.deleteById(id);
    }
}