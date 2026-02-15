package com.exam.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "questions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String questionText;
    
    @Enumerated(EnumType.STRING)
    private QuestionType questionType;
    
    private Integer marks;
    
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    
    private String correctAnswer;
    
    @ManyToOne
    @JoinColumn(name = "exam_id")
    private Exam exam;
    
    public enum QuestionType {
        MCQ, DESCRIPTIVE
    }
}