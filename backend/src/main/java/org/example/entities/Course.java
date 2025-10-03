package org.example.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "course")
public class Course
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer courseNumber;

    @Column(nullable = false)
    private String title;

    @ManyToMany
    @JoinColumn(name = "student_id")
    private List<Reservation> students;
}
