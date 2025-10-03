package org.example.entities;

import jakarta.persistence.*;

import javax.xml.crypto.Data;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "exam_result")
public class ExamResult
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String exam;

    @Column(nullable = false)
    private Date examDate;

    @Column(nullable = false)
    private Integer mark;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}
