package org.example.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "student")
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = true)
    private Integer registrationNumber;

    @Column(nullable = false)
    private String name;

    @OneToOne
    @JoinColumn(name = "scholarship_id")
    private Scholarship scholarship;

    @ManyToMany
    @JoinColumn(name = "course_id")
    private List<Course> courses;

    @OneToMany
    @JoinColumn(name = "exam_result_id")
    private List<ExamResult> examResults;

    public Long getId()
    {
        return id;
    }

    public Integer getRegistrationNumber()
    {
        return registrationNumber;
    }

    public String getName()
    {
        return name;
    }

    public Scholarship getScholarship()
    {
        return scholarship;
    }

    public List<Course> getCourses()
    {
        return courses;
    }

    public List<ExamResult> getExamResults()
    {
        return examResults;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public void setRegistrationNumber(Integer registrationNumber)
    {
        this.registrationNumber = registrationNumber;
    }

    public void setName(String name)
    {
        this.name = name;
    }
}
