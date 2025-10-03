package org.example.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "scholarship")
public class Scholarship
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private Integer amount;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;
}
