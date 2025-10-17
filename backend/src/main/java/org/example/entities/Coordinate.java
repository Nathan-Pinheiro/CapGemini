package org.example.entities;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "coordonnees")
public final class Coordinate
{
    protected Coordinate() { }

    public Coordinate(String latitude, String longitude)
    {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Column(nullable = false)
    private String latitude;

    @Getter
    @Column(nullable = false)
    private String longitude;
}