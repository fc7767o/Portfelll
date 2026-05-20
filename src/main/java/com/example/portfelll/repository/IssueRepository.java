package com.example.portfelll.repository;

import com.example.portfelll.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findAllByOrderByYearDescIssueNumberDesc();

    List<Issue> findByStatusOrderByYearDescIssueNumberDesc(String status);
}