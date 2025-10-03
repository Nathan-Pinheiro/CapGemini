package org.example.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "boite")
public class Box {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nom", nullable = false, length = 100)
    private String name;

    @Column(name = "quantite", nullable = false)
    private Integer quantity;

    @Column(name = "description", length = 200)
    private String description;

    @ManyToOne
    @JoinColumn(name = "coordonnees_id", nullable = false)
    private Coordinates coordinates;
}
