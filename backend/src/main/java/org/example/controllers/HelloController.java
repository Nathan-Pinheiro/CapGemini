package org.example.controllers;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.entities.Student;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Transactional
public class HelloController
{
    @PersistenceContext
    private EntityManager entityManager;

    @GetMapping("/add/{name}")
    public void add(@PathVariable String name)
    {
        Student st = new Student();
        st.setName(name);
        st.setRegistrationNumber(1);
        entityManager.persist(st);
    }
}