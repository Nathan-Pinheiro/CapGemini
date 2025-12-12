package org.example.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "utilisateur")
@Getter
@Setter
public class User
{
    public User(String username, String surName, String firstName, String mail, String password)
    {
        this.username = username;
        this.firstName = firstName;
        this.surName = surName;
        this.mail = mail;
        this.password = password;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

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
