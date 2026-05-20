package com.example.portfelll.model;

import jakarta.persistence.*;

@Entity
@Table(name = "issue_articles",
        uniqueConstraints = @UniqueConstraint(columnNames = {"id_issue", "id_article"}))
public class IssueArticle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_record")
    private Long id;

    @Column(name = "order_number", nullable = false)
    private Integer orderNumber;

    @ManyToOne
    @JoinColumn(name = "id_issue", nullable = false)
    private Issue issue;

    @ManyToOne
    @JoinColumn(name = "id_article", nullable = false)
    private Article article;

    // Конструкторы
    public IssueArticle() {}

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getOrderNumber() { return orderNumber; }
    public void setOrderNumber(Integer orderNumber) { this.orderNumber = orderNumber; }

    public Issue getIssue() { return issue; }
    public void setIssue(Issue issue) { this.issue = issue; }

    public Article getArticle() { return article; }
    public void setArticle(Article article) { this.article = article; }
}