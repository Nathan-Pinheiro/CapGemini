package org.example.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "utilisateur")
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false)
    private String surName;

    @Column(name = "prenom", nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String mail;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String username;


}
