package org.example.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "coordonnees")
public class Coordinate
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String latitude;

    @Column(nullable = false)
    private String longitude;

}
